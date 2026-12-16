package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1991jP implements Comparator<Thread> {
    public final /* synthetic */ C1992jQ A00;
    public final /* synthetic */ Thread A01;

    public C1991jP(C1992jQ r3, Thread r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    private final int A00(Thread r3, Thread r4) {
        if (r3 != r4) goto L6;
        return 0;
    L6:
        if (r3 != this.A01) goto L10;
        return -1;
    L10:
        if (r4 != this.A01) goto L14;
        return 1;
    L14:
        return r4.getName().compareTo(r3.getName());
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Thread r3, Thread r4) {
        return A00(r3, r4);
    }
}
