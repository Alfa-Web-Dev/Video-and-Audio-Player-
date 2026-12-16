package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1929iN implements Runnable {
    public final /* synthetic */ C7R A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC1929iN(C7R r3, ArrayList r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator r3 = this.A01.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        AbstractC1980jE holder = (AbstractC1980jE) r3.next();
        this.A00.A0d(holder);
        goto L4
    L6:
        this.A01.clear();
        this.A00.A01.remove(this.A01);
    }
}
