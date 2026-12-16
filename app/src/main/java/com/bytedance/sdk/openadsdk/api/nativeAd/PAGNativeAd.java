package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.wc;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PAGNativeAd implements PAGClientBidding, PangleAd {
    public PAGNativeAd() {
    }

    public static void loadAd(@NonNull String r3, @NonNull PAGNativeRequest r4, @NonNull PAGNativeAdLoadListener r5) {
        ISDKTypeFactory r6 = wc.qam(r5);
        if (r6 == null) goto L6;
        r6.createADTypeLoaderFactory(r3).createNativeAdLoader().loadAd(r3, r4, r5);
        return;
    }

    public abstract PAGNativeAdData getNativeAdData();

    public abstract void registerViewForInteraction(@NonNull ViewGroup r3, @NonNull List<View> r4, @Nullable List<View> r5, @Nullable View r6, PAGNativeAdInteractionCallback r7);

    public abstract void registerViewForInteraction(@NonNull ViewGroup r3, @NonNull List<View> r4, @Nullable List<View> r5, @Nullable View r6, PAGNativeAdInteractionListener r7);

    public abstract void showPrivacyActivity();

    public static void loadAd(@NonNull String r3, @NonNull PAGNativeRequest r4, @NonNull final PAGNativeAdLoadCallback r5) {
        loadAd(r3, r4, new AnonymousClass1(r5));
    }
}
