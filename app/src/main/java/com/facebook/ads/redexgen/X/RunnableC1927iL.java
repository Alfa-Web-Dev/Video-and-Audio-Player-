package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1927iL implements Runnable {
    public final /* synthetic */ C7R A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC1927iL(C7R r3, ArrayList r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator r3 = this.A01.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        C1936iU r4 = (C1936iU) r3.next();
        this.A00.A0e(r4.A04, r4.A00, r4.A01, r4.A02, r4.A03);
        goto L4
    L6:
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}
