package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1600cz {
    public final int A00;
    public final String A01;
    public final List<C1599cy> A02;
    public final byte[] A03;

    public C1600cz(int r3, String r4, List<C1599cy> r5, byte[] r6) {
        this.A00 = r3;
        this.A01 = r4;
        if (r5 != null) goto L7;
        List<C1599cy> r7 = Collections.emptyList();
    L5:
        this.A02 = r7;
        this.A03 = r6;
        return;
    L7:
        r7 = Collections.unmodifiableList(r5);
        goto L5
    }
}
