package com.vungle.ads.internal.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f81242a = null;

    static {
        f81242a = new a();
    }

    public a() {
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
