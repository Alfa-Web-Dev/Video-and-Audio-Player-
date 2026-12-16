package com.google.android.libraries.ads.mobile.sdk.signal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/Signal;", "", "", "signalString", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class Signal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33990a;

    public Signal(String r3) {
        Intrinsics.h(r3, "signalString");
        this.f33990a = r3;
    }

    public final String a() {
        return this.f33990a;
    }
}
