package com.vungle.ads.internal.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f81363a;

    public v(String r3) {
        this.f81363a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("mraid Injecting JS ");
        r3.append(this.f81363a);
        return r3.toString();
    }
}
