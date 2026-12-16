package com.bytedance.sdk.openadsdk.api;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public interface PAGExpressAdWrapperListener extends PAGAdWrapperListener {
    void onAdDismissed();

    void onAdShow(View r3, int r4);

    void onRenderFail(View r3, String r4, int r5);

    void onRenderSuccess(View r3, float r4, float r5);
}
