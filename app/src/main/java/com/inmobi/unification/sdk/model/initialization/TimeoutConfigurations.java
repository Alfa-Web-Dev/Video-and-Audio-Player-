package com.inmobi.unification.sdk.model.initialization;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.AnalyticsEvents;
import com.inmobi.media.AbstractC3194qk;
import com.inmobi.media.C3218rk;
import com.inmobi.media.Xh;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeoutConfigurations implements Serializable {
    private static final int APPLOVIN_AB_DEFAULT_AUDIO_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_AB_DEFAULT_AUDIO_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_AUDIO_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_AB_DEFAULT_BANNER_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_AB_DEFAULT_BANNER_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_BANNER_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_AB_DEFAULT_INTERSTITIAL_LOAD_TIMEOUT = 29500;
    private static final int APPLOVIN_AB_DEFAULT_INTERSTITIAL_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_INTERSTITIAL_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_AB_DEFAULT_NATIVE_LOAD_TIMEOUT = 14500;
    private static final int APPLOVIN_AB_DEFAULT_NATIVE_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_NATIVE_RETRY_INTERVAL = 1000;

    @NotNull
    private static final String APPLOVIN_KEY = "c_applovin";
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_MUTT_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_MUTT_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_LOAD_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_MUTT_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_LOAD_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_MUTT_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_RETRY_INTERVAL = 1000;

    @NotNull
    public static final C3218rk Companion = null;
    private static final int DEFAULT_AB_AUDIO_LOAD_TIMEOUT = 14500;
    private static final int DEFAULT_AB_BANNER_LOAD_TIMEOUT = 14500;
    private static final int DEFAULT_AB_INTERSTITIAL_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_AB_NATIVE_LOAD_TIMEOUT = 14500;

    @NotNull
    private static final String DEFAULT_KEY = "default";
    private static final int DEFAULT_MAX_RETRIES = 3;
    private static final int DEFAULT_NONAB_AUDIO_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_AUDIO_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_BANNER_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_BANNER_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_INTERSTITIAL_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_INTERSTITIAL_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_NATIVE_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_NATIVE_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_RETRY_INTERVAL = 1000;
    public static final int DEFAULT_TIMEOUT = 15000;

    @NotNull
    private static final JSONObject defaultABAudioMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABAudioRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABAudioloadTimeout = null;

    @NotNull
    private static final JSONObject defaultABBannerMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABBannerRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABBannerloadTimeout = null;

    @NotNull
    private static final JSONObject defaultABIntMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABIntRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABIntloadTimeout = null;

    @NotNull
    private static final JSONObject defaultABNativeMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABNativeRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABNativeloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABAudioMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABAudioMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABAudioRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABAudioloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABBannerMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABBannerMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABBannerRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABBannerloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABIntMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABIntMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABIntRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABIntloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABNativeMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABNativeMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABNativeRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABNativeloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioPreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerLoadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerPreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadIntMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadIntMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadIntPreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadIntRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadIntloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadNativePreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeloadTimeout = null;

    @NotNull
    private static final Function2<JSONObject, Integer, Boolean> validator = null;

    @NotNull
    private MediationConfig mediationConfig;
    private int step4s;

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$ABConfig;", "", "<init>", "()V", "banner", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$AdABConfig;", "int", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "audio", "getBanner", "getInterstitial", "getNative", "getAudio", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ABConfig {

        @NotNull
        private AdABConfig audio;

        @NotNull
        private AdABConfig banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private AdABConfig f5int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdABConfig f6native;

        public ABConfig() {
            TimeoutConfigurations.Companion.getClass();
            this.banner = new AdABConfig(TimeoutConfigurations.f(), TimeoutConfigurations.e(), TimeoutConfigurations.d());
            this.f5int = new AdABConfig(TimeoutConfigurations.i(), TimeoutConfigurations.h(), TimeoutConfigurations.g());
            this.f6native = new AdABConfig(TimeoutConfigurations.l(), TimeoutConfigurations.k(), TimeoutConfigurations.j());
            this.audio = new AdABConfig(TimeoutConfigurations.c(), TimeoutConfigurations.b(), TimeoutConfigurations.a());
        }

        @NotNull
        public final AdABConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdABConfig getBanner() {
            return this.banner;
        }

        @NotNull
        public final AdABConfig getInterstitial() {
            return this.f5int;
        }

        @NotNull
        public final AdABConfig getNative() {
            return this.f6native;
        }

        public final boolean isValid() {
            if (this.banner.isValid() == true) goto L5;
            return false;
        L5:
            if (this.f5int.isValid() == true) goto L7;
            return false;
        L7:
            if (this.f6native.isValid() == true) goto L9;
            return false;
        L9:
            if (this.audio.isValid() == false) goto L16;
            return true;
        L16:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$AdABConfig;", "", "<init>", "()V", "loadTimeout", "Lorg/json/JSONObject;", "retryInterval", "maxRetries", "(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "loadRetryInterval", "maxLoadRetries", "getLoadTimeout", "getRetryInterval", "getMaxRetries", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdABConfig {

        @NotNull
        private JSONObject loadRetryInterval;

        @NotNull
        private JSONObject loadTimeout;

        @NotNull
        private JSONObject maxLoadRetries;

        public AdABConfig() {
            this.loadTimeout = new JSONObject();
            this.loadRetryInterval = new JSONObject();
            this.maxLoadRetries = new JSONObject();
        }

        @NotNull
        public final JSONObject getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final JSONObject getMaxRetries() {
            return this.maxLoadRetries;
        }

        @NotNull
        public final JSONObject getRetryInterval() {
            return this.loadRetryInterval;
        }

        public final boolean isValid() {
            TimeoutConfigurations.Companion.getClass();
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadTimeout, 0)).booleanValue() == true) goto L5;
        L9:
            return false;
        L5:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadRetryInterval, 1)).booleanValue() == false) goto L9;
            if (((Boolean) TimeoutConfigurations.W().invoke(this.maxLoadRetries, 1)).booleanValue() == false) goto L9;
            return true;
        }

        public AdABConfig(@NotNull JSONObject r3, @NotNull JSONObject r4, @NotNull JSONObject r5) {
            Intrinsics.h(r3, "loadTimeout");
            Intrinsics.h(r4, "retryInterval");
            Intrinsics.h(r5, "maxRetries");
            this();
            this.loadTimeout = r3;
            this.loadRetryInterval = r4;
            this.maxLoadRetries = r5;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\tJ\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$AdNonABConfig;", "", "<init>", "()V", "loadTimeout", "Lorg/json/JSONObject;", "muttTimeout", "retryInterval", "maxRetries", "(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "loadRetryInterval", "maxLoadRetries", "getLoadTimeout", "getMuttTimeout", "getRetryInterval", "getMaxRetries", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdNonABConfig {

        @NotNull
        private JSONObject loadRetryInterval;

        @NotNull
        private JSONObject loadTimeout;

        @NotNull
        private JSONObject maxLoadRetries;

        @NotNull
        private JSONObject muttTimeout;

        public AdNonABConfig() {
            this.loadTimeout = new JSONObject();
            this.muttTimeout = new JSONObject();
            this.loadRetryInterval = new JSONObject();
            this.maxLoadRetries = new JSONObject();
        }

        @NotNull
        public final JSONObject getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final JSONObject getMaxRetries() {
            return this.maxLoadRetries;
        }

        @NotNull
        public final JSONObject getMuttTimeout() {
            return this.muttTimeout;
        }

        @NotNull
        public final JSONObject getRetryInterval() {
            return this.loadRetryInterval;
        }

        public final boolean isValid() {
            TimeoutConfigurations.Companion.getClass();
            if (((Boolean) TimeoutConfigurations.W().invoke(this.muttTimeout, 0)).booleanValue() == true) goto L5;
        L11:
            return false;
        L5:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadTimeout, 0)).booleanValue() == false) goto L11;
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadRetryInterval, 1)).booleanValue() == false) goto L11;
            if (((Boolean) TimeoutConfigurations.W().invoke(this.maxLoadRetries, 1)).booleanValue() == false) goto L11;
            return true;
        }

        public AdNonABConfig(@NotNull JSONObject r3, @NotNull JSONObject r4, @NotNull JSONObject r5, @NotNull JSONObject r6) {
            Intrinsics.h(r3, "loadTimeout");
            Intrinsics.h(r4, "muttTimeout");
            Intrinsics.h(r5, "retryInterval");
            Intrinsics.h(r6, "maxRetries");
            this();
            this.loadTimeout = r3;
            this.muttTimeout = r4;
            this.loadRetryInterval = r5;
            this.maxLoadRetries = r6;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\nJ\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$AdPreloadConfig;", "", "<init>", "()V", "preloadTimeout", "Lorg/json/JSONObject;", "muttTimeout", "loadTimeout", "retryInterval", "maxRetries", "(Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "loadRetryInterval", "maxLoadRetries", "getPreloadTimeout", "getMuttTimeout", "getLoadTimeout", "getRetryInterval", "getMaxRetries", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdPreloadConfig {

        @NotNull
        private JSONObject loadRetryInterval;

        @NotNull
        private JSONObject loadTimeout;

        @NotNull
        private JSONObject maxLoadRetries;

        @NotNull
        private JSONObject muttTimeout;

        @NotNull
        private JSONObject preloadTimeout;

        public AdPreloadConfig() {
            this.preloadTimeout = new JSONObject();
            this.muttTimeout = new JSONObject();
            this.loadTimeout = new JSONObject();
            this.loadRetryInterval = new JSONObject();
            this.maxLoadRetries = new JSONObject();
        }

        @NotNull
        public final JSONObject getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final JSONObject getMaxRetries() {
            return this.maxLoadRetries;
        }

        @NotNull
        public final JSONObject getMuttTimeout() {
            return this.muttTimeout;
        }

        @NotNull
        public final JSONObject getPreloadTimeout() {
            return this.preloadTimeout;
        }

        @NotNull
        public final JSONObject getRetryInterval() {
            return this.loadRetryInterval;
        }

        public final boolean isValid() {
            TimeoutConfigurations.Companion.getClass();
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadTimeout, 0)).booleanValue() == true) goto L5;
        L9:
            return false;
        L5:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadRetryInterval, 1)).booleanValue() == false) goto L9;
            if (((Boolean) TimeoutConfigurations.W().invoke(this.maxLoadRetries, 1)).booleanValue() == false) goto L9;
            return true;
        }

        public AdPreloadConfig(@NotNull JSONObject r3, @NotNull JSONObject r4, @NotNull JSONObject r5, @NotNull JSONObject r6, @NotNull JSONObject r7) {
            Intrinsics.h(r3, "preloadTimeout");
            Intrinsics.h(r4, "muttTimeout");
            Intrinsics.h(r5, "loadTimeout");
            Intrinsics.h(r6, "retryInterval");
            Intrinsics.h(r7, "maxRetries");
            this();
            this.preloadTimeout = r3;
            this.muttTimeout = r4;
            this.loadTimeout = r5;
            this.loadRetryInterval = r6;
            this.maxLoadRetries = r7;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$MediationConfig;", "", "<init>", "()V", "ab", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$ABConfig;", "nonAb", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$NonABConfig;", "preload", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$PreloadConfig;", "getABConfig", "getNonABConfig", "getPreloadConfig", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MediationConfig {

        @NotNull
        private ABConfig ab;

        @NotNull
        private NonABConfig nonAb;

        @NotNull
        private PreloadConfig preload;

        public MediationConfig() {
            this.ab = new ABConfig();
            this.nonAb = new NonABConfig();
            this.preload = new PreloadConfig();
        }

        @NotNull
        public final ABConfig getABConfig() {
            return this.ab;
        }

        @NotNull
        public final NonABConfig getNonABConfig() {
            return this.nonAb;
        }

        @NotNull
        public final PreloadConfig getPreloadConfig() {
            return this.preload;
        }

        public final boolean isValid() {
            if (this.ab.isValid() == true) goto L5;
            return false;
        L5:
            if (this.nonAb.isValid() == true) goto L7;
            return false;
        L7:
            if (this.preload.isValid() == false) goto L13;
            return true;
        L13:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$NonABConfig;", "", "<init>", "()V", "banner", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$AdNonABConfig;", "int", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "audio", "getBanner", "getInterstitial", "getNative", "getAudio", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NonABConfig {

        @NotNull
        private AdNonABConfig audio;

        @NotNull
        private AdNonABConfig banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private AdNonABConfig f7int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdNonABConfig f8native;

        public NonABConfig() {
            TimeoutConfigurations.Companion.getClass();
            this.banner = new AdNonABConfig(TimeoutConfigurations.t(), TimeoutConfigurations.r(), TimeoutConfigurations.s(), TimeoutConfigurations.q());
            this.f7int = new AdNonABConfig(TimeoutConfigurations.x(), TimeoutConfigurations.v(), TimeoutConfigurations.w(), TimeoutConfigurations.u());
            this.f8native = new AdNonABConfig(TimeoutConfigurations.B(), TimeoutConfigurations.z(), TimeoutConfigurations.A(), TimeoutConfigurations.y());
            this.audio = new AdNonABConfig(TimeoutConfigurations.p(), TimeoutConfigurations.n(), TimeoutConfigurations.o(), TimeoutConfigurations.m());
        }

        @NotNull
        public final AdNonABConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdNonABConfig getBanner() {
            return this.banner;
        }

        @NotNull
        public final AdNonABConfig getInterstitial() {
            return this.f7int;
        }

        @NotNull
        public final AdNonABConfig getNative() {
            return this.f8native;
        }

        public final boolean isValid() {
            if (this.banner.isValid() == true) goto L5;
            return false;
        L5:
            if (this.f7int.isValid() == true) goto L7;
            return false;
        L7:
            if (this.f8native.isValid() == true) goto L9;
            return false;
        L9:
            if (this.audio.isValid() == false) goto L16;
            return true;
        L16:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$PreloadConfig;", "", "<init>", "()V", "banner", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$AdPreloadConfig;", "int", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "audio", "getBanner", "getInterstitial", "getNative", "getAudio", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PreloadConfig {

        @NotNull
        private AdPreloadConfig audio;

        @NotNull
        private AdPreloadConfig banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private AdPreloadConfig f9int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdPreloadConfig f10native;

        public PreloadConfig() {
            TimeoutConfigurations.Companion.getClass();
            this.banner = new AdPreloadConfig(TimeoutConfigurations.K(), TimeoutConfigurations.J(), TimeoutConfigurations.H(), TimeoutConfigurations.L(), TimeoutConfigurations.I());
            this.f9int = new AdPreloadConfig(TimeoutConfigurations.O(), TimeoutConfigurations.N(), TimeoutConfigurations.Q(), TimeoutConfigurations.P(), TimeoutConfigurations.M());
            this.f10native = new AdPreloadConfig(TimeoutConfigurations.T(), TimeoutConfigurations.S(), TimeoutConfigurations.V(), TimeoutConfigurations.U(), TimeoutConfigurations.R());
            this.audio = new AdPreloadConfig(TimeoutConfigurations.E(), TimeoutConfigurations.D(), TimeoutConfigurations.G(), TimeoutConfigurations.F(), TimeoutConfigurations.C());
        }

        @NotNull
        public final AdPreloadConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdPreloadConfig getBanner() {
            return this.banner;
        }

        @NotNull
        public final AdPreloadConfig getInterstitial() {
            return this.f9int;
        }

        @NotNull
        public final AdPreloadConfig getNative() {
            return this.f10native;
        }

        public final boolean isValid() {
            if (this.banner.isValid() == true) goto L5;
            return false;
        L5:
            if (this.f9int.isValid() == true) goto L7;
            return false;
        L7:
            if (this.f10native.isValid() == true) goto L9;
            return false;
        L9:
            if (this.audio.isValid() == false) goto L16;
            return true;
        L16:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0018\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014¨\u0006 "}, d2 = {"Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations$RenderTimeoutByType;", "", "<init>", "()V", "", "adType", "", "defValue", "getTimeoutByType$media_release", "(Ljava/lang/String;I)I", "getTimeoutByType", "timeout", "", "setTimeoutByType", "(Ljava/lang/String;I)V", "banner", "I", "getBanner$media_release", "()I", "setBanner$media_release", "(I)V", "audio", "getAudio$media_release", "setAudio$media_release", "int", "getInt$media_release", "setInt$media_release", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "getNative$media_release", "setNative$media_release", "Companion", "com/inmobi/unification/sdk/model/initialization/a", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RenderTimeoutByType {

        @NotNull
        public static final a Companion = null;
        private int audio;
        private int banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        private int f11int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private int f12native;

        static {
            Companion = new a();
        }

        public /* synthetic */ RenderTimeoutByType(DefaultConstructorMarker r3) {
            this();
        }

        public final int getAudio$media_release() {
            return this.audio;
        }

        public final int getBanner$media_release() {
            return this.banner;
        }

        public final int getInt$media_release() {
            return this.f11int;
        }

        public final int getNative$media_release() {
            return this.f12native;
        }

        public final int getTimeoutByType$media_release(@NotNull String r3, int r4) {
            Intrinsics.h(r3, "adType");
            int r5 = r3.hashCode();
            if (r5 == (-1396342996)) goto L30;
            if (r5 == (-1052618729)) goto L24;
            if (r5 == 104431) goto L18;
            if (r5 == 93166550) goto L12;
        L35:
            return r4;
        L12:
            if (r3.equals("audio") == false) goto L35;
            int r6 = this.audio;
            if (r6 <= 0) goto L35;
            return r6;
        L18:
            if (r3.equals("int") == false) goto L35;
            int r7 = this.f11int;
            if (r7 <= 0) goto L35;
            return r7;
        L24:
            if (r3.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L35;
            int r8 = this.f12native;
            if (r8 <= 0) goto L35;
            return r8;
        L30:
            if (r3.equals("banner") == false) goto L35;
            int r9 = this.banner;
            if (r9 <= 0) goto L35;
            return r9;
        }

        public final void setAudio$media_release(int r3) {
            this.audio = r3;
        }

        public final void setBanner$media_release(int r3) {
            this.banner = r3;
        }

        public final void setInt$media_release(int r3) {
            this.f11int = r3;
        }

        public final void setNative$media_release(int r3) {
            this.f12native = r3;
        }

        @VisibleForTesting(otherwise = 5)
        public final void setTimeoutByType(@NotNull String r3, int r4) {
            Intrinsics.h(r3, "adType");
            int r5 = r3.hashCode();
            if (r5 == (-1396342996)) goto L27;
            if (r5 == (-1052618729)) goto L22;
            if (r5 == 104431) goto L17;
            if (r5 == 93166550) goto L12;
            return;
        L12:
            if (r3.equals("audio") == false) goto L32;
            this.audio = r4;
            return;
        L32:
            return;
        L17:
            if (r3.equals("int") == false) goto L33;
            this.f11int = r4;
            return;
        L33:
            return;
        L22:
            if (r3.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L34;
            this.f12native = r4;
            return;
        L34:
            return;
        L27:
            if (r3.equals("banner") == true) goto L29;
            return;
        L29:
            this.banner = r4;
        }

        private RenderTimeoutByType() {
        }
    }

    static {
        Companion = new C3218rk();
        defaultNonABBannerloadTimeout = AbstractC3194qk.a(29500, 9500, "default", APPLOVIN_KEY);
        defaultNonABBannerMuttTimeout = AbstractC3194qk.a(29500, 9500, "default", APPLOVIN_KEY);
        defaultNonABBannerMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultNonABBannerRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultNonABIntloadTimeout = AbstractC3194qk.a(29500, 14500, "default", APPLOVIN_KEY);
        defaultNonABIntMuttTimeout = AbstractC3194qk.a(29500, 14500, "default", APPLOVIN_KEY);
        defaultNonABIntMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultNonABIntRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultNonABNativeloadTimeout = AbstractC3194qk.a(29500, 14500, "default", APPLOVIN_KEY);
        defaultNonABNativeMuttTimeout = AbstractC3194qk.a(29500, 14500, "default", APPLOVIN_KEY);
        defaultNonABNativeMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultNonABNativeRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultNonABAudioloadTimeout = AbstractC3194qk.a(29500, 9500, "default", APPLOVIN_KEY);
        defaultNonABAudioMuttTimeout = AbstractC3194qk.a(29500, 9500, "default", APPLOVIN_KEY);
        defaultNonABAudioMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultNonABAudioRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultABBannerloadTimeout = AbstractC3194qk.a(14500, 9500, "default", APPLOVIN_KEY);
        defaultABBannerMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultABBannerRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultABIntloadTimeout = AbstractC3194qk.a(29500, 29500, "default", APPLOVIN_KEY);
        defaultABIntMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultABIntRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultABNativeloadTimeout = AbstractC3194qk.a(14500, 14500, "default", APPLOVIN_KEY);
        defaultABNativeMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultABNativeRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultABAudioloadTimeout = AbstractC3194qk.a(14500, 9500, "default", APPLOVIN_KEY);
        defaultABAudioMaxRetries = AbstractC3194qk.a(3, 3, "default", APPLOVIN_KEY);
        defaultABAudioRetryInterval = AbstractC3194qk.a(1000, 1000, "default", APPLOVIN_KEY);
        defaultPreloadBannerPreloadTimeout = Xh.a("default", 29500);
        defaultPreloadBannerMuttTimeout = Xh.a("default", 29500);
        defaultPreloadBannerLoadTimeout = Xh.a("default", 14500);
        defaultPreloadBannerMaxRetries = Xh.a("default", 3);
        defaultPreloadBannerRetryInterval = Xh.a("default", 1000);
        defaultPreloadIntPreloadTimeout = Xh.a("default", 29500);
        defaultPreloadIntMuttTimeout = Xh.a("default", 29500);
        defaultPreloadIntloadTimeout = Xh.a("default", 29500);
        defaultPreloadIntMaxRetries = Xh.a("default", 3);
        defaultPreloadIntRetryInterval = Xh.a("default", 1000);
        defaultPreloadNativePreloadTimeout = Xh.a("default", 29500);
        defaultPreloadNativeMuttTimeout = Xh.a("default", 29500);
        defaultPreloadNativeloadTimeout = Xh.a("default", 14500);
        defaultPreloadNativeMaxRetries = Xh.a("default", 3);
        defaultPreloadNativeRetryInterval = Xh.a("default", 1000);
        defaultPreloadAudioPreloadTimeout = Xh.a("default", 29500);
        defaultPreloadAudioMuttTimeout = Xh.a("default", 29500);
        defaultPreloadAudioloadTimeout = Xh.a("default", 14500);
        defaultPreloadAudioMaxRetries = Xh.a("default", 3);
        defaultPreloadAudioRetryInterval = Xh.a("default", 1000);
        validator = new k0.a();
    }

    public TimeoutConfigurations() {
        this.step4s = 15000;
        this.mediationConfig = new MediationConfig();
    }

    public static final /* synthetic */ JSONObject A() {
        return defaultNonABNativeRetryInterval;
    }

    public static final /* synthetic */ JSONObject B() {
        return defaultNonABNativeloadTimeout;
    }

    public static final /* synthetic */ JSONObject C() {
        return defaultPreloadAudioMaxRetries;
    }

    public static final /* synthetic */ JSONObject D() {
        return defaultPreloadAudioMuttTimeout;
    }

    public static final /* synthetic */ JSONObject E() {
        return defaultPreloadAudioPreloadTimeout;
    }

    public static final /* synthetic */ JSONObject F() {
        return defaultPreloadAudioRetryInterval;
    }

    public static final /* synthetic */ JSONObject G() {
        return defaultPreloadAudioloadTimeout;
    }

    public static final /* synthetic */ JSONObject H() {
        return defaultPreloadBannerLoadTimeout;
    }

    public static final /* synthetic */ JSONObject I() {
        return defaultPreloadBannerMaxRetries;
    }

    public static final /* synthetic */ JSONObject J() {
        return defaultPreloadBannerMuttTimeout;
    }

    public static final /* synthetic */ JSONObject K() {
        return defaultPreloadBannerPreloadTimeout;
    }

    public static final /* synthetic */ JSONObject L() {
        return defaultPreloadBannerRetryInterval;
    }

    public static final /* synthetic */ JSONObject M() {
        return defaultPreloadIntMaxRetries;
    }

    public static final /* synthetic */ JSONObject N() {
        return defaultPreloadIntMuttTimeout;
    }

    public static final /* synthetic */ JSONObject O() {
        return defaultPreloadIntPreloadTimeout;
    }

    public static final /* synthetic */ JSONObject P() {
        return defaultPreloadIntRetryInterval;
    }

    public static final /* synthetic */ JSONObject Q() {
        return defaultPreloadIntloadTimeout;
    }

    public static final /* synthetic */ JSONObject R() {
        return defaultPreloadNativeMaxRetries;
    }

    public static final /* synthetic */ JSONObject S() {
        return defaultPreloadNativeMuttTimeout;
    }

    public static final /* synthetic */ JSONObject T() {
        return defaultPreloadNativePreloadTimeout;
    }

    public static final /* synthetic */ JSONObject U() {
        return defaultPreloadNativeRetryInterval;
    }

    public static final /* synthetic */ JSONObject V() {
        return defaultPreloadNativeloadTimeout;
    }

    public static final /* synthetic */ Function2 W() {
        return validator;
    }

    public static final /* synthetic */ JSONObject a() {
        return defaultABAudioMaxRetries;
    }

    public static final /* synthetic */ JSONObject b() {
        return defaultABAudioRetryInterval;
    }

    public static final /* synthetic */ JSONObject c() {
        return defaultABAudioloadTimeout;
    }

    public static final /* synthetic */ JSONObject d() {
        return defaultABBannerMaxRetries;
    }

    public static final /* synthetic */ JSONObject e() {
        return defaultABBannerRetryInterval;
    }

    public static final /* synthetic */ JSONObject f() {
        return defaultABBannerloadTimeout;
    }

    public static final /* synthetic */ JSONObject g() {
        return defaultABIntMaxRetries;
    }

    public static final /* synthetic */ JSONObject h() {
        return defaultABIntRetryInterval;
    }

    public static final /* synthetic */ JSONObject i() {
        return defaultABIntloadTimeout;
    }

    public static final /* synthetic */ JSONObject j() {
        return defaultABNativeMaxRetries;
    }

    public static final /* synthetic */ JSONObject k() {
        return defaultABNativeRetryInterval;
    }

    public static final /* synthetic */ JSONObject l() {
        return defaultABNativeloadTimeout;
    }

    public static final /* synthetic */ JSONObject m() {
        return defaultNonABAudioMaxRetries;
    }

    public static final /* synthetic */ JSONObject n() {
        return defaultNonABAudioMuttTimeout;
    }

    public static final /* synthetic */ JSONObject o() {
        return defaultNonABAudioRetryInterval;
    }

    public static final /* synthetic */ JSONObject p() {
        return defaultNonABAudioloadTimeout;
    }

    public static final /* synthetic */ JSONObject q() {
        return defaultNonABBannerMaxRetries;
    }

    public static final /* synthetic */ JSONObject r() {
        return defaultNonABBannerMuttTimeout;
    }

    public static final /* synthetic */ JSONObject s() {
        return defaultNonABBannerRetryInterval;
    }

    public static final /* synthetic */ JSONObject t() {
        return defaultNonABBannerloadTimeout;
    }

    public static final /* synthetic */ JSONObject u() {
        return defaultNonABIntMaxRetries;
    }

    public static final /* synthetic */ JSONObject v() {
        return defaultNonABIntMuttTimeout;
    }

    public static final /* synthetic */ JSONObject w() {
        return defaultNonABIntRetryInterval;
    }

    public static final /* synthetic */ JSONObject x() {
        return defaultNonABIntloadTimeout;
    }

    public static final /* synthetic */ JSONObject y() {
        return defaultNonABNativeMaxRetries;
    }

    public static final /* synthetic */ JSONObject z() {
        return defaultNonABNativeMuttTimeout;
    }

    public final MediationConfig X() {
        return this.mediationConfig;
    }

    public final int Y() {
        return this.step4s;
    }

    public final boolean Z() {
        if (this.step4s >= 0) goto L5;
        return false;
    L5:
        if (this.mediationConfig.isValid() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final void a0() {
        int r3 = this.step4s;
        if (r3 > 0) goto L6;
        r3 = 15000;
    L6:
        this.step4s = r3;
    }

    public static final boolean a(JSONObject r3, int r4) {
        Intrinsics.h(r3, "param");
        Iterator<String> r5 = r3.keys();
        Intrinsics.g(r5, "keys(...)");
        boolean r6 = true;
    L4:
        if (r5.hasNext() == false) goto L8;
        if (r3.getInt(r5.next()) >= r4) goto L4;
        r6 = false;
        goto L4
    L8:
        return r6;
    }
}
