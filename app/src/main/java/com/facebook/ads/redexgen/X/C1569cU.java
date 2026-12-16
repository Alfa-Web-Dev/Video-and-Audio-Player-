package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1569cU {
    public static final Comparator<C1569cU> A02 = null;
    public final int A00;
    public final C1570cV A01;

    static {
        A02 = new C1568cT();
    }

    public C1569cU(C1570cV r3, int r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public /* synthetic */ C1569cU(C1570cV r3, int r4, C1567cS r5) {
        this(r3, r4);
    }

    public static /* synthetic */ int A00(C1569cU r3) {
        return r3.A00;
    }

    public static /* synthetic */ int A01(C1569cU r3, C1569cU r4) {
        return Integer.compare(r3.A01.A00, r4.A01.A00);
    }

    public static /* synthetic */ C1570cV A02(C1569cU r3) {
        return r3.A01;
    }

    public static /* synthetic */ Comparator A03() {
        return A02;
    }
}
