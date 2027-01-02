<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/domain/model/ModuleUpdateMetadata.kt
package com.tesla.resukisuultra.domain.model
========
package org.bakasu.bakasu.domain.model
>>>>>>>> resukisu/main:manager/common/src/main/java/org/bakasu/bakasu/domain/model/ModuleUpdateMetadata.kt

data class ModuleUpdateMetadata(
    val zipUrl: String,
    val version: String,
    val changelog: String,
    val versionCode: Int = 0,
)
