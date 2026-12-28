# 賈維斯資料包（APK-DataPack）

> 目前版本：v0.5.0（main，尚未打正式版 tag）｜ 最後更新：2026-12-19

## ✅ 任務進度
- [x] PRD 訪談與定案（docs/PRD.md）
- [x] 版面方案，倬選 A 首頁＋B 查詢頁
- [x] 11 個語音動作，倬確認
- [x] MODULE_PLAN（含實際結果）
- [x] Supabase 資料表、RLS、白名單
- [x] 擷取、防呆、抽取、去重、查詢、語音動作、備份、Log、健康檢查、資料包設定編輯
- [x] 單元測試 31 項（APP）、5 項（網頁）；CI 通過
- [x] 模擬器：首頁、查詢、待確認、清單、單筆；OCR 與公務防呆實測（虛構圖片）
- [x] GitHub repo（公開）
- [x] 照片 APP「送到資料包」：已合進 `hoonsor/APK-Photo` main（v1.4.0 測試版，2026-11-03），tag 等實機測過
- [x] 電腦網頁已部署（被 Vercel 部署保護擋住，見下一步）
- [x] 共用簽章：Secrets 2026-11-03 寫入；APK 簽章 SHA-256 `514ec00e…4e4548825` 與其他 APP 相同；2026-11-06 發布 v0.1.0 正式版
- [x] 語音總控說明書：已在 `hoonsor/APK-VoiceHub` main（2026-11-03 合併）
- [x] 每日自動備份（hoonsor-kit android-auto-backup 1.0.0）：含原圖、zip 輸出固定（JVM 測試通過）
- [ ] 實機：每日自動備份（見交接紀錄 2026-11-10 的驗證清單）
- [x] v0.3.0：android-auto-backup 升 1.1.0（自選備份資料夾）、android-logkit 1.0.0（問題排查紀錄，AppLog 每筆寫進 HLog、只留一個匯出入口）（2026-12-05）
- [x] v0.4.0：android-logkit 升 1.1.0，問題排查紀錄加「傳給 Claude」按鈕、自動上傳開關與語音動作 `log_upload`（2026-12-06）
- [x] v0.5.0：android-auto-backup 升 1.2.0，登記 `BackupTriggerProvider`，桌面儀表板可一鍵叫資料包備份（2026-12-19）
- [ ] v0.5.0 實機驗證：手機更新資料包與桌面 v0.22.0 → 桌面儀表板「編輯儀表板」最下面列出「賈維斯資料包」→ 點「手機 App 備份」→ 備份資料夾多一份 `DataPack-*.zip`（內容沒變時沿用舊檔，畫面仍顯示成功）
- [ ] v0.4.0 實機驗證：① 設定 › 問題排查紀錄 → 按「傳給 Claude」→ Toast 顯示檔名，備份資料夾（預設 `Documents/HoonsorBackup/DataPack/`）出現 `DataPack-log-*.txt`，Dropsync 同步到 Dropbox ② 對語音總控說「把資料包的 Log 傳上去」→ 回覆「已經把賈維斯資料包的 Log 傳上去了」且資料夾多一份檔
- [ ] v0.3.0 模擬器驗證（主線統一做）
- [ ] v0.3.0 實機驗證：① 設定 › 備份與還原 →「選擇備份資料夾」選一個資料夾 → 說明文字顯示新位置 →「立即備份」→ 該資料夾出現 `DataPack-*.zip`（模擬器選資料夾會讓 System UI ANR，只能實機驗）②「改回預設資料夾」再備份 ③ 設定 › 問題排查紀錄 →「存成檔案」→ 檔案內有 APP Log、沒有資料內容與檔名 ④「分享 Log」到 LINE／雲端硬碟
- [ ] 實機：真實名片與說明書走完拍照、清晰化、抽取、語音查詢、回原圖
- [ ] OCR 基準（真實名片 20 張）、查詢基準 30 題
- [ ] 新增第 6 種資料包只加設定（單元測試已過，實機未測）

## 🕘 版本歷程
| 版本 | 日期 | commit | 變更 | 為什麼 |
|---|---|---|---|---|
| v0.6.1 | 2026-12-28 | — | 共用模組 android-auto-backup 1.4.0：上一份備份檔不見時會重存（不再假成功）、備份資料夾被刪會重建、超過 7 天的舊備份自動刪但至少留最新 3 份 | 倬 2026-12-28 清空統一備份資料夾後按桌面一鍵備份，顯示 15 個完成但資料夾只有 5 個 App 有檔案：舊模組只比內容雜湊、不檢查上一份還在不在 |
| v0.6.0 | 2026-12-24 | kit/backup-1.3.0 | 共用模組升級：android-auto-backup 1.3.0、android-logkit 1.2.0（kit-add -Force，原檔未改）。桌面「App 備份位置」可以一次把這個 App 的備份改到統一資料夾；App 沒在跑時被叫起來備份不再失敗；「傳給 Claude」的 Log 跟著寫進同一個子資料夾 | 倬要從桌面統一管理各 App 的備份位置（108 號 v0.24.0） |
| v0.5.0 | 2026-12-19 | feat/v0.5.0-backup-trigger | android-auto-backup 1.1.0 → 1.2.0；Manifest 登記 `BackupTriggerProvider`（signature 權限 AGENT） | 桌面 v0.22.0 儀表板要一鍵備份手機上所有自己的 App |
| v0.4.0 | 2026-12-06 | feat/log-upload | android-logkit 1.0.0 → 1.1.0；問題排查紀錄加主要按鈕「傳給 Claude」、上傳狀態與資料夾、「自動傳給 Claude」開關；語音動作 `log_upload`（第 12 個） | 倬要省掉「匯出 → 傳電腦 → 貼給 Claude」，Log 直接進備份資料夾由 Dropsync 同步 |
| v0.3.0 | 2026-12-05 | feat/logkit-backup | 每日自動備份可自選資料夾（android-auto-backup 1.1.0）；問題排查紀錄（android-logkit）：AppLog 每筆寫進 HLog，匯出改成「分享 Log」「存成檔案」並附手機背景限制與結束原因；記錄 CaptureWorker、SyncWorker、語音動作結果碼、匯入、更新失敗 | 倬要求每個 APP 都有可自選資料夾的每日備份與一鍵匯出給 AI 排查的 Log |
| v0.2.0 | 2026-11-10 | feat/auto-backup | 每日自動備份到 `Documents/HoonsorBackup/DataPack/`（含原圖，Dropsync 同步到 Dropbox）；備份 zip 輸出固定（entry 時間＝資料時間、各表依 id 排序、原圖不再壓縮） | 原圖只在手機上，手機遺失就沒了；倬要每天自動備份 |
| v0.1.0 | 2026-10-31 | a119b51 起 | 第一版：5 個資料包、擷取到查詢全流程、電腦網頁 | 倬要拍了就歸檔、用說的查 |

## ➡️ 下一步
0. 倬：實機驗證 v0.2.0 每日自動備份（`Documents/HoonsorBackup/DataPack/` 有 zip、內含 images/；Dropsync 有同步到 Dropbox）
1. 倬：關掉 datapack-web 的 Vercel Authentication（Project Settings › Deployment Protection）
2. ~~簽章與 v0.1.0 正式版~~（2026-11-06 完成）
3. 倬：Obtainium 新增 `https://github.com/hoonsor/APK-DataPack`，手機用 Obtainium 裝正式版（舊的 debug 簽章版要先備份、解除安裝），登入，填 MiniMax 與 Groq 金鑰，掃真實名片與說明書，再用語音總控問「有沒有文具相關的廠商」
4. AI：依實機回報修；量 OCR 基準；照片 APP 實機測過後推 `v1.4.0` tag

## 🐛 已知問題 / 踩坑
- Raphael_Evaluation 留有 146 MB 的 Groonga 殘留檔：資料庫顯示 158 MB，實際資料表 12 MB。擴充已移除，`pgroonga_database_remove()` 跑完大小沒變，MCP 的 postgres 不是超級使用者。不影響功能，只佔 500 MB 額度。沒有重試
- 說明書同型號補拍是接在後面，還沒依印刷頁碼排序，也還沒比「重複頁留較清晰者」，只略過文字完全相同的頁（PRD F09 未完全做到）
- `jv_pack_versions` 表已建，APP 尚未寫入舊版設定
- 直式名片與手寫內容的 OCR 未測
- 語音動作只過 JVM 測試，還沒從語音總控實際呼叫

## ♻️ 可回收候選
<!-- 介面穩定、實機用過後才勾選 -->
- 已套用模組：android-auto-backup 1.1.0（`app/src/main/java/tw/hoonsor/backup/`）、android-logkit 1.1.0（`app/src/main/java/tw/hoonsor/log/`），不要在這裡改，要改先改模組庫
- [ ] 固定輸出的備份 zip（entry 時間固定、圖片不壓縮）｜app/src/main/java/tw/hoonsor/datapack/backup/BackupZip.kt｜其他要備份檔案的 APP 套 android-auto-backup 時都會遇到「zip 每次雜湊不同」，可併入該模組當範例（等實機驗證）
- [ ] Kotlin 個資遮罩｜app/src/main/java/tw/hoonsor/kit/pii/TwPii.kt｜MODULE_PLAN 預定：其他 Android APP 的 Log 遮罩（等實機驗證）
- [ ] Kotlin LLM JSON 修復｜app/src/main/java/tw/hoonsor/kit/llm/LlmJson.kt｜MODULE_PLAN 預定：42 號與之後的 Android APP（等實機驗證）

## 🔁 交接紀錄
### 2026/12/28／電腦 A（v0.6.1 備份模組 1.4.0）
- 完成：共用模組 android-auto-backup 1.4.0：上一份備份檔不見時會重存（不再假成功）、備份資料夾被刪會重建、超過 7 天的舊備份自動刪但至少留最新 3 份。
- 原因：倬 2026-12-28 清空統一備份資料夾後按桌面一鍵備份，顯示 15 個完成但資料夾只有 5 個 App 有檔案：舊模組只比內容雜湊、不檢查上一份還在不在。
- 決定：清除規則是倬選的「超過 7 天就刪，至少留最新 3 份」（上限仍是 7 份）；不全刪是因為很少改資料的 App 會一份都不剩。
- 驗證：模擬器（桌面 debug 版）重現舊版假成功，1.4.0 在「資料夾清空／子資料夾被刪／選的資料夾整個被刪」都會重存，過期清除只動自己的檔；單元測試與編譯由 CI 跑。未驗證：OPPO 實機。
- 下一步：倬更新後在桌面按一次一鍵備份，確認每個 App 的子資料夾都有檔案。

### 2026-12-24／電腦 A（v0.6.0 共用模組升級，由 108 號桌面對話處理）
- 完成：共用模組升級：android-auto-backup 1.3.0、android-logkit 1.2.0（kit-add -Force，原檔未改）。桌面「App 備份位置」可以一次把這個 App 的備份改到統一資料夾；App 沒在跑時被叫起來備份不再失敗；「傳給 Claude」的 Log 跟著寫進同一個子資料夾
- 決定＋原因：次版本號＋1，沿用上次升模組的做法
- 驗證：本機單元測試 53 項全過、正式版編譯通過（版號調整前跑的，版號改後由 CI 再跑）；這個 App 本身沒個別實測換位置
- 未完成／下一步：實機確認：桌面設定 › App 備份位置，選統一資料夾、勾選這個 App、按「改到統一資料夾」，這一列變成 ✓
- 環境：用工作樹從 origin/main 開 kit/backup-1.3.0 分支合併，沒動到其他分支；合併前標籤 pre-merge-v0.6.0

### 2026-12-19｜電腦 A
- 完成：v0.5.0，android-auto-backup 升 1.2.0、Manifest 登記一鍵備份 provider；另把本機一筆沒推送的 Vite 升級（CVE-2026-140097）rebase 到遠端 v0.4.0 之後推上 main
- 決定：版本用 v0.5.0（遠端已有 v0.4.0 Log 上傳）；kit-add 用一般安裝模式（.hoonsor-kit.json 的 files 是空的，-Update 會全部略過）
- 未完成：實機驗證（見任務清單）；沒有在模擬器從桌面實際叫過資料包
- 下一步：倬實機驗證後再打正式版 tag
- 環境：無新增環境變數

### 2026-12-06｜電腦 A
- **完成**：v0.4.0（worktree `D:\dev\wt\APK-DataPack-logkit`，分支 `feat/log-upload`，由 origin/main 切出，未 push）：HLog.java／HLogTest.kt 換成 android-logkit 1.1.0（專案沒有客製，直接覆蓋）；`SettingsScreens.kt` 的 `LogScreen` 加「傳給 Claude」主要按鈕（進行中顯示「整理中…」並停用）、上傳狀態與資料夾、自動上傳開關，原「分享 Log」改次要樣式；`DataPackAgent.kt` 加 `log_upload`（timeout 15 秒）；manifest、AGENT_API、README、AGENTS 同步
- **決定＋原因**：`execute` 在 SDK 背景執行緒，所以 `log_upload` 直接同步呼叫 `HLog.upload`；動作只回檔名不回 Log 內容；標題用統一名稱「上傳 Log」（超過協定的 8 字），`ManifestTest` 的標題長度檢查對 `log_upload` 放行
- **放棄＋原因**：無
- **未完成**：模擬器驗證（主線做）；實機驗證（見任務進度）；push、合併、tag 由主線做
- **下一步**：主線模擬器驗證 → 合併 → 發版（v0.3.0 還沒發，可併成一版）；語音總控 MANUAL.md 加「資料包 › 上傳 Log」（主線統一寫）
- **環境注意**：無新增環境變數；本機建置同上一筆

### 2026-12-05｜電腦 A
- **完成**：v0.3.0（worktree `D:\dev\wt\APK-DataPack-logkit`，分支 `feat/logkit-backup`，未 push）：android-auto-backup 1.0.0 → 1.1.0（專案檔只是舊版、沒有客製，直接換成 1.1.0）；安裝 android-logkit 1.0.0；`App.onCreate` 先 `HLog.init` 再設 `AutoBackup.logger`；Manifest 加 `HLogProvider`；自動備份卡片加「選擇備份資料夾」「改回預設資料夾」；Log 畫面改名「問題排查紀錄」，匯出改用 HLog；記錄點補 CaptureWorker、SyncWorker、Agent execute、從檔案匯入、更新失敗。`testProdDebugUnitTest`（48 項）與 `assembleProdDebug` 通過
- **決定＋原因**：
  - **只留一套 Log**：`AppLog` 的呼叫端（13 處）不動，AppLog 改成「畫面用的環形緩衝＋每筆 `HLog.log`」，不再自己寫 `files/app.log`（啟動時刪舊檔）。原因：HLog 已有檔案輪替、遮罩、當機與結束原因、logcat、分享／存檔，AppLog 再寫一份就是兩套；畫面的即時檢視保留（倬要求）
  - 原本的「一鍵匯出 Log」（FileProvider `.files` 分享 `datapack-log.txt`）換成 HLog 的「分享 Log」「存成檔案」「清除」；`.files` provider 仍給備份分享用，不動
  - 圖片規則：Log 只記數量，不記檔名與資料內容；Agent execute 只記動作名、結果碼、耗時，不記參數（查詢句、記住的事）
  - `AppLog.error` 把例外一併傳給 HLog（匯出檔看得到堆疊），畫面仍只顯示一行
- **放棄＋原因**：把 13 處 `AppLog.*` 全改成 `HLog.*` 並刪掉 AppLog：畫面即時檢視要靠 AppLog 的 StateFlow，HLog 沒有；改呼叫端風險高、沒有好處
- **未完成**：模擬器驗證（主線做）；實機驗證（見任務進度 v0.3.0）；push、合併、tag 由主線做
- **下一步**：主線模擬器驗證 → 合併 main → 推 `v0.3.0` tag（versionCode 由版號推導 = 300）
- **環境注意**：無新增環境變數。本機建置：`JAVA_HOME=C:/Users/hoonsor/.jdks/jbr-21.0.11`，`./gradlew :app:testProdDebugUnitTest :app:assembleProdDebug`

### 2026-11-10｜電腦 A
- **完成**：套用 android-auto-backup（worktree `D:\dev\APK-DataPack-backup`，分支 `feat/auto-backup`，未 push）。`DataPackBackupSource`（appName `DataPack`／LAB `DataPack-LAB`、zip、含原圖）；Manifest 登記 meta-data 與 `BackupJobService`；`App.onCreate` 呼叫 `ensureScheduled`；設定 › 備份與還原加自動備份區塊；版本 0.2.0
- **決定＋原因**：
  - 備份核心本來就寫到 OutputStream（`writeZip`），直接加 `Backup.writeAuto(ctx, out)`（`runBlocking(Dispatchers.IO)`），不用暫存檔再複製；模組自己會先寫到 cacheDir 再算雜湊
  - zip 每次 bytes 相同：entry 時間固定成「資料最後修改時間」（items 的 max(updatedAt, capturedAt)，沒有資料時用 2020-01-01）；自動備份不寫 `exportedAt`（改寫 `dataAt`）；各表與圖片依 id／名稱排序、同名圖只放一次。否則每天雜湊都不同，每天多一份大檔
  - 原圖用 `Deflater.NO_COMPRESSION`（不用 STORED：STORED 要先算 CRC 與大小，每張圖要讀兩次）。JPEG 再壓也小不了，省 CPU 與電
  - 讀圖中途出錯改成整份失敗（以前會吞掉例外，可能寫出壞掉的 zip）；打不開的圖（已從相簿刪掉）仍略過
- **待倬確認**：自動備份含原圖、經 Dropsync 上 Dropbox，和 AGENTS.md「Never：把圖片送雲端」、README「圖片只留在手機」字面上衝突（名片、健康報告的照片會到 Dropbox）。這次依倬的需求做了，預設開。
- **2026-11-11 倬決定「含原圖」**：AGENTS.md Never 規則改成「圖片不送 Supabase 或 AI／OCR 雲端，例外是自動備份 zip 只到倬自己的 Dropbox」，README 同步改寫；合併到 main 並發 v0.2.0
- **未完成**：
  - 匯入只還原文字資料，不會把 zip 裡的 `images/` 放回相簿、也不會補 `localUri`（換機後原圖要手動解壓）
  - 實機驗證：① 設定頁看到狀態，按「立即備份」，`Documents/HoonsorBackup/DataPack/` 出現 zip ② 不改資料再等排程或關開開關，確認沒多一份 ③ Dropsync 有上傳 ④ 用該 zip「從檔案匯入」 ⑤ 原圖多時的檔案大小與耗時（cacheDir 會暫時多一份同大小的檔）
- **環境注意**：APP 升版時 `version` 欄位會變，會多存一份（正常）；手動「立即備份」一律另存一份

### 2026-11-06｜電腦 A
- **完成**：確認 Secrets；main 重跑 CI 後核對 APK 簽章與共用金鑰相同；發布 v0.1.0 正式版（Releases 有正式版與 LAB 版 APK）
- **坑**：tag 打在 `[skip ci]` commit 上不會觸發建置，改用 `gh workflow run build.yml --ref v0.1.0` 補跑（不用刪 tag）
- **未完成**：實機（倬）

### 2026-11-03｜電腦 A
- **完成**：簽章腳本清單加入本 repo；APK-Photo 分支快轉合併進 main 並改 v1.4.0；APK-VoiceHub 的說明書已在 main
- **決定＋原因**：v0.1.0 tag 等 Secrets 寫好才推，避免發出 debug 簽章的正式版（語音總控要同簽章才能呼叫）
- **未完成**：倬執行簽章腳本、發正式版、實機
- **環境注意**：簽章腳本在 `D:\01-Project\36-Claude使用流程改善`（不是 Git repo），金鑰只在 A 的 `%USERPROFILE%\hoonsor-signing`

### 2026-10-31｜電腦 A
- **完成**：PRD、版面、語音動作經倬確認；Supabase `jv_` 資料表；APP v0.1.0；照片 APP 分支；電腦網頁部署
- **決定＋原因**：新 APP＋30 號送件（30 號沒有 Gradle 且承諾照片不經網路）；語音與抽取可經 MiniMax 國際版（倬決定）；檢索改 `ILIKE`（`pgroonga` 佔 146 MB）；每晚匯出沿用 62 號
- **放棄＋原因**：`pgroonga`（額度）；向量檢索（多一個供應商，等基準題庫證明需要）；感知雜湊去重（同模板不同人的名片太像，改用 sha256＋比對鍵）；另寫每晚匯出（62 號已涵蓋）
- **未完成**：見「下一步」。完成定義的實機部分都還沒做
- **下一步**：見上
- **環境注意**：`data/raw/` 有 migration 前備份（不進 Git）；模擬器 Medium_Phone_API_37.0 用 LAB 預覽模式測畫面；新環境變數名稱（web）：`NEXT_PUBLIC_SUPABASE_URL`、`NEXT_PUBLIC_SUPABASE_PUBLISHABLE_KEY`、`AUTH_ALLOWED_EMAILS`；APP 的 AI 金鑰由倬在手機填，不在 repo
- **網址**：https://hoonsor-datapack.vercel.app ；前一版 https://datapack-ipd52knoa-hoonsors-projects.vercel.app
