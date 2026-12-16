package com.vungle.ads.internal.network;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f80983a = null;

    static {
        f80983a = new b0();
    }

    public b0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        JsonBuilder r4 = (JsonBuilder) r3;
        Intrinsics.h(r4, "$this$Json");
        r4.g(true);
        r4.e(true);
        r4.f(false);
        r4.d(true);
        return Unit.f86163a;
    }
}
