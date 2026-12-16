package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class AudienceNetworkAds {
    public static final String TAG = "FBAudienceNetwork";

    @Keep
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdFormat {
        public static final int BANNER = 1;
        public static final int INTERSTITIAL = 2;
        public static final int NATIVE = 4;
        public static final int NATIVE_BANNER = 5;
        public static final int REWARDED_VIDEO = 6;
        public static final int UNKNOWN = 0;
    }

    @Keep
    public interface InitListener {
        void onInitialized(InitResult r3);
    }

    @Keep
    public interface InitResult {
        String getMessage();

        boolean isSuccess();
    }

    @Keep
    public interface InitSettingsBuilder {
        void initialize();

        InitSettingsBuilder withInitListener(InitListener r3);

        InitSettingsBuilder withMediationService(String r3);

        InitSettingsBuilder withPlacementIds(List<String> r3);
    }

    private AudienceNetworkAds() {
    }

    public static InitSettingsBuilder buildInitSettings(Context r3) {
        Preconditions.checkNotNull(r3, "Context can not be null.");
        return new com.facebook.ads.internal.api.InitSettingsBuilder(r3);
    }

    public static int getAdFormatForPlacement(Context r3, String r4) {
        return DynamicLoaderFactory.makeLoader(r3).createAudienceNetworkAdsApi().getAdFormatForPlacement(r4);
    }

    public static void initialize(Context r3) {
        Preconditions.checkNotNull(r3, "Context can not be null.");
        DynamicLoaderFactory.initialize(r3, null, null, false);
    }

    public static boolean isInitialized(Context r3) {
        if (DynamicLoaderFactory.getDynamicLoader() != null) goto L7;
        return false;
    L7:
        return DynamicLoaderFactory.makeLoader(r3).createAudienceNetworkAdsApi().isInitialized();
    }
}
