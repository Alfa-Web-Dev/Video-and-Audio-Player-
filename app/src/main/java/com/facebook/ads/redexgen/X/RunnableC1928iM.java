package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1928iM implements Runnable {
    public final /* synthetic */ C7R A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC1928iM(C7R r3, ArrayList r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator r3 = this.A01.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        C1935iT change = (C1935iT) r3.next();
        this.A00.A0c(change);
        goto L4
    L6:
        this.A01.clear();
        this.A00.A03.remove(this.A01);
    }
}
