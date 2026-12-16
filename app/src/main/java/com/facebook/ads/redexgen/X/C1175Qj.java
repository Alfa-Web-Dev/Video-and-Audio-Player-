package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1175Qj implements InterfaceC1328Wm {
    public int A00;
    public int A01;
    public int A02;
    public C1326Wk[] A03;
    public final int A04;
    public final boolean A05;
    public final byte[] A06;

    public C1175Qj(boolean r3, int r4) {
        this(r3, r4, 0);
    }

    public C1175Qj(boolean r6, int r7, int r8) {
        boolean r3 = false;
        if (r7 <= 0) goto L13;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A07(r4);
        if (r8 < 0) goto L8;
        r3 = true;
    L8:
        AbstractC1062Ln.A07(r3);
        this.A05 = r6;
        this.A04 = r7;
        this.A01 = r8;
        this.A03 = new C1326Wk[r8 + 100];
        if (r8 <= 0) goto L14;
        this.A06 = new byte[r8 * r7];
        int r5 = 0;
    L11:
        if (r5 >= r8) goto L17;
        C1326Wk[] r9 = this.A03;
        byte[] r10 = this.A06;
        r9[r5] = new C1326Wk(r10, r5 * r7);
        r5 = r5 + 1;
        goto L11
    L17:
        return;
    L14:
        this.A06 = null;
        return;
    L13:
        r4 = false;
        goto L5
    }

    public final synchronized int A00() {
        monitor-enter(this);
        int r3 = this.A00 * this.A04;
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void A01() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.A05 == false) goto L6;
        A02(0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public final synchronized void A02(int r3) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (r3 >= this.A02) goto L6;
        boolean targetBufferSizeReduced = true;
    L7:
        this.A02 = r3;     // Catch: Throwable -> L12
        if (targetBufferSizeReduced == false) goto L10;
        ALo();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L6:
        targetBufferSizeReduced = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1328Wm
    public final synchronized C1326Wk A4Z() {
        monitor-enter(this);
        this.A00++;     // Catch: Throwable -> L11
        if (this.A01 <= 0) goto L6;
        C1326Wk[] r3 = this.A03;     // Catch: Throwable -> L11
        int r4 = this.A01 - 1;     // Catch: Throwable -> L11
        this.A01 = r4;     // Catch: Throwable -> L11
        C1326Wk r5 = (C1326Wk) AbstractC1062Ln.A01(r3[r4]);     // Catch: Throwable -> L11
        this.A03[this.A01] = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return r5;
    L6:
        r5 = new C1326Wk(new byte[this.A04], 0);     // Catch: Throwable -> L11
        if (this.A00 <= this.A03.length) goto L9;
        this.A03 = (C1326Wk[]) Arrays.copyOf(this.A03, this.A03.length * 2);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1328Wm
    public final int A8u() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1328Wm
    public final synchronized void AIs(C1326Wk r4) {
        monitor-enter(this);
        C1326Wk[] r3 = this.A03;     // Catch: Throwable -> L6
        int r5 = this.A01;     // Catch: Throwable -> L6
        this.A01 = r5 + 1;     // Catch: Throwable -> L6
        r3[r5] = r4;     // Catch: Throwable -> L6
        this.A00--;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1328Wm
    public final synchronized void AIt(InterfaceC1327Wl r4) {
        monitor-enter(this);
    L3:
        if (r4 == null) goto L5;
        C1326Wk[] r3 = this.A03;     // Catch: Throwable -> L8
        int r5 = this.A01;     // Catch: Throwable -> L8
        this.A01 = r5 + 1;     // Catch: Throwable -> L8
        r3[r5] = r4.A7U();     // Catch: Throwable -> L8
        this.A00--;     // Catch: Throwable -> L8
        r4 = r4.ADT();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    L5:
        notifyAll();     // Catch: Throwable -> L8
        monitor-exit(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1328Wm
    public final synchronized void ALo() {
        monitor-enter(this);
        int r3 = N1.A05(this.A02, this.A04);     // Catch: Throwable -> L25
        int targetAllocationCount = this.A00;     // Catch: Throwable -> L25
        int r4 = Math.max(0, r3 - targetAllocationCount);     // Catch: Throwable -> L25
        int targetAllocationCount2 = this.A01;     // Catch: Throwable -> L25
        if (r4 < targetAllocationCount2) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.A06 == null) goto L22;
        int lowIndex = 0;
        int targetAllocationCount3 = this.A01;     // Catch: Throwable -> L25
        int highIndex = targetAllocationCount3 - 1;     // Catch: Throwable -> L25
    L10:
        if (lowIndex > highIndex) goto L18;
        C1326Wk highAllocation = (C1326Wk) AbstractC1062Ln.A01(this.A03[lowIndex]);     // Catch: Throwable -> L25
        if (highAllocation.A01 == this.A06) goto L13;
        C1326Wk lowAllocation = (C1326Wk) AbstractC1062Ln.A01(this.A03[highIndex]);     // Catch: Throwable -> L25
        if (lowAllocation.A01 != this.A06) goto L16;
        this.A03[lowIndex] = lowAllocation;     // Catch: Throwable -> L25
        int targetAllocationCount4 = highIndex - 1;     // Catch: Throwable -> L25
        this.A03[highIndex] = highAllocation;     // Catch: Throwable -> L25
        highIndex = targetAllocationCount4;
        lowIndex = lowIndex + 1;     // Catch: Throwable -> L25
        goto L10
    L16:
        highIndex = highIndex - 1;     // Catch: Throwable -> L25
        goto L10
    L13:
        lowIndex = lowIndex + 1;     // Catch: Throwable -> L25
        goto L10
    L18:
        r4 = Math.max(r4, lowIndex);     // Catch: Throwable -> L25
        int targetAllocationCount5 = this.A01;     // Catch: Throwable -> L25
        if (r4 < targetAllocationCount5) goto L22;
        monitor-exit(this);
        return;
    L22:
        C1326Wk[] r5 = this.A03;     // Catch: Throwable -> L25
        int targetAvailableCount = this.A01;     // Catch: Throwable -> L25
        Arrays.fill(r5, r4, targetAvailableCount, null);     // Catch: Throwable -> L25
        this.A01 = r4;     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    }
}
