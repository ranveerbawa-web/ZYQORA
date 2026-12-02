package com.lastwave.app.ads

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log

/**
 * Adsterra Smart Link integration.
 *
 * A Smart Link is a plain URL, so "showing the ad" means opening it in the
 * user's browser. Flow: a song starts -> ad opens -> user returns and listens
 * -> next song starts -> ad opens again, and so on.
 */
object AdsterraConfig {
    /** Your Adsterra ID (informational; the tracking is already inside the URL). */
    const val ADSTERRA_ID = "32608535"

    /** Your Adsterra Smart Link. */
    const val SMART_LINK_URL = "https://asiafilm.org/4/af09008a32896f0da1ab785398db0d03"

    /** Master switch. Set to false to turn all ads off. */
    const val ADS_ENABLED = true

    /** Show an ad every N songs. 1 = every song (as requested). Try 3 or 4 for a friendlier app. */
    const val SHOW_AD_EVERY_N_SONGS = 1
}

class SmartLinkAdManager(context: Context) {
    private val appContext = context.applicationContext
    private var startedActivities = 0
    private var pendingMediaId: String? = null
    private var lastAdMediaId: String? = null
    private var songCounter = 0

    init {
        (appContext as? Application)?.registerActivityLifecycleCallbacks(
            object : Application.ActivityLifecycleCallbacks {
                override fun onActivityStarted(activity: Activity) { startedActivities++ }
                override fun onActivityStopped(activity: Activity) { if (startedActivities > 0) startedActivities-- }
                override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
                override fun onActivityResumed(activity: Activity) {}
                override fun onActivityPaused(activity: Activity) {}
                override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
                override fun onActivityDestroyed(activity: Activity) {}
            },
        )
    }

    /** Call when the player moves to a (new) song. */
    fun onTrackTransition(mediaId: String, playWhenReady: Boolean) {
        pendingMediaId = mediaId
        if (playWhenReady) maybeShowAd()
    }

    /** Call when audio actually starts playing (covers "tap song, then it starts"). */
    fun onPlaybackStarted() {
        if (pendingMediaId != null) maybeShowAd()
    }

    private fun maybeShowAd() {
        val id = pendingMediaId ?: return
        pendingMediaId = null
        if (!AdsterraConfig.ADS_ENABLED) return
        if (id == lastAdMediaId) return // same song resumed / quality swap: no second ad
        lastAdMediaId = id
        songCounter++
        if (songCounter % AdsterraConfig.SHOW_AD_EVERY_N_SONGS.coerceAtLeast(1) != 0) return
        openAd()
    }

    private fun openAd() {
        // Android blocks apps from opening a browser from the background,
        // so ads only open while ZYQORA is on screen.
        if (startedActivities <= 0) return
        try {
            appContext.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(AdsterraConfig.SMART_LINK_URL))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            )
        } catch (e: Exception) {
            Log.w("SmartLinkAd", "Could not open ad link", e)
        }
    }
}
