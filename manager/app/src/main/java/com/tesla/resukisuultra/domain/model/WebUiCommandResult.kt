<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/domain/model/WebUiCommandResult.kt
package com.tesla.resukisuultra.domain.model
========
package org.bakasu.bakasu.domain.model
>>>>>>>> resukisu/main:manager/common/src/main/java/org/bakasu/bakasu/domain/model/WebUiCommandResult.kt

import kotlinx.serialization.Serializable

@Serializable
data class WebUiCommandResult(
    val code: Int,
    val stdout: String,
    val stderr: String,
)
