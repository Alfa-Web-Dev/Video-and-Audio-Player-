package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TC implements MM {
    public static final List<TD> A01 = null;
    public final Handler A00;

    static {
        A01 = new ArrayList(50);
    }

    public TC(Handler r3) {
        this.A00 = r3;
    }

    public static TD A00() {
        List<TD> r3 = A01;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (A01.isEmpty() == false) goto L9;
        TD r4 = new TD(null);     // Catch: Throwable -> L11
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r4;
    L9:
        r4 = A01.remove(A01.size() - 1);     // Catch: Throwable -> L11
        goto L7
    }

    public static void A01(TD r3) {
        List<TD> r4 = A01;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (A01.size() >= 50) goto L7;
        A01.add(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    public static /* synthetic */ void A02(TD r3) {
        A01(r3);
    }

    public final boolean A03(Runnable r3) {
        return this.A00.post(r3);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final Looper A93() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final boolean AAR(int r3) {
        return this.A00.hasMessages(r3);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final TD ADX(int r3) {
        return A00().A01(this.A00.obtainMessage(r3), this);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final TD ADY(int r3, int r4, int r5) {
        return A00().A01(this.A00.obtainMessage(r3, r4, r5), this);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final TD ADZ(int r3, int r4, int r5, Object r6) {
        return A00().A01(this.A00.obtainMessage(r3, r4, r5, r6), this);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final TD ADa(int r3, Object r4) {
        return A00().A01(this.A00.obtainMessage(r3, r4), this);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final void AJl(int r3) {
        this.A00.removeMessages(r3);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final boolean AKT(int r3) {
        return this.A00.sendEmptyMessage(r3);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final boolean AKU(int r3, long r4) {
        return this.A00.sendEmptyMessageAtTime(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.MM
    public final boolean AKW(ML r3) {
        return ((TD) r3).A03(this.A00);
    }
}
