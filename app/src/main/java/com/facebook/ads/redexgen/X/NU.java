package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class NU {
    public static byte[] A0A;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public C1669e7 A06;
    public String A07;
    public Map<String, String> A08;
    public byte[] A09;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 44);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0A = new byte[]{64, 124, 113, 52, 97, 102, 125, 52, 121, 97, 103, 96, 52, 118, 113, 52, 103, 113, 96, 58};
    }

    public NU() {
        this.A01 = 1;
        this.A08 = Collections.emptyMap();
        this.A02 = -1;
    }

    @MetaExoPlayerCustomization
    public NU(NX r3) {
        this.A05 = r3.A06;
        this.A04 = r3.A05;
        this.A01 = r3.A01;
        this.A09 = r3.A0A;
        this.A08 = r3.A09;
        this.A03 = r3.A04;
        this.A02 = r3.A03;
        this.A07 = r3.A08;
        this.A00 = r3.A00;
        this.A06 = r3.A07;
    }

    public /* synthetic */ NU(NX r3, NT r4) {
        this(r3);
    }

    public final NU A02(int r3) {
        this.A00 = r3;
        return this;
    }

    public final NU A03(long r3) {
        this.A02 = r3;
        return this;
    }

    public final NU A04(long r3) {
        this.A03 = r3;
        return this;
    }

    public final NU A05(long r3) {
        this.A04 = r3;
        return this;
    }

    public final NU A06(Uri r3) {
        this.A05 = r3;
        return this;
    }

    @MetaExoPlayerCustomization
    public final NU A07(C1669e7 r3) {
        this.A06 = r3;
        return this;
    }

    public final NU A08(String r3) {
        this.A07 = r3;
        return this;
    }

    @MetaExoPlayerCustomization
    public final NX A09() {
        AbstractC1062Ln.A03(this.A05, A00(0, 20, 56));
        Uri r3 = this.A05;
        long r4 = this.A04;
        int r6 = this.A01;
        byte[] r7 = this.A09;
        Map<String, String> r8 = this.A08;
        long r9 = this.A03;
        long r11 = this.A02;
        String r13 = this.A07;
        int r14 = this.A00;
        if (this.A06 == null) goto L7;
        C1669e7 r15 = this.A06;
    L6:
        return new NX(r3, r4, r6, r7, r8, r9, r11, r13, r14, r15, null);
    L7:
        r15 = new C1669e7();
        goto L6
    }
}
