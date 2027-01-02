<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/ui/component/profile/AppProfileConfig.kt
package com.tesla.resukisuultra.ui.component.profile
========
package org.bakasu.bakasu.ui.component.profile
>>>>>>>> resukisu/main:manager/mobile/src/main/java/org/bakasu/bakasu/ui/component/profile/AppProfileConfig.kt

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.FolderDelete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
<<<<<<<< HEAD:manager/app/src/main/java/com/tesla/resukisuultra/ui/component/profile/AppProfileConfig.kt
import com.tesla.resukisuultra.R
import com.tesla.resukisuultra.domain.model.AppProfile
import com.tesla.resukisuultra.ui.component.settings.SettingsSwitchWidget
========
import org.bakasu.bakasu.R
import org.bakasu.bakasu.domain.model.AppProfile
import org.bakasu.bakasu.ui.component.settings.SettingsSwitchWidget
>>>>>>>> resukisu/main:manager/mobile/src/main/java/org/bakasu/bakasu/ui/component/profile/AppProfileConfig.kt

@Composable
fun AppProfileConfig(
    enabled: Boolean,
    profile: AppProfile,
    defaultUmountModules: Boolean = profile.umountModules,
    onProfileChange: (AppProfile) -> Unit,
) {
    SettingsSwitchWidget(
        icon = Icons.TwoTone.FolderDelete,
        title = stringResource(R.string.profile_umount_modules),
        description = stringResource(R.string.profile_umount_modules_summary),
        checked = if (enabled) {
            profile.umountModules
        } else {
            defaultUmountModules
        },
        enabled = enabled,
        onCheckedChange = {
            onProfileChange(
                profile.copy(
                    umountModules = it,
                    nonRootUseDefault = false,
                ),
            )
        },
    )
}

@Preview
@Composable
private fun AppProfileConfigPreview() {
    var profile by remember { mutableStateOf(AppProfile("")) }
    AppProfileConfig(enabled = false, profile = profile) {
        profile = it
    }
}
