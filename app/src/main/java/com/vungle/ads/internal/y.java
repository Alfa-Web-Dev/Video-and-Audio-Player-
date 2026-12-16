package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sdk.SDKError.Reason f81505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f81506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sdk.SDKError.Builder f81507c;

    public y(Sdk.SDKError.Reason r3, String r4, Sdk.SDKError.Builder r5) {
        this.f81505a = r3;
        this.f81506b = r4;
        this.f81507c = r5;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Logging error: ");
        r3.append(this.f81505a);
        r3.append(" with message: ");
        r3.append(this.f81506b);
        r3.append(", mediation: ");
        r3.append(this.f81507c.getMediationName());
        return r3.toString();
    }
}
