package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;

/* JADX INFO: renamed from: com.inmobi.media.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2843cl implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Call f48109a;

    public C2843cl(Call r3) {
        this.f48109a = r3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Throwable r4 = (Throwable) r3;
        this.f48109a.cancel();
        return Unit.f86163a;
    }
}
