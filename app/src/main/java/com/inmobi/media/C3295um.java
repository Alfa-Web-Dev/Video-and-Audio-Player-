package com.inmobi.media;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: renamed from: com.inmobi.media.um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3295um implements Comparator {
    public C3295um() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r5, Object r6) {
        Pair r7 = (Pair) r5;
        System.out.println(((C3170pl) r7.j()).f49001c + " " + r7.k());
        Double r8 = (Double) r7.k();
        Pair r9 = (Pair) r6;
        System.out.println(((C3170pl) r9.j()).f49001c + " " + r9.k());
        return ComparisonsKt.d(r8, (Double) r9.k());
    }
}
