package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.j;
import kotlin.Unit;
import kotlin.io.CloseableKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {
    public b() {
    }

    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j r3) {
        r3.close();     // Catch: Throwable -> L5
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L5
        CloseableKt.a(r3, null);
        return null;
    L5:
        th = move-exception;
        throw th;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        CloseableKt.a(r3, th);
        throw th;
    }
}
