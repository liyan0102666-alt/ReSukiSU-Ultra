<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/data/startup/ApplicationInitializationRepository.kt
package com.tesla.resukisuultra.data.startup
========
package org.bakasu.bakasu.data.startup
>>>>>>>> resukisu/main:manager/common/src/main/java/org/bakasu/bakasu/data/startup/ApplicationInitializationRepository.kt

import android.annotation.SuppressLint
import android.app.Application
import android.system.Os
import android.util.Log
import coil.Coil
import coil.ImageLoader
<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/data/startup/ApplicationInitializationRepository.kt
import com.tesla.resukisuultra.data.flash.FlashRepository
import com.tesla.resukisuultra.data.shell.KsuCliRepository
import com.tesla.resukisuultra.data.theme.MonetCompatColorSource
========
>>>>>>>> resukisu/main:manager/common/src/main/java/org/bakasu/bakasu/data/startup/ApplicationInitializationRepository.kt
import com.topjohnwu.superuser.internal.MainShell
import java.io.File
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.bakasu.bakasu.data.flash.FlashRepository
import org.bakasu.bakasu.data.shell.KsuCliRepository

class ApplicationInitializationRepository(
    private val application: Application,
    private val imageLoader: ImageLoader,
    private val applicationScope: CoroutineScope,
    private val flashRepository: FlashRepository,
    private val ksuCliRepository: KsuCliRepository,
) {
    @SuppressLint("RestrictedApi")
    fun initialize() {
        MainShell.setBuilder(ksuCliRepository.generateMainShellBuilder())
        Coil.setImageLoader(imageLoader)
        File(application.dataDir, "webroot").mkdirs()
        Os.setenv("TMPDIR", application.cacheDir.absolutePath, true)
        applicationScope.launch {
            runCatching { flashRepository.getInstallEnvironment() }.onFailure {
                if (it is CancellationException) throw it
                Log.w("ApplicationInit", "Failed to preload install environment", it)
            }
        }
    }
}
