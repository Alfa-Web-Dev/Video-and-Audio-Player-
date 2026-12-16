package com.inmobi.media;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class P implements Comparator {
    public P() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        F6 r5 = (F6) r4;
        F6 r6 = (F6) r3;
        return ComparisonsKt.d(Integer.valueOf(r5.f46530c * r5.f46531d), Integer.valueOf(r6.f46530c * r6.f46531d));
    }
}
