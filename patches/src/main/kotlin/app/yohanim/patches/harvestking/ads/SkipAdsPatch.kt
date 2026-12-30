package app.yohanim.patches.harvestking.ads

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.yohanim.patches.shared.Constants.COMPATIBILITY_HARVEST_KING
import com.android.tools.smali.dexlib2.AccessFlags

private const val EXTENSION_CLASS = "Lapp/yohanim/extension/applovin/MaxUnityAds;"

@Suppress("unused")
val skipAdsPatch = patch(
    name = "Skip ads",
    description = "Gives the reward of rewarded ads instantly without showing them, and removes all other ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_HARVEST_KING)

    extendWith("extensions/extension.mpe")

    execute {
        // Let the extension send events to the game.
        ForwardUnityEventFingerprint.method.apply {
            setAccessFlags(accessFlags and AccessFlags.PRIVATE.value.inv() or AccessFlags.PUBLIC.value)
        }
        ExtensionForwardUnityEventFingerprint.method.addInstructions(
            0,
            """
                invoke-static { p0 }, ${ForwardUnityEventFingerprint.method}
                return-void
            """
        )

        // Rewarded ads are always ready, and showing one only sends the events of a fully watched ad.
        IsRewardedAdReadyFingerprint.method.returnEarly(true)
        mapOf(
            LoadRewardedAdFingerprint to "loadRewardedAd",
            ShowRewardedAdFingerprint to "showRewardedAd"
        ).forEach { (fingerprint, extensionMethod) ->
            fingerprint.method.addInstructions(
                0,
                """
                    invoke-static { p1 }, $EXTENSION_CLASS->$extensionMethod(Ljava/lang/String;)V
                    return-void
                """
            )
        }

        // All other ads never load, which the game handles the same as having no ad to show.
        IsInterstitialReadyFingerprint.method.returnEarly(false)
        IsAppOpenAdReadyFingerprint.method.returnEarly(false)
        listOf(
            LoadInterstitialFingerprint,
            ShowInterstitialFingerprint,
            LoadAppOpenAdFingerprint,
            ShowAppOpenAdFingerprint,
            CreateAdViewFingerprint,
            LoadAdViewFingerprint,
            ShowAdViewFingerprint
        ).forEach { it.method.returnEarly() }
    }
}
