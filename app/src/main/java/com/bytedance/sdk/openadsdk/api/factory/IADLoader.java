package com.bytedance.sdk.openadsdk.api.factory;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.common.no;

/* JADX INFO: loaded from: classes3.dex */
public interface IADLoader<R extends PAGRequest, L extends no> {
    void loadAd(String r3, R r4, L r5);
}
