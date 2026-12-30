package app.yohanim.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_HARVEST_KING = Compatibility(
        name = "Harvest King",
        packageName = "com.semruk.harvestking",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xF5B82E,
        targets = listOf(
            // The patch only uses the AppLovin MAX Unity bridge, which keeps its names between app versions.
            AppTarget(version = null, isExperimental = true),
            AppTarget(version = "20.2")
        )
    )
}
