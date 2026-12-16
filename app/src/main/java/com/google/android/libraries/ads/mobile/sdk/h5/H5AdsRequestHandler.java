package com.google.android.libraries.ads.mobile.sdk.h5;

import ads_mobile_sdk.p71;
import ads_mobile_sdk.r71;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/h5/H5AdsRequestHandler;", "", "", "url", "", "a", "(Ljava/lang/String;)Z", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class H5AdsRequestHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r71 f33799a;

    public final boolean a(String r7) {
        Intrinsics.h(r7, "url");
        r71 r3 = this.f33799a;
        r3.getClass();
        Intrinsics.h(r7, "url");
        if (r3.a(r7) == true) goto L6;
        return false;
    L6:
        Intrinsics.h(r7, "url");
        BuildersKt.d(r3.f13561g, null, null, new p71(r3, r7, null), 3, null);
        return true;
    }
}
