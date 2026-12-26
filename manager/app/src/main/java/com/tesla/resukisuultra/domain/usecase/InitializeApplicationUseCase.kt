<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/domain/usecase/InitializeApplicationUseCase.kt
package com.tesla.resukisuultra.domain.usecase

import com.tesla.resukisuultra.data.AppSettingsRepository
import com.tesla.resukisuultra.data.startup.ApplicationInitializationRepository
import com.tesla.resukisuultra.data.startup.StartupRepository
========
package org.bakasu.bakasu.domain.usecase

import org.bakasu.bakasu.data.AppSettingsRepository
import org.bakasu.bakasu.data.companion.CompanionBridgeRepository
import org.bakasu.bakasu.data.startup.ApplicationInitializationRepository
import org.bakasu.bakasu.data.startup.StartupRepository
>>>>>>>> resukisu/main:manager/common/src/main/java/org/bakasu/bakasu/domain/usecase/InitializeApplicationUseCase.kt

class InitializeApplicationUseCase(
    private val settingsRepository: AppSettingsRepository,
    private val startupRepository: StartupRepository,
    private val initializationRepository: ApplicationInitializationRepository,
    private val companionBridgeRepository: CompanionBridgeRepository,
) {
    suspend operator fun invoke() {
        runCatching {
            settingsRepository.preload()
            // Register the bridge before the first Activity resumes, then load its saved peer.
            companionBridgeRepository.refresh()
            initializationRepository.initialize()
        }.onSuccess {
            startupRepository.markReady()
        }.onFailure { error ->
            startupRepository.markFailed(error)
        }
    }
}
