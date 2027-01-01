package zed.rainxch.core.data.services.dhizuku

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import zed.rainxch.core.data.services.dhizuku.model.DhizukuStatus

/**
 * API 23 compatibility stub.
 *
 * Dhizuku is an optional silent-install backend and is disabled for the Android
 * 6.0 TV build. Standard PackageInstaller remains available.
 */
@Suppress("UNUSED_PARAMETER")
open class DhizukuServiceManager(
    private val context: Context,
) {
    private val _status = MutableStateFlow(DhizukuStatus.NOT_INSTALLED)
    val status: StateFlow<DhizukuStatus> = _status.asStateFlow()

    fun initialize() {
        _status.value = DhizukuStatus.NOT_INSTALLED
    }

    fun refreshStatus() {
        _status.value = DhizukuStatus.NOT_INSTALLED
    }

    open suspend fun awaitReady(timeoutMs: Long = DEFAULT_READY_TIMEOUT_MS): Boolean = false

    fun requestPermission() = Unit

    open suspend fun getService(): IDhizukuInstallerService? = null

    companion object {
        private const val DEFAULT_READY_TIMEOUT_MS = 5_000L
    }
}
