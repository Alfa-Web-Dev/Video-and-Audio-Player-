package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1117Nr implements InterfaceC1377Yn {
    public static String[] A02;
    public final C1084Mk A00;
    public final C1092Ms A01;

    static {
        A02 = new String[]{"PJhN3FZVgP73WsVHjeIkIiqy1o5Nm6ot", "vHZEoF8Vdr6b9GOxglGjIcztgEb4lGpG", "7Zn", "WjGQxEG9muEXHUuRTkTnxckEJUcVVgfc", "vS1KFBax", "Z3S79xbW9uIa6QlxLinm6wAfFUFiRJHB", "7OX92GDqqDUkwkv5Php4XqNaHQn7rSna", "lYpSwIZ9e0XrNoGQ5mu7eY5DTp5WJL8e"};
    }

    public C1117Nr(C1092Ms r3) {
        this.A01 = r3;
        this.A00 = new C1084Mk();
    }

    public /* synthetic */ C1117Nr(C1092Ms r3, C1592cr r4) {
        this(r3);
    }

    private C1375Yl A00(C1084Mk r14, long r15, long r17) {
        int r6 = -1;
        int r5 = -1;
        long r3 = -9223372036854775807L;
    L3:
        int endOfLastPacketPosition = r14.A07();
        if (endOfLastPacketPosition < 4) goto L30;
        byte[] r7 = r14.A0l();
        int endOfLastPacketPosition2 = r14.A09();
        int r9 = C1111Nl.A01(r7, endOfLastPacketPosition2);
        if (A02[4].length() == 3) goto L36;
        A02[2] = "VSk";
        if (r9 != 442) goto L10;
        r14.A0g(4);
        long r4 = C1593cs.A06(r14);
        if (r4 == (-9223372036854775807L)) goto L26;
        long r8 = this.A01.A06(r4);
        if (r8 > r15) goto L18;
        if ((SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + r8) > r15) goto L24;
        r3 = r8;
        r6 = r14.A09();
        goto L26
    L24:
        return C1375Yl.A03(((long) r14.A09()) + r17);
    L18:
        if (r3 != (-9223372036854775807L)) goto L28;
        return C1375Yl.A04(r8, r17);
    L28:
        return C1375Yl.A03(((long) r6) + r17);
    L26:
        A01(r14);
        r5 = r14.A09();
        goto L3
    L10:
        if (A02[2].length() != 3) goto L11;
        String[] r10 = A02;
        r10[1] = "jubqiDg7PIOX8A5j1IwxQMQf4VcOzTUB";
        r10[6] = "Yz6XdAIPGC3B7YV3lv6Yebkr9CAv7Zu0";
        r14.A0g(1);
        goto L3
    L11:
        String[] r11 = A02;
        r11[5] = "Nn5J6L6hAUloK5liRrJgt8p77UAZcSJH";
        r11[3] = "IT7ZCNGlgICVvylA5U02sqKTdUzkVSY5";
        r14.A0g(1);
    L36:
        throw new RuntimeException();
    L30:
        if (r3 == (-9223372036854775807L)) goto L38;
        long r12 = ((long) r5) + r17;
        String[] r13 = A02;
        String r16 = r13[1];
        String r18 = r13[6];
        if (r16.charAt(3) == r18.charAt(3)) goto L36;
        String[] r19 = A02;
        r19[5] = "HOvXZkH3qZY5W2uBRQ5zalBDwUdW14MF";
        r19[3] = "FFFw59d8TQDlsrvnJyK8q264EUQFEdHa";
        return C1375Yl.A05(r3, r12);
    L38:
        return C1375Yl.A03;
    }

    public static void A01(C1084Mk r5) {
        int systemHeaderLength = r5.A0A();
        if (r5.A07() >= 10) goto L6;
        r5.A0f(systemHeaderLength);
        return;
    L6:
        r5.A0g(9);
        int limit = r5.A0I();
        int packStuffingLength = limit & 7;
        int limit2 = r5.A07();
        if (limit2 >= packStuffingLength) goto L10;
        r5.A0f(systemHeaderLength);
        return;
    L10:
        r5.A0g(packStuffingLength);
        int limit3 = r5.A07();
        if (limit3 >= 4) goto L14;
        r5.A0f(systemHeaderLength);
        return;
    L14:
        byte[] r3 = r5.A0l();
        int limit4 = r5.A09();
        if (C1111Nl.A01(r3, limit4) != 443) goto L21;
        r5.A0g(4);
        int packStuffingLength2 = r5.A0M();
        int limit5 = r5.A07();
        if (limit5 >= packStuffingLength2) goto L20;
        r5.A0f(systemHeaderLength);
        return;
    L20:
        r5.A0g(packStuffingLength2);
    L21:
        int limit6 = r5.A07();
        if (limit6 < 4) goto L27;
        byte[] r4 = r5.A0l();
        int limit7 = r5.A09();
        int packStuffingLength3 = C1111Nl.A01(r4, limit7);
        if (packStuffingLength3 == 442) goto L42;
        if (packStuffingLength3 == 441) goto L43;
        if ((packStuffingLength3 >>> 8) != 1) goto L44;
        r5.A0g(4);
        if (r5.A07() < 2) goto L33;
        int nextStartCode = r5.A0M();
        int packStuffingLength4 = r5.A0A();
        int limit8 = r5.A09();
        r5.A0f(Math.min(packStuffingLength4, limit8 + nextStartCode));
        goto L21
    L33:
        r5.A0f(systemHeaderLength);
        return;
    L44:
        return;
    L43:
        return;
    L42:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1377Yn
    public final void AH0() {
        this.A00.A0i(N1.A07);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1377Yn
    public final C1375Yl AKF(Q3 r7, long r8) throws IOException {
        long r4 = r7.A9Q();
        int r3 = (int) Math.min(20000, r7.A90() - r4);
        this.A00.A0d(r3);
        r7.AI7(this.A00.A0l(), 0, r3);
        return A00(this.A00, r8, r4);
    }
}
