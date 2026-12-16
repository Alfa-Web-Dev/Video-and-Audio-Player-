package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.webkit.Profile;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSettings {
    public static final boolean DEBUG = false;

    @Keep
    public static final enum IntegrationErrorMode extends Enum<IntegrationErrorMode> {
        private static final /* synthetic */ IntegrationErrorMode[] $VALUES = null;
        public static final IntegrationErrorMode INTEGRATION_ERROR_CALLBACK_MODE = null;
        public static final IntegrationErrorMode INTEGRATION_ERROR_CRASH_DEBUG_MODE = null;
        public static final long serialVersionUID = 1;

        private static /* synthetic */ IntegrationErrorMode[] $values() {
            return new IntegrationErrorMode[]{INTEGRATION_ERROR_CRASH_DEBUG_MODE, INTEGRATION_ERROR_CALLBACK_MODE};
        }

        static {
            INTEGRATION_ERROR_CRASH_DEBUG_MODE = new IntegrationErrorMode("INTEGRATION_ERROR_CRASH_DEBUG_MODE", 0);
            INTEGRATION_ERROR_CALLBACK_MODE = new IntegrationErrorMode("INTEGRATION_ERROR_CALLBACK_MODE", 1);
            $VALUES = $values();
        }

        private IntegrationErrorMode(String r3, int r4) {
            super(r3, r4);
        }

        public static IntegrationErrorMode valueOf(String r3) {
            return (IntegrationErrorMode) Enum.valueOf(IntegrationErrorMode.class, r3);
        }

        public static IntegrationErrorMode[] values() {
            return (IntegrationErrorMode[]) $VALUES.clone();
        }
    }

    @Keep
    public static final enum TestAdType extends Enum<TestAdType> implements Serializable {
        private static final /* synthetic */ TestAdType[] $VALUES = null;
        public static final TestAdType CAROUSEL_IMG_SQUARE_APP_INSTALL = null;
        public static final TestAdType CAROUSEL_IMG_SQUARE_LINK = null;
        public static final TestAdType DEFAULT = null;
        public static final TestAdType IMG_16_9_APP_INSTALL = null;
        public static final TestAdType IMG_16_9_LINK = null;
        public static final TestAdType PLAYABLE = null;
        public static final TestAdType VIDEO_HD_16_9_15S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_16_9_15S_LINK = null;
        public static final TestAdType VIDEO_HD_16_9_46S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_16_9_46S_LINK = null;
        public static final TestAdType VIDEO_HD_9_16_39S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_9_16_39S_LINK = null;
        public static final long serialVersionUID = 1;
        private final String adTypeString;
        private final String humanReadable;

        private static /* synthetic */ TestAdType[] $values() {
            return new TestAdType[]{DEFAULT, IMG_16_9_APP_INSTALL, IMG_16_9_LINK, VIDEO_HD_16_9_46S_APP_INSTALL, VIDEO_HD_16_9_46S_LINK, VIDEO_HD_16_9_15S_APP_INSTALL, VIDEO_HD_16_9_15S_LINK, VIDEO_HD_9_16_39S_APP_INSTALL, VIDEO_HD_9_16_39S_LINK, CAROUSEL_IMG_SQUARE_APP_INSTALL, CAROUSEL_IMG_SQUARE_LINK, PLAYABLE};
        }

        static {
            DEFAULT = new TestAdType("DEFAULT", 0, "DEFAULT", Profile.DEFAULT_PROFILE_NAME);
            IMG_16_9_APP_INSTALL = new TestAdType("IMG_16_9_APP_INSTALL", 1, "IMG_16_9_APP_INSTALL", "Image App install");
            IMG_16_9_LINK = new TestAdType("IMG_16_9_LINK", 2, "IMG_16_9_LINK", "Image link");
            VIDEO_HD_16_9_46S_APP_INSTALL = new TestAdType("VIDEO_HD_16_9_46S_APP_INSTALL", 3, "VID_HD_16_9_46S_APP_INSTALL", "Video 46 sec App install");
            VIDEO_HD_16_9_46S_LINK = new TestAdType("VIDEO_HD_16_9_46S_LINK", 4, "VID_HD_16_9_46S_LINK", "Video 46 sec link");
            VIDEO_HD_16_9_15S_APP_INSTALL = new TestAdType("VIDEO_HD_16_9_15S_APP_INSTALL", 5, "VID_HD_16_9_15S_APP_INSTALL", "Video 15 sec App install");
            VIDEO_HD_16_9_15S_LINK = new TestAdType("VIDEO_HD_16_9_15S_LINK", 6, "VID_HD_16_9_15S_LINK", "Video 15 sec link");
            VIDEO_HD_9_16_39S_APP_INSTALL = new TestAdType("VIDEO_HD_9_16_39S_APP_INSTALL", 7, "VID_HD_9_16_39S_APP_INSTALL", "Video 39 sec App install");
            VIDEO_HD_9_16_39S_LINK = new TestAdType("VIDEO_HD_9_16_39S_LINK", 8, "VID_HD_9_16_39S_LINK", "Video 39 sec link");
            CAROUSEL_IMG_SQUARE_APP_INSTALL = new TestAdType("CAROUSEL_IMG_SQUARE_APP_INSTALL", 9, "CAROUSEL_IMG_SQUARE_APP_INSTALL", "Carousel App install");
            CAROUSEL_IMG_SQUARE_LINK = new TestAdType("CAROUSEL_IMG_SQUARE_LINK", 10, "CAROUSEL_IMG_SQUARE_LINK", "Carousel link");
            PLAYABLE = new TestAdType("PLAYABLE", 11, "PLAYABLE", "Playable ad");
            $VALUES = $values();
        }

        private TestAdType(String r3, int r4, String r5, String r6) {
            super(r3, r4);
            this.adTypeString = r5;
            this.humanReadable = r6;
        }

        public static TestAdType valueOf(String r3) {
            return (TestAdType) Enum.valueOf(TestAdType.class, r3);
        }

        public static TestAdType[] values() {
            return (TestAdType[]) $VALUES.clone();
        }

        public String getAdTypeString() {
            return this.adTypeString;
        }

        public String getHumanReadable() {
            return this.humanReadable;
        }
    }

    public AdSettings() {
    }

    public static void addTestDevice(String r3) {
        AdInternalSettings.addTestDevice(r3);
    }

    public static void addTestDevices(Collection<String> r3) {
        AdInternalSettings.addTestDevices(r3);
    }

    public static void clearTestDevices() {
        AdInternalSettings.clearTestDevices();
    }

    @Nullable
    public static String getMediationService() {
        return AdInternalSettings.getMediationService();
    }

    public static TestAdType getTestAdType() {
        MultithreadedBundleWrapper r3 = AdInternalSettings.sSettingsBundle;
        Serializable r4 = r3.getSerializable(AdInternalSettings.TEST_AD_TYPE_KEY);
        if ((r4 instanceof TestAdType) == true) goto L7;
        TestAdType r5 = TestAdType.DEFAULT;
        r3.putSerializable(AdInternalSettings.TEST_AD_TYPE_KEY, r5);
        return r5;
    L7:
        return (TestAdType) r4;
    }

    @Nullable
    public static String getUrlPrefix() {
        return AdInternalSettings.getUrlPrefix();
    }

    public static boolean isMixedAudience() {
        return AdInternalSettings.sSettingsBundle.getBoolean(AdInternalSettings.BOOL_MIXED_AUDIENCE_KEY, false);
    }

    public static boolean isTestMode(Context r3) {
        return AdInternalSettings.isTestMode(r3);
    }

    public static boolean isVideoAutoplay() {
        return AdInternalSettings.isVideoAutoplay();
    }

    public static boolean isVideoAutoplayOnMobile() {
        return AdInternalSettings.isVideoAutoplayOnMobile();
    }

    public static void setDataProcessingOptions(String[] r3) {
        AdInternalSettings.setDataProcessingOptions(r3, null, null);
    }

    public static void setDebugBuild(boolean r3) {
        AdInternalSettings.setDebugBuild(r3);
    }

    public static void setIntegrationErrorMode(IntegrationErrorMode r3) {
        AdInternalSettings.sSettingsBundle.putSerializable(AdInternalSettings.SRL_INTEGRATION_ERROR_MODE_KEY, r3);
    }

    public static void setMediationService(String r3) {
        AdInternalSettings.setMediationService(r3);
    }

    public static void setMixedAudience(boolean r3) {
        AdInternalSettings.sSettingsBundle.putBoolean(AdInternalSettings.BOOL_MIXED_AUDIENCE_KEY, r3);
    }

    public static void setTestAdType(TestAdType r3) {
        AdInternalSettings.sSettingsBundle.putSerializable(AdInternalSettings.TEST_AD_TYPE_KEY, r3);
    }

    public static void setTestMode(boolean r3) {
        AdInternalSettings.setTestMode(r3);
    }

    public static void setUrlPrefix(@Nullable String r3) {
        AdInternalSettings.setUrlPrefix(r3);
    }

    public static void setVideoAutoplay(boolean r3) {
        AdInternalSettings.setVideoAutoplay(r3);
    }

    public static void setVideoAutoplayOnMobile(boolean r3) {
        AdInternalSettings.setVideoAutoplayOnMobile(r3);
    }

    public static void setVisibleAnimation(boolean r3) {
        AdInternalSettings.setVisibleAnimation(r3);
    }

    public static void turnOnSDKDebugger(Context r3) {
        AdInternalSettings.turnOnSDKDebugger(r3);
    }

    public static void setDataProcessingOptions(String[] r3, int r4, int r5) {
        AdInternalSettings.setDataProcessingOptions(r3, Integer.valueOf(r4), Integer.valueOf(r5));
    }
}
