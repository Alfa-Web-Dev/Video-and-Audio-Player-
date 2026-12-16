package com.vungle.ads.internal.presenter;

import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f81161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f81162b;

    public o(String r3, String r4) {
        this.f81161a = r3;
        this.f81162b = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Blocked sub-frame MRAID command: ");
        r3.append(this.f81161a);
        r3.append(TokenParser.SP);
        r3.append(this.f81162b);
        return r3.toString();
    }
}
