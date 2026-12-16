package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class QM {
    public static byte[] A03;
    public static String[] A04;
    public static final X5 A05 = null;
    public static final X5 A06 = null;
    public static final X5 A07 = null;
    public static final X5 A08 = null;
    public X6<? extends X7> A00;
    public IOException A01;
    public final XN A02;

    public static String A06(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 89);
        if (A04[4].length() != 27) goto L8;
        A04[5] = "niy2Q6sTxg9ZjwqMuaJNPuQQoce9XyzE";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A07() {
        A03 = new byte[]{53, 8, 31, 32, 28, 17, 9, 21, 2, 74, 60, 31, 17, 20, 21, 2, 74};
    }

    static {
        A04 = new String[]{"UdpgpulnjL", "OgVCwsFXZnGTiJuu5aLZULG2AK9kEPvp", "9aWxq5oRLfiqAJar37TGCh8WAnxlMoeI", "XzygGyT2H3mfsklgXZs05y1gkvB1", "lxRvVwGMb7H65HytGTsYmGn20Hn", "IfXciWhYd0XWA2bC1KQbtBuJSvcs3Qbv", "n0NN5aEMjHgJRAmjoAQ8FJQnUxKHuf3r", ""};
        A07();
        A07 = A01(false, -9223372036854775807L);
        A08 = A01(true, -9223372036854775807L);
        A05 = new X5(2, -9223372036854775807L, null);
        A06 = new X5(3, -9223372036854775807L, null);
    }

    @MetaExoPlayerCustomization
    public QM(XN r3) {
        this.A02 = r3;
    }

    @MetaExoPlayerCustomization
    public QM(String r5) {
        this(XM.A00(N1.A0u(A06(0, 17, 41) + r5), new QQ()));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.X4 != com.facebook.ads.androidx.media3.exoplayer.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.X7> */
    @MetaExoPlayerCustomization
    private final <T extends X7> long A00(Looper r11, T r12, X4<T> r13, int r14) {
        if (r11 == null) goto L7;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        this.A01 = null;
        long r8 = SystemClock.elapsedRealtime();
        new X6(this, r11, r12, r13, r14, r8).A06(0);
        return r8;
    L7:
        r3 = false;
        goto L5
    }

    public static X5 A01(boolean r3, long r4) {
        return new X5(r3 ? 1 : 0, r4, null);
    }

    public static /* synthetic */ X6 A02(QM r3) {
        return r3.A00;
    }

    public static /* synthetic */ X6 A03(QM r3, X6 r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ XN A04(QM r3) {
        return r3.A02;
    }

    public static /* synthetic */ IOException A05(QM r3, IOException r4) {
        r3.A01 = r4;
        return r4;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.X4 != com.facebook.ads.androidx.media3.exoplayer.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.X7> */
    public final <T extends X7> long A08(T r3, X4<T> r4, int r5) {
        Looper looper = (Looper) AbstractC1062Ln.A02(Looper.myLooper());
        return A00(looper, r3, r4, r5);
    }

    public final void A09() {
        ((X6) AbstractC1062Ln.A02(this.A00)).A07(false);
    }

    public final void A0A() {
        this.A01 = null;
    }

    public final void A0B(int r3) throws IOException {
        if (this.A01 != null) goto L12;
        if (this.A00 == null) goto L13;
        X6<? extends X7> r4 = this.A00;
        if (r3 != Integer.MIN_VALUE) goto L9;
        r3 = this.A00.A06;
    L9:
        r4.A05(r3);
        return;
    L13:
        return;
    L12:
        throw this.A01;
    }

    public final void A0C(X8 r3) {
        if (this.A00 == null) goto L5;
        this.A00.A07(true);
    L5:
        if (r3 == null) goto L7;
        this.A02.execute(new X9(r3));
    L7:
        this.A02.AIq();
    }

    public final boolean A0D() {
        if (this.A01 == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0E() {
        if (this.A00 == null) goto L6;
        return true;
    L6:
        return false;
    }
}
