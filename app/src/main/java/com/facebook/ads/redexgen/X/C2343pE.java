package com.facebook.ads.redexgen.X;

import android.app.Activity;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2343pE {
    public static final C2343pE A04 = null;
    public long A00;
    public boolean A01;
    public final InterfaceC2342pD A02;
    public final InterfaceC2417qR A03;

    static {
        A04 = new C2343pE(new G7(), new G6());
    }

    public C2343pE(InterfaceC2417qR r3, InterfaceC2342pD r4) {
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = true;
        this.A00 = -1;
    }

    public static C2343pE A00() {
        return A04;
    }

    public final synchronized void A01() {
        monitor-enter(this);
        this.A01 = false;     // Catch: Throwable -> L7
        this.A00 = this.A03.A6M();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void A02() {
        monitor-enter(this);
        this.A00 = -1;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean A03() {
        Activity lastResumedActivity = this.A02.A8y();
        boolean r6 = true;
        if (lastResumedActivity == null) goto L6;
        return true;
    L6:
        monitor-enter(C2343pE.class);
    L19:
        th = move-exception;
        throw th;
    L8:
        if (this.A01 == false) goto L12;
        monitor-exit(C2343pE.class);     // Catch: Throwable -> L19
        return true;
    L12:
        if (this.A00 >= 0) goto L14;
    L15:
        monitor-exit(C2343pE.class);     // Catch: Throwable -> L19
        return r6;
    L14:
        if ((this.A03.A6M() - this.A00) < 1000) goto L15;
        r6 = false;
        goto L15
    }
}
