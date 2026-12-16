package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.TreeSet;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C07307w implements MK {
    public static byte[] A03;

    @MetaExoPlayerCustomization
    public long A00;

    @MetaExoPlayerCustomization
    public final long A01;

    @MetaExoPlayerCustomization
    public final TreeSet<C1683eL> A02;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_NO_RENEGOTIATION);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{-9, 8, -5, -11, 6, -43, -13, -11, -6, -9};
    }

    public C07307w(long r3) {
        this.A01 = r3;
        this.A02 = new TreeSet(new C1697eZ());
    }

    @MetaExoPlayerCustomization
    public static int A00(C1683eL r5, C1683eL r6) {
        if ((r5.A00 - r6.A00) != 0) goto L7;
        return r5.A0A(r6);
    L7:
        if (r5.A00 >= r6.A00) goto L10;
        return -1;
    L10:
        return 1;
    }

    private void A03(InterfaceC1673eB r6, long r7) {
        AbstractC1093Mt.A02(A01(0, 10, 23));
    L4:
        if ((this.A00 + r7) <= this.A01) goto L8;
        if (this.A02.isEmpty() == true) goto L8;
        r6.AJn(this.A02.first());
    L8:
        AbstractC1093Mt.A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1672eA
    public final void AHA(InterfaceC1673eB r5, C1683eL r6) {
        this.A02.add(r6);
        this.A00 += r6.A01;
        A03(r5, 0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1672eA
    public final void AHB(InterfaceC1673eB r5, C1683eL r6) {
        this.A02.remove(r6);
        this.A00 -= r6.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1672eA
    public final void AHC(InterfaceC1673eB r3, C1683eL r4, C1683eL r5) {
        AHB(r3, r4);
        AHA(r3, r5);
    }

    @Override // com.facebook.ads.redexgen.X.MK
    public final void AHD(InterfaceC1673eB r4, String r5, long r6, long r8) {
        if (r8 == (-1)) goto L6;
        A03(r4, r8);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MK
    public final boolean AK2() {
        return true;
    }
}
