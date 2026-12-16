package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.libraries.ads.mobile.sdk.common.BaseSignalRequestBuilder;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/BaseSignalRequestBuilder;", "T", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequestBuilder;", "", "signalType", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class BaseSignalRequestBuilder<T extends BaseSignalRequestBuilder<T>> extends BaseRequestBuilder<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f33695m;

    public BaseSignalRequestBuilder(String r3, String r4) {
        Intrinsics.h(r3, "signalType");
        super(r4);
        this.f33695m = r3;
    }

    protected final String u() {
        return this.f33695m;
    }
}
