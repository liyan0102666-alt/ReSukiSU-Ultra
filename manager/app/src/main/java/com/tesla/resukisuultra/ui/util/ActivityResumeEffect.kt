<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/ui/util/ActivityResumeEffect.kt
package com.tesla.resukisuultra.ui.util
========
package org.bakasu.bakasu.ui.util
>>>>>>>> resukisu/main:manager/common/src/main/java/org/bakasu/bakasu/ui/util/ActivityResumeEffect.kt

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle

/**
 * Runs [block] when the current Activity reaches RESUMED and again after every later resume.
 */
@Composable
fun ActivityResumeEffect(
    vararg keys: Any?,
    block: suspend () -> Unit,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentBlock by rememberUpdatedState(block)

    LaunchedEffect(lifecycleOwner, *keys) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            currentBlock()
        }
    }
}
