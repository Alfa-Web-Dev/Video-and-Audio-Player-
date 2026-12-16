package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G1 implements InterfaceC2408qI {
    public static byte[] A03;
    public static String[] A04;
    public int A00;
    public String A01;
    public final InterfaceC2408qI A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        byte r8 = r3[r7];
        String[] r9 = A04;
        if (r9[5].charAt(25) == r9[3].charAt(25)) goto L9;
        String[] r10 = A04;
        r10[5] = "Ai5XpAh7M4hRkPfPQf54GYnUnAkHicBv";
        r10[3] = "aIcIWiLMc3Hy2WApHOm5eO35KvTaoUWD";
        r3[r7] = (byte) ((r8 - r6) - 83);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A02() {
        A03 = new byte[]{-117, -117, 125, -128};
    }

    static {
        A04 = new String[]{"3JpGgMVfhEKs4h1tr8RMzDA7DOHokops", "dXqQ9QAcXKU8whF3kmnzOWjNbVMrrIOv", "otwaAvusvekoag06qMT5pISHPHVrRcMV", "WpvUEDFnYdSXMC7RGaJnlQQN5lPpeUoV", "uIVwlH6eBNHvEYk4kE6nlnhEt8muXj04", "pYVE6LchgLxW1usH7NIdAbU6pOe1Iyyx", "cgHZB3wyyqxQlT2ShG9pTXiCyg", "w9qB75SnMFWvoXL9CpdnGLUKrWLPOybN"};
        A02();
    }

    public G1(InterfaceC2408qI r3) {
        this.A02 = r3;
    }

    private void A01() {
        if (this.A01 == null) goto L6;
        this.A02.AIM(this.A01 + A00(0, 4, 10) + this.A00);
        this.A01 = null;
        this.A00 = 0;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void AIM(String r4) {
        if (AbstractC2410qK.A0B(r4) == false) goto L6;
        A01();
        this.A02.AIM(r4);
        return;
    L6:
        String r3 = AbstractC2410qK.A05(r4);
        String filtered = this.A01;
        if (r3.equals(filtered) == false) goto L9;
        this.A00++;
        return;
    L9:
        A01();
        this.A01 = r3;
        this.A00 = 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void flush() {
        A01();
        this.A02.flush();
    }
}
