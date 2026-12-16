package com.vungle.ads.internal.platform;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f81109a = null;

    static {
        f81109a = new d();
    }

    public d() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Throwable r4 = (Throwable) r3;
        Intrinsics.h(r4, "it");
        return r4.getCause();
    }
}
