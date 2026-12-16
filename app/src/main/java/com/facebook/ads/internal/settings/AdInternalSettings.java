package com.facebook.ads.internal.settings;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdInternalSettings {
    private static final String BOOL_AUTOPLAY_ON_MOBILE_KEY = "BOOL_AUTOPLAY_ON_MOBILE_KEY";
    private static final String BOOL_DEBUGGER_STATE_KEY = "BOOL_DEBUGGER_STATE_KEY";
    private static final String BOOL_DEBUG_BUILD_KEY = "BOOL_DEBUG_BUILD_KEY";
    public static final String BOOL_EXPLICIT_TEST_MODE_KEY = "BOOL_EXPLICIT_TEST_MODE_KEY";
    public static final String BOOL_MIXED_AUDIENCE_KEY = "BOOL_MIXED_AUDIENCE_KEY";
    private static final String BOOL_VIDEO_AUTOPLAY_KEY = "BOOL_VIDEO_AUTOPLAY_KEY";
    private static final String BOOL_VISIBLE_ANIMATION_KEY = "BOOL_VISIBLE_ANIMATION_KEY";
    public static final String DATA_PROCESSING_OPTIONS_COUNTRY_KEY = "DATA_PROCESSING_OPTIONS_COUNTRY_KEY";
    public static final String DATA_PROCESSING_OPTIONS_KEY = "DATA_PROCESSING_OPTIONS_KEY";
    public static final String DATA_PROCESSING_OPTIONS_STATE_KEY = "DATA_PROCESSING_OPTIONS_STATE_KEY";
    private static final String LIST_TEST_DEVICES_KEY = "LIST_TEST_DEVICES_KEY";
    public static final String SRL_INTEGRATION_ERROR_MODE_KEY = "SRL_INTEGRATION_ERROR_MODE_KEY";
    public static final String STR_AD_TEST_TYPE_KEY = "STR_AD_TEST_TYPE_KEY";
    public static final String STR_MEDIATION_SERVICE_KEY = "STR_MEDIATION_SERVICE_KEY";
    private static final String STR_URL_PREFIX_KEY = "STR_URL_PREFIX_KEY";
    public static final String TEST_AD_TYPE_KEY = "TEST_AD_TYPE_KEY";
    public static final AtomicBoolean sDataProcessingOptionsUpdate = null;
    public static final MultithreadedBundleWrapper sSettingsBundle = null;

    static {
        sSettingsBundle = new MultithreadedBundleWrapper();
        sDataProcessingOptionsUpdate = new AtomicBoolean(false);
    }

    public AdInternalSettings() {
    }

    public static void addTestDevice(String r3) {
        getTestDevicesList().add(r3);
    }

    public static void addTestDevices(Collection<String> r3) {
        getTestDevicesList().addAll(r3);
    }

    public static void clearTestDevices() {
        getTestDevicesList().clear();
    }

    @Nullable
    public static String getMediationService() {
        return sSettingsBundle.getString(STR_MEDIATION_SERVICE_KEY, null);
    }

    public static ArrayList<String> getTestDevicesList() {
        MultithreadedBundleWrapper r3 = sSettingsBundle;
        ArrayList<String> r4 = r3.getStringArrayList(LIST_TEST_DEVICES_KEY);
        if (r4 != null) goto L6;
        ArrayList<String> r5 = new ArrayList();
        r3.putStringArrayList(LIST_TEST_DEVICES_KEY, r5);
        return r5;
    L6:
        return r4;
    }

    @Nullable
    public static String getUrlPrefix() {
        return sSettingsBundle.getString(STR_URL_PREFIX_KEY, null);
    }

    public static boolean isDebugBuild() {
        return sSettingsBundle.getBoolean(BOOL_DEBUG_BUILD_KEY, false);
    }

    public static boolean isDebuggerOn() {
        return sSettingsBundle.getBoolean(BOOL_DEBUGGER_STATE_KEY, false);
    }

    public static boolean isExplicitTestMode() {
        return sSettingsBundle.getBoolean(BOOL_EXPLICIT_TEST_MODE_KEY, false);
    }

    public static boolean isTestMode(Context r3) {
        return DynamicLoaderFactory.makeLoader(r3).createAdSettingsApi().isTestMode(r3);
    }

    public static boolean isVideoAutoplay() {
        return sSettingsBundle.getBoolean(BOOL_VIDEO_AUTOPLAY_KEY);
    }

    public static boolean isVideoAutoplayOnMobile() {
        return sSettingsBundle.getBoolean(BOOL_AUTOPLAY_ON_MOBILE_KEY, false);
    }

    public static boolean isVisibleAnimation() {
        return sSettingsBundle.getBoolean(BOOL_VISIBLE_ANIMATION_KEY, false);
    }

    public static void setDataProcessingOptions(String[] r3, @Nullable Integer r4, @Nullable Integer r5) {
        MultithreadedBundleWrapper r6 = sSettingsBundle;
        monitor-enter(r6);
        sDataProcessingOptionsUpdate.set(true);     // Catch: Throwable -> L7
        r6.putStringArray(DATA_PROCESSING_OPTIONS_KEY, r3);     // Catch: Throwable -> L7
        r6.putInteger(DATA_PROCESSING_OPTIONS_COUNTRY_KEY, r4);     // Catch: Throwable -> L7
        r6.putInteger(DATA_PROCESSING_OPTIONS_STATE_KEY, r5);     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setDebugBuild(boolean r3) {
        DynamicLoader r4 = DynamicLoaderFactory.getDynamicLoader();
        if (r4 == null) goto L6;
        if (r3 == false) goto L6;
        r4.createAdSettingsApi().turnOnDebugger();
    L6:
        sSettingsBundle.putBoolean(BOOL_DEBUG_BUILD_KEY, r3);
    }

    public static void setMediationService(String r3) {
        sSettingsBundle.putString(STR_MEDIATION_SERVICE_KEY, r3);
    }

    public static void setTestMode(boolean r3) {
        sSettingsBundle.putBoolean(BOOL_EXPLICIT_TEST_MODE_KEY, r3);
    }

    public static void setUrlPrefix(@Nullable String r3) {
        sSettingsBundle.putString(STR_URL_PREFIX_KEY, r3);
    }

    public static void setVideoAutoplay(boolean r3) {
        sSettingsBundle.putBoolean(BOOL_VIDEO_AUTOPLAY_KEY, r3);
    }

    public static void setVideoAutoplayOnMobile(boolean r3) {
        sSettingsBundle.putBoolean(BOOL_AUTOPLAY_ON_MOBILE_KEY, r3);
    }

    public static void setVisibleAnimation(boolean r3) {
        sSettingsBundle.putBoolean(BOOL_VISIBLE_ANIMATION_KEY, r3);
    }

    public static void turnOnSDKDebugger(Context r3) {
        DynamicLoader r4 = DynamicLoaderFactory.getDynamicLoader();
        if (r4 == null) goto L6;
        r4.createAdSettingsApi().turnOnDebugger();
        return;
    L6:
        sSettingsBundle.putBoolean(BOOL_DEBUGGER_STATE_KEY, true);
    }
}
