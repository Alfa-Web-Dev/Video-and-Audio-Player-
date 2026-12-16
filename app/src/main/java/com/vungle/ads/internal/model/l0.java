package com.vungle.ads.internal.model;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 implements Comparator {
    public l0() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(Boolean.valueOf(((b) r4).j()), Boolean.valueOf(((b) r3).j()));
    }
}
