package com.vungle.ads.internal.model;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f80814a;

    public k0(String r3) {
        this.f80814a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Intrinsics.h((MatchResult) r3, "it");
        return this.f80814a;
    }
}
