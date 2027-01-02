package zed.rainxch.githubstore.app.diagnostics

import android.content.Context
import co.touchlab.kermit.Logger
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Every run is logged: the log never leaves the device unless shared, and the run that crashed is
// the one worth sharing. Each start appends a session header; the writer trims the file at 2 MB.
object DiagnosticSession {
    @Volatile
    private var writer: KermitDiagnosticLogWriter? = null

    fun install(context: Context) {
        if (writer != null) return
        writer =
            KermitDiagnosticLogWriter(logFile = File(context.filesDir, SESSION_LOG_PATH)).also {
                val timestamp = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).format(Date())
                it.startSession("=== diagnostic session $timestamp ===")
                Logger.addLogWriter(it)
            }
    }

    fun readLog(): String = writer?.read().orEmpty()

    fun clearLog() {
        writer?.clear()
    }

    private const val SESSION_LOG_PATH = "diagnostics/app.log"
}
