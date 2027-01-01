package zed.rainxch.core.data.services.shizuku

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import zed.rainxch.core.data.services.shizuku.model.ShizukuStatus

/**
 * API 23 compatibility stub.
 *
 * Shizuku API 13.1.4 declares minSdk 24, so the optional silent-install backend
 * is disabled in the Android 6.0 TV build. Standard PackageInstaller remains enabled.
 */
@Suppress("UNUSED_PARAMETER")
open class ShizukuServiceManager(
    private val context: Context,
) {
    private val _status = MutableStateFlow(ShizukuStatus.NOT_INSTALLED)
    val status: StateFlow<ShizukuStatus> = _status.asStateFlow()

    fun initialize() {
        _status.value = ShizukuStatus.NOT_INSTALLED
    }

    fun refreshStatus() {
        _status.value = ShizukuStatus.NOT_INSTALLED
    }

    open suspend fun awaitReady(timeoutMs: Long = DEFAULT_READY_TIMEOUT_MS): Boolean = false

    fun requestPermission() = Unit

    open suspend fun getService(): IShizukuInstallerService? = null

    companion object {
        private const val DEFAULT_READY_TIMEOUT_MS = 5_000L
        const val SHIZUKU_PERMISSION_REQUEST_CODE = 1001
    }
}
