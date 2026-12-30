package app.yohanim.extension.applovin;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Replaces the rewarded ads of the AppLovin MAX Unity plugin. No ad is loaded or shown,
 * the game only gets the events it would get for an ad that was watched to the end.
 */
@SuppressWarnings("unused")
public final class MaxUnityAds {
    private static final String TAG = "YohanimPatches";

    /**
     * Real events never arrive before the call that causes them has returned to the game.
     */
    private static final long EVENT_DELAY_MILLISECONDS = 50;

    /**
     * Must be a single thread to keep the events in order, and must not be the main thread,
     * where the plugin would move each event to a thread pool.
     */
    private static final ScheduledExecutorService EXECUTOR = Executors.newSingleThreadScheduledExecutor(runnable -> {
        Thread thread = new Thread(runnable, "yohanim-skip-ads");
        thread.setDaemon(true);
        return thread;
    });

    private MaxUnityAds() {
    }

    /**
     * Injection point.
     */
    public static void loadRewardedAd(String adUnitId) {
        sendEvents(adUnitId, "OnRewardedAdLoadedEvent");
    }

    /**
     * Injection point.
     */
    public static void showRewardedAd(String adUnitId) {
        sendEvents(
                adUnitId,
                "OnRewardedAdDisplayedEvent",
                "OnRewardedAdReceivedRewardEvent",
                "OnRewardedAdHiddenEvent"
        );
    }

    private static void sendEvents(String adUnitId, String... names) {
        EXECUTOR.schedule(() -> {
            for (String name : names) {
                try {
                    Log.d(TAG, name);
                    forwardUnityEvent(createEvent(adUnitId, name));
                } catch (Exception ex) {
                    Log.e(TAG, "Failed to send " + name, ex);
                }
            }
        }, EVENT_DELAY_MILLISECONDS, TimeUnit.MILLISECONDS);
    }

    /**
     * Same fields as MaxUnityAdManager.getAdInfo(), plus the reward.
     */
    private static JSONObject createEvent(String adUnitId, String name) throws JSONException {
        return new JSONObject()
                .put("name", name)
                .put("adUnitId", adUnitId)
                .put("adFormat", "REWARDED")
                .put("networkName", "")
                .put("networkPlacement", "")
                .put("creativeId", "")
                .put("placement", "")
                .put("revenue", "0")
                .put("revenuePrecision", "")
                .put("waterfallInfo", new JSONObject())
                .put("latencyMillis", "0")
                .put("dspName", "")
                .put("rewardLabel", "")
                .put("rewardAmount", "1");
    }

    /**
     * The patch replaces this with a call to MaxUnityAdManager.forwardUnityEvent().
     */
    private static void forwardUnityEvent(JSONObject event) {
        throw new UnsupportedOperationException("Not patched");
    }
}
