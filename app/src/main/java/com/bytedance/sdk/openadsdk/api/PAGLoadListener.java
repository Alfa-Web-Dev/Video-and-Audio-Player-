package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.common.no;

/* JADX INFO: loaded from: classes3.dex */
public interface PAGLoadListener<Ad> extends no {
    @MainThread
    void onAdLoaded(Ad r3);

    @Override // com.bytedance.sdk.openadsdk.common.no
    @MainThread
    void onError(int r3, String r4);
}
