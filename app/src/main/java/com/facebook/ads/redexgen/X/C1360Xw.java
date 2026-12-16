package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1360Xw {
    public static byte[] A0C;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public boolean A08;
    public final WindowManager A09;
    public final C1359Xu A0A;
    public final Xv A0B;

    static {
        A04();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0C, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 26);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0C = new byte[]{93, 80, 74, 73, 85, 88, 64, 112, 110, 105, 99, 104, 112};
    }

    public C1360Xw() {
        this(null);
    }

    public C1360Xw(Context r5) {
        C1359Xu r3 = null;
        if (r5 == null) goto L14;
        this.A09 = (WindowManager) r5.getSystemService(A02(7, 6, 29));
    L6:
        if (this.A09 != null) goto L8;
        this.A0A = null;
        this.A0B = null;
    L11:
        this.A06 = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        return;
    L8:
        if (N1.A02 < 17) goto L10;
        r3 = A01(r5);
    L10:
        this.A0A = r3;
        this.A0B = Xv.A00();
        goto L11
    L14:
        this.A09 = null;
        goto L6
    }

    public static long A00(long r5, long r7, long r9) {
        long vsyncCount = r9 * ((r5 - r7) / r9);
        long r8 = r7 + vsyncCount;
        if (r5 > r8) goto L9;
        long r3 = r8 - r9;
    L6:
        if ((r8 - r5) >= (r5 - r3)) goto L10;
        return r8;
    L10:
        return r3;
    L9:
        r3 = r8;
        r8 = r8 + r9;
        goto L6
    }

    private C1359Xu A01(Context r4) {
        DisplayManager r3 = (DisplayManager) r4.getSystemService(A02(0, 7, 35));
        if (r3 != null) goto L7;
        return null;
    L7:
        return new C1359Xu(this, r3);
    }

    private void A03() {
        Display defaultDisplay = this.A09.getDefaultDisplay();
        if (defaultDisplay == null) goto L6;
        this.A06 = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
        this.A07 = (this.A06 * 80) / 100;
        return;
    }

    public static /* synthetic */ void A05(C1360Xw r3) {
        r3.A03();
    }

    private boolean A06(long r6, long r8) {
        long r7 = r6 - this.A04;
        long elapsedFrameTimeNs = this.A05;
        if (Math.abs((r8 - elapsedFrameTimeNs) - r7) <= 20000000) goto L6;
        return true;
    L6:
        return false;
    }

    public final long A07(long r19, long r21) {
        long r6 = 1000 * r19;
        long r14 = r6;
        long r3 = r21;
        if (this.A08 == false) goto L13;
        if (r19 == this.A02) goto L8;
        this.A01++;
        this.A00 = this.A03;
    L8:
        if (this.A01 < 6) goto L22;
        long r4 = this.A00 + ((r6 - this.A04) / this.A01);
        if (A06(r4, r21) == false) goto L20;
        this.A08 = false;
        goto L13
    L20:
        r3 = (this.A05 + r4) - this.A04;
        r14 = r4;
        goto L13
    L22:
        if (A06(r6, r21) == false) goto L13;
        this.A08 = false;
    L13:
        if (this.A08 == true) goto L15;
        this.A04 = r6;
        this.A05 = r21;
        this.A01 = 0;
        this.A08 = true;
    L15:
        this.A02 = r19;
        this.A03 = r14;
        if (this.A0B != null) goto L18;
    L19:
        return r3;
    L18:
        if (this.A06 == (-9223372036854775807L)) goto L19;
        long r5 = this.A0B.A04;
        if (r5 != (-9223372036854775807L)) goto L28;
        return r3;
    L28:
        return A00(r3, r5, this.A06) - this.A07;
    }

    public final void A08() {
        if (this.A09 != null) goto L5;
        return;
    L5:
        if (this.A0A == null) goto L7;
        this.A0A.A01();
    L7:
        this.A0B.A07();
    }

    public final void A09() {
        this.A08 = false;
        if (this.A09 == null) goto L9;
        this.A0B.A06();
        if (this.A0A == null) goto L7;
        this.A0A.A00();
    L7:
        A03();
        return;
    }
}
