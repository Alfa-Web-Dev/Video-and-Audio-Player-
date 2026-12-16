package com.facebook.ads.redexgen.X;

import java.util.concurrent.Callable;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC2441qp implements Callable<Void> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int[] A06;

    public CallableC2441qp(int[] r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        this.A06 = r3;
        this.A05 = r4;
        this.A01 = r5;
        this.A02 = r6;
        this.A04 = r7;
        this.A00 = r8;
        this.A03 = r9;
    }

    @Nullable
    private final Void A00() throws Exception {
        C0919Fv.A01(this.A06, this.A05, this.A01, this.A02, this.A04, this.A00, this.A03);
        return null;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    public final /* bridge */ /* synthetic */ Void call() throws Exception {
        return A00();
    }
}
