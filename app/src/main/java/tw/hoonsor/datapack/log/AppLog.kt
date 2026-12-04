package tw.hoonsor.datapack.log

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import tw.hoonsor.kit.pii.TwPii
import tw.hoonsor.log.HLog
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * APP 內 Log（F23）：環形緩衝給「Log 紀錄」畫面即時顯示；每一筆同時寫進 HLog（hoonsor-kit android-logkit）。
 * v0.3.0 起不再自己寫檔：檔案、輪替、匯出（分享／存檔）一律交給 HLog，只保留一套紀錄。
 * 寫入前遮罩身分證與手機（TwPii，HLog 會再遮一次）；呼叫端不要把 OCR 全文、檔名傳進來，只記數量。
 */
object AppLog {
    data class Line(val time: String, val level: String, val tag: String, val text: String) {
        override fun toString() = "$time $level $tag $text"
    }

    private const val MAX_LINES = 500
    private val fmt = DateTimeFormatter.ofPattern("MM-dd HH:mm:ss")
    private val state = MutableStateFlow<List<Line>>(emptyList())
    val lines: StateFlow<List<Line>> = state.asStateFlow()

    /** v0.2.0 以前自己寫的 app.log／app.1.log 已由 HLog 取代：啟動時清掉舊檔（App 私有、已遮罩的 Log，不是使用者資料） */
    fun init(context: Context) {
        runCatching { listOf("app.log", "app.1.log").forEach { File(context.filesDir, it).delete() } }
    }

    fun info(tag: String, text: String) = add("I", tag, text)
    fun warn(tag: String, text: String) = add("W", tag, text)
    fun error(tag: String, text: String, e: Throwable? = null) = add("E", tag, if (e == null) text else "$text：${e.javaClass.simpleName} ${e.message}", e)

    @Synchronized
    private fun add(level: String, tag: String, text: String, e: Throwable? = null) {
        val masked = TwPii.maskForLog(text).take(500)
        val line = Line(LocalDateTime.now().format(fmt), level, tag, masked)
        state.value = (state.value + line).takeLast(MAX_LINES)
        // 同一筆寫進 HLog（檔案、匯出都在那裡）；error 附上堆疊
        runCatching { HLog.log(level.first(), tag, masked, e) }
    }

    /** 清除畫面上的即時紀錄（檔案由 HLog.clear 清） */
    fun clearScreen() {
        state.value = emptyList()
    }
}
