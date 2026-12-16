package com.bytedance.sdk.openadsdk.api.open;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.wc;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PAGAppOpenAd implements PAGClientBidding, PangleAd {
    public PAGAppOpenAd() {
    }

    public static void loadAd(@NonNull String r3, @NonNull PAGAppOpenRequest r4, @NonNull PAGAppOpenAdLoadListener r5) {
        ISDKTypeFactory r6 = wc.qam(r5);
        if (r6 == null) goto L6;
        r6.createADTypeLoaderFactory(r3).createOpenAdLoader().loadAd(r3, r4, r5);
        return;
    }

    public abstract boolean isReady();

    public abstract void setAdInteractionCallback(PAGAppOpenAdInteractionCallback r3);

    public abstract void setAdInteractionListener(PAGAppOpenAdInteractionListener r3);

    @MainThread
    public abstract void show(@Nullable Activity r3);

    public static void loadAd(@NonNull String r3, @NonNull PAGAppOpenRequest r4, @NonNull final PAGAppOpenAdLoadCallback r5) {
        loadAd(r3, r4, new AnonymousClass1(r5));
    }
}
