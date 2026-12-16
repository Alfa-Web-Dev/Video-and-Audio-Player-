package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1489bC {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public C1464an A06;
    public C1488bB A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public int[] A0B;
    public int[] A0C;
    public long[] A0D;
    public long[] A0E;
    public boolean[] A0F;
    public boolean[] A0G;
    public final C1084Mk A0H;

    public C1489bC() {
        this.A0E = new long[0];
        this.A0C = new int[0];
        this.A0B = new int[0];
        this.A0D = new long[0];
        this.A0G = new boolean[0];
        this.A0F = new boolean[0];
        this.A0H = new C1084Mk();
    }

    public final long A00(int r3) {
        return this.A0D[r3];
    }

    public final void A01() {
        this.A01 = 0;
        this.A05 = 0;
        this.A09 = false;
        this.A08 = false;
        this.A0A = false;
        this.A07 = null;
    }

    public final void A02(int r3) {
        this.A0H.A0d(r3);
        this.A08 = true;
        this.A0A = true;
    }

    public final void A03(int r3, int r4) {
        this.A01 = r3;
        this.A00 = r4;
        if (this.A0C.length >= r3) goto L6;
        this.A0E = new long[r3];
        this.A0C = new int[r3];
    L6:
        if (this.A0B.length >= r4) goto L9;
        int r5 = (r4 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
        this.A0B = new int[r5];
        this.A0D = new long[r5];
        this.A0G = new boolean[r5];
        this.A0F = new boolean[r5];
        return;
    }

    public final void A04(C1084Mk r4) {
        r4.A0k(this.A0H.A0l(), 0, this.A0H.A0A());
        this.A0H.A0f(0);
        this.A0A = false;
    }

    public final void A05(Q3 r4) throws IOException {
        r4.readFully(this.A0H.A0l(), 0, this.A0H.A0A());
        this.A0H.A0f(0);
        this.A0A = false;
    }

    public final boolean A06(int r3) {
        if (this.A08 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A0F[r3] == false) goto L8;
        return true;
    }
}
