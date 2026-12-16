package com.vungle.ads.internal.ui;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f81332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f81333c;

    public c(int r3, int r4, Intent r5) {
        this.f81331a = r3;
        this.f81332b = r4;
        this.f81333c = r5;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("onActivityResult: ");
        r3.append(this.f81331a);
        r3.append(", ");
        r3.append(this.f81332b);
        r3.append(", ");
        r3.append(this.f81333c);
        return r3.toString();
    }
}
