package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1688eQ {
    public static String[] A0A;
    public long A00;
    public long A01;
    public long A02;
    public final NX A03;
    public final InterfaceC1673eB A04;
    public final C07317x A05;
    public final InterfaceC1687eP A06;
    public final String A07;
    public final byte[] A08;
    public volatile boolean A09;

    static {
        A0A = new String[]{"t4b1NIYxcZBrapVcjEzL4J0oJeRqrgew", "swfMi0mumkRMNTfN9gjixboFPAbGrR7b", "0NRJscgydOLmxuKxdcXS6qyTWNEVTV2L", "ohQHELtXyKexlFHse2cuWokjw1EsRvOg", "VhJ6SuQTF6tn8wTQKVjWlG8ESzgqX0mL", "t5bqH2QV2Q1caO6B62lIjTzaAwZLEpph", "SmWNgPIgg2cQ4UXWYZ0EUcN61mFZDYar", "fEDmRUEmNCVt0TxVjdiAbAnLVC0eYFcb"};
    }

    public C1688eQ(C07317x r3, NX r4, byte[] r5, InterfaceC1687eP r6) {
        this.A05 = r3;
        this.A04 = r3.A0E();
        this.A03 = r4;
        if (r5 != null) goto L5;
        r5 = new byte[131072];
    L5:
        this.A08 = r5;
        this.A06 = r6;
        this.A07 = r3.A0F().A5H(r4);
        this.A02 = r4.A04;
    }

    private long A00() {
        if (this.A01 != (-1)) goto L6;
        return -1;
    L6:
        return this.A01 - this.A03.A04;
    }

    private long A01(long r11, long r13) throws IOException {
        if ((r11 + r13) != this.A01) goto L5;
    L6:
        boolean r9 = true;
    L7:
        long r7 = -1;
        boolean r4 = false;
        if (r13 != (-1)) goto L46;
    L13:
        if (r4 == true) goto L23;
        A02();
        NU r6 = this.A03.A04().A04(r11);
        if (A0A[3].charAt(18) == 'n') goto L22;
        String[] r5 = A0A;
        r5[7] = "lwhQ70maHLBavT5pyDr2TpFeNkUtAbuJ";
        r5[1] = "CU0hCQJxktl4rTaOrIxtyYkdr1BOY2uo";
        r7 = this.A05.AHw(r6.A03(-1).A09());     // Catch: IOException -> L18
    L18:
        e = move-exception;
        NS.A00(this.A05);
        throw e;
    L22:
        throw new RuntimeException();
    L23:
        int r8 = 0;
        String[] r10 = A0A;
        if (r10[2].charAt(5) == r10[6].charAt(5)) goto L30;
        A0A[4] = "xTJir3I7BX27771GysfBU4JEyYNpOXNe";
        if (r9 == true) goto L28;
    L33:
        int r3 = 0;
    L35:
        if (r3 == (-1)) goto L39;
        A02();     // Catch: IOException -> L41
        r3 = this.A05.read(this.A08, 0, this.A08.length);     // Catch: IOException -> L41
        if (r3 == (-1)) goto L35;
        A03(r3);     // Catch: IOException -> L41
        r8 = r8 + r3;     // Catch: IOException -> L41
        goto L35
    L39:
        if (r9 == false) goto L44;
        A04(((long) r8) + r11);     // Catch: IOException -> L41
    L41:
        e = move-exception;
        NS.A00(this.A05);
        throw e;
    L44:
        this.A05.close();
        return r8;
    L28:
        if (r7 == (-1)) goto L33;
        A04(r11 + r7);     // Catch: IOException -> L41
        goto L33
    L30:
        if (r9 == false) goto L33;
    L46:
        r7 = this.A05.AHw(this.A03.A04().A04(r11).A03(r13).A09());     // Catch: IOException -> L12
        r4 = true;
    L12:
        NS.A00(this.A05);
        goto L13
    L5:
        if (r13 == (-1)) goto L6;
        r9 = false;
        goto L7
    }

    private void A02() throws InterruptedIOException {
        if (this.A09 == true) goto L6;
        return;
    L6:
        throw new InterruptedIOException();
    }

    private void A03(long r8) {
        this.A00 += r8;
        if (this.A06 == null) goto L6;
        this.A06.AGf(A00(), this.A00, r8);
        return;
    }

    private void A04(long r8) {
        if (this.A01 != r8) goto L5;
        return;
    L5:
        this.A01 = r8;
        if (this.A06 == null) goto L9;
        this.A06.AGf(A00(), this.A00, 0);
        return;
    }

    public final void A05() throws IOException {
        A02();
        this.A00 = this.A04.A7l(this.A07, this.A03.A04, this.A03.A03);
        if (this.A03.A03 == (-1)) goto L30;
        this.A01 = this.A03.A04 + this.A03.A03;
    L5:
        InterfaceC1687eP r3 = this.A06;
        if (A0A[3].charAt(18) == 'n') goto L36;
        String[] r4 = A0A;
        r4[0] = "TeIFe1Mz8p8maSChOI3PVQ5YMHFhVeuu";
        r4[5] = "GNyz65g1wLXgaMeobnhvqXqPza21p8BG";
        if (r3 == null) goto L11;
        this.A06.AGf(A00(), this.A00, 0);
    L11:
        if (this.A01 != (-1)) goto L13;
    L14:
        A02();
        if (this.A01 != (-1)) goto L29;
        long nextRequestLength = Long.MAX_VALUE;
    L17:
        long r5 = this.A04.A7m(this.A07, this.A02, nextRequestLength);
        if (r5 > 0) goto L19;
        long r6 = -r5;
        String[] r7 = A0A;
        if (r7[7].charAt(13) == r7[1].charAt(13)) goto L26;
        String[] r8 = A0A;
        r8[7] = "OyOwyOhE02hOhTM0oEgw0vlySnueffSW";
        r8[1] = "9V8RVoRBqt04lTm22thBpzlD3AnibB1O";
        if (r6 != Long.MAX_VALUE) goto L25;
    L24:
        r6 = -1;
    L25:
        long nextRequestLength2 = this.A02;
        long blockLength = this.A02;
        this.A02 = nextRequestLength2 + A01(blockLength, r6);
        goto L11
    L26:
        A0A[3] = "vf27TIFB9AGyGOX9zJxRzcpHYFAsHHT1";
        if (r6 != Long.MAX_VALUE) goto L25;
    L19:
        long blockLength2 = this.A02;
        this.A02 = blockLength2 + r5;
        goto L11
    L29:
        long nextRequestLength3 = this.A01;
        long blockLength3 = this.A02;
        nextRequestLength = nextRequestLength3 - blockLength3;
        goto L17
    L13:
        if (this.A02 < this.A01) goto L14;
        return;
    L36:
        throw new RuntimeException();
    L30:
        long r9 = AbstractC1693eV.A00(this.A04.A83(this.A07));
        if (r9 != (-1)) goto L33;
        r9 = -1;
    L33:
        this.A01 = r9;
        goto L5
    }

    public final void A06() {
        this.A09 = true;
    }
}
