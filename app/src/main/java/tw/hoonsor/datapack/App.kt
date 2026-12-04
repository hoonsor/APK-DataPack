package tw.hoonsor.datapack

import android.app.Application
import android.content.Context
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import tw.hoonsor.datapack.ai.Llm
import tw.hoonsor.datapack.capture.CaptureWorker
import tw.hoonsor.datapack.data.KeyVault
import tw.hoonsor.datapack.data.PackDb
import tw.hoonsor.datapack.data.Repository
import tw.hoonsor.datapack.data.Settings
import tw.hoonsor.datapack.log.AppLog
import tw.hoonsor.datapack.query.QueryEngine
import tw.hoonsor.datapack.sync.Supabase
import tw.hoonsor.datapack.sync.SyncEngine
import tw.hoonsor.datapack.sync.SyncWorker
import tw.hoonsor.backup.AutoBackup
import tw.hoonsor.log.HLog

/** 全 APP 共用的單例 */
object Graph {
    lateinit var app: Context
        private set
    lateinit var settings: Settings
        private set
    lateinit var api: Supabase
        private set
    lateinit var db: PackDb
        private set
    lateinit var repo: Repository
        private set
    lateinit var sync: SyncEngine
        private set
    lateinit var llm: Llm
        private set
    lateinit var query: QueryEngine
        private set
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    fun init(context: Context) {
        app = context.applicationContext
        AppLog.init(app)
        settings = Settings(app)
        api = Supabase(KeyVault(app))
        llm = Llm(settings, KeyVault(app, "ai_vault"))
        db = PackDb.create(app)
        repo = Repository(db) { SyncWorker.syncSoon(app) }
        sync = SyncEngine(api, db.dao(), repo, settings) {}
        query = QueryEngine(app)
    }

    suspend fun signOut() {
        api.signOut()
        repo.wipeLocal()
        settings.clearSync()
    }
}

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        // 問題排查紀錄（hoonsor-kit android-logkit）：最先初始化，後面出錯才記得到；AppLog 每筆也寫進這裡
        HLog.init(this, if (packageName.endsWith(".lab")) "DataPack-LAB" else "DataPack")
        AutoBackup.logger = AutoBackup.Logger { msg -> HLog.i("Backup", msg) }
        Graph.init(this)
        SyncWorker.schedulePeriodic(this)
        // 每日自動備份（hoonsor-kit android-auto-backup）：開著才排，已排好不重排
        runCatching { AutoBackup.ensureScheduled(this) }.onFailure { HLog.e("Backup", "排程每日備份失敗", it) }
        ProcessLifecycleOwner.get().lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onStart(owner: LifecycleOwner) {
                Graph.scope.launch { Graph.sync.sync() }
                CaptureWorker.start(this@App)
            }
        })
    }
}
