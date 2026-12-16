package com.facebook.ads.redexgen.X;

import android.media.MediaFormat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1220Sc implements InterfaceC1353Xo, YD, PR {
    public static byte[] A04;
    public InterfaceC1353Xo A00;
    public InterfaceC1353Xo A01;
    public YD A02;
    public YD A03;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{102, 100, 117, 87, 104, 101, 100, 110, 71, 115, 96, 108, 100, 76, 100, 117, 96, 101, 96, 117, 96, 77, 104, 114, 117, 100, 111, 100, 115};
    }

    public C1220Sc() {
    }

    public /* synthetic */ C1220Sc(OR r3) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.PR
    public final void AAM(int r4, Object r5) {
        switch(r4) {
            case 7: goto L8;
            case 8: goto L7;
            case 10000: goto L5;
            default: goto L3;
        };
    L3:
        return;
    L7:
        this.A02 = (YD) r5;
        return;
    L8:
        this.A01 = (InterfaceC1353Xo) r5;
        return;
    L5:
        if (0 != 0) goto L10;
        this.A00 = null;
        this.A03 = null;
        return;
    L10:
        throw new NullPointerException(A00(0, 29, 81));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1353Xo
    public final void AHd(long r8, long r10, C1278Uk r12, MediaFormat r13) {
        if (this.A00 == null) goto L6;
        this.A00.AHd(r8, r10, r12, r13);
    L6:
        if (this.A01 == null) goto L9;
        this.A01.AHd(r8, r10, r12, r13);
        return;
    }
}
