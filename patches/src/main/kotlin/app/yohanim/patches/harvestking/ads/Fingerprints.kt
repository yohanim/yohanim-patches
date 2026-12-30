package app.yohanim.patches.harvestking.ads

import app.morphe.patcher.Fingerprint

// Java side of the AppLovin MAX Unity plugin. Unity calls it by name, so it is not obfuscated.
// Parameters are only declared where needed, because some of them changed between plugin versions.
private const val AD_MANAGER_CLASS = "Lcom/applovin/mediation/unity/MaxUnityAdManager;"

// Sends an event to the game. Has this signature since plugin 5.11.
internal object ForwardUnityEventFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "forwardUnityEvent",
    returnType = "V",
    parameters = listOf("Lorg/json/JSONObject;")
)

internal object LoadRewardedAdFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "loadRewardedAd",
    returnType = "V"
)

internal object IsRewardedAdReadyFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "isRewardedAdReady",
    returnType = "Z"
)

internal object ShowRewardedAdFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "showRewardedAd",
    returnType = "V"
)

internal object LoadInterstitialFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "loadInterstitial",
    returnType = "V"
)

internal object IsInterstitialReadyFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "isInterstitialReady",
    returnType = "Z"
)

internal object ShowInterstitialFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "showInterstitial",
    returnType = "V"
)

internal object LoadAppOpenAdFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "loadAppOpenAd",
    returnType = "V"
)

internal object IsAppOpenAdReadyFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "isAppOpenAdReady",
    returnType = "Z"
)

internal object ShowAppOpenAdFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "showAppOpenAd",
    returnType = "V"
)

// Banners and MRecs.
internal object CreateAdViewFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "createAdView",
    returnType = "V"
)

internal object LoadAdViewFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "loadAdView",
    returnType = "V"
)

internal object ShowAdViewFingerprint : Fingerprint(
    definingClass = AD_MANAGER_CLASS,
    name = "showAdView",
    returnType = "V"
)

// Empty extension method, which the patch fills with a call to the app.
internal object ExtensionForwardUnityEventFingerprint : Fingerprint(
    definingClass = "Lapp/yohanim/extension/applovin/MaxUnityAds;",
    name = "forwardUnityEvent"
)
