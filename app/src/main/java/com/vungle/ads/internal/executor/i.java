package com.vungle.ads.internal.executor;

import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.OutOfMemory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f80574a;

    public i(j r3) {
        this.f80574a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = l.a("submit callable error in ");
        r3.append(this.f80574a.a());
        new OutOfMemory(r3.toString()).logErrorNoReturnValue$vungle_ads_release();
        return Unit.f86163a;
    }
}
