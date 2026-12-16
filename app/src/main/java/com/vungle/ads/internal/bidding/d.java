package com.vungle.ads.internal.bidding;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f80408a = null;

    static {
        f80408a = new d();
    }

    public d() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        JsonBuilder r4 = (JsonBuilder) r3;
        Intrinsics.h(r4, "$this$Json");
        r4.g(true);
        r4.e(true);
        r4.f(false);
        return Unit.f86163a;
    }
}
