package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1884hd implements Comparator<C1887hh> {
    public C1884hd() {
    }

    private final int A00(C1887hh r3, C1887hh r4) {
        return r3.A02 - r4.A02;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(C1887hh r3, C1887hh r4) {
        return A00(r3, r4);
    }
}
