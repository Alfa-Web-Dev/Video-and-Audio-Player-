package com.facebook.ads.redexgen.X;

import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1341Xa {
    public static byte[] A0H;
    public static String[] A0I;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public Handler A04;
    public Pair<Long, C1278Uk> A05;
    public Pair<Surface, C1088Mo> A06;
    public C1247Td A07;
    public CopyOnWriteArrayList<M6> A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final C3W A0C;
    public final C1358Xt A0D;
    public final ArrayDeque<Pair<Long, C1278Uk>> A0E;
    public final ArrayDeque<Long> A0F;
    public final boolean A0G;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0H, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A0I[6].length() != 8) goto L6;
        String[] r9 = A0I;
        r9[0] = "7fvYPH4yX2zv1fcX80FI7og9FJDVS5aN";
        r9[5] = "XZlzBV6y1QLK5uh2qFcPGm8A2t79bkF1";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A0H = new byte[]{31, 18, 18, 17, 9, 83, 24, 12, 31, 19, 27, 83, 26, 12, 17, 14, 21, 4, 19, 23, 2, 19, 127, 117, 108, 106, 113, 84, 86, 71, 122, 93, 67, 70, 71, 96, 70, 65, 85, 82, 80, 86, 124, 126, 111, 75, 126, 117, 127, 114, 117, 124, 82, 117, 107, 110, 111, 93, 105, 122, 118, 126, 88, 116, 110, 117, 111, 52, 35, 42, 35, 39, 53, 35, 48, 39, 44, 38, 39, 48, 13, 55, 54, 50, 55, 54, 4, 48, 35, 47, 39, 23, 1, 16, 45, 10, 20, 17, 16, 34, 22, 5, 9, 1, 45, 10, 2, 11, 31, 9, 24, 35, 25, 24, 28, 25, 24, 63, 25, 30, 10, 13, 15, 9, 37, 2, 10, 3};
    }

    static {
        A0I = new String[]{"QI6p3QcyfWHz7WQ2OWXChIAMfMyUwg4N", "niUiJYIIyU3YFNt", "rjV2Hsf4FoNPDRZo7goAYx6xP", "BOVi8Jtsu5tshcZbMC7bXntr5TWmQc76", "vM8kl80mXW07YqwtrA", "wOULJnlyI9LCGWOkCbRLzEuUAVfy9Llw", "KKULc3fI", "QTaS50YFF7rWFxTeClY4eGOkCA39IIpI"};
        A02();
    }

    public C1341Xa(C1358Xt r4, C3W r5, boolean r6) {
        this.A0D = r4;
        this.A0C = r5;
        this.A0F = new ArrayDeque();
        this.A0E = new ArrayDeque();
        this.A00 = -1;
        this.A09 = true;
        this.A02 = -9223372036854775807L;
        this.A07 = C1247Td.A05;
        this.A03 = -9223372036854775807L;
        this.A01 = -9223372036854775807L;
        this.A0G = r6;
    }

    public static /* synthetic */ Pair A00(C1341Xa r3) {
        return r3.A06;
    }

    private void A03(long r4, boolean r6) {
        AbstractC1062Ln.A02(null);
        throw new NullPointerException(A01(74, 17, 49));
    }

    @MetaExoPlayerCustomization
    public static boolean A04(long r5) {
        if (C1339Wy.A03(XA.A2a) == true) goto L5;
        int releaseLowerThresholdUs = C1339Wy.A00(X3.A0A);
        int releaseUpperThresholdUs = C1339Wy.A00(X3.A09);
        if (releaseLowerThresholdUs <= 0) goto L17;
        if (releaseUpperThresholdUs <= 0) goto L17;
        if (r5 > releaseUpperThresholdUs) goto L14;
    L16:
        return false;
    L14:
        if (r5 >= releaseLowerThresholdUs) goto L16;
        return true;
    L17:
        return false;
    L5:
        if (r5 <= 50000) goto L7;
        return true;
    L7:
        return false;
    }

    public static /* synthetic */ boolean A05(C1341Xa r3, boolean r4) {
        r3.A09 = r4;
        return r4;
    }

    public final MediaFormat A06(MediaFormat r4) {
        if (N1.A02 >= 29) goto L5;
    L7:
        return r4;
    L5:
        if (C3W.A06(this.A0C).getApplicationContext().getApplicationInfo().targetSdkVersion < 29) goto L7;
        r4.setInteger(A01(0, 16, 13), 0);
        goto L7
    }

    public final Surface A07() {
        AbstractC1062Ln.A01(null);
        throw new NullPointerException(A01(27, 15, 64));
    }

    public final void A08() {
        AbstractC1062Ln.A01(null);
        throw new NullPointerException(A01(108, 20, 31));
    }

    public final void A09() {
        AbstractC1062Ln.A02(null);
        throw new NullPointerException(A01(22, 5, 106));
    }

    public final void A0A() {
        AbstractC1062Ln.A01(null);
        throw new NullPointerException(A01(67, 7, 53));
    }

    public final void A0B(long r30, long framePresentationTimeUs) {
        AbstractC1062Ln.A02(null);
        if (this.A0F.isEmpty() == true) goto L23;
        boolean r7 = false;
        if (this.A0C.A9n() != 2) goto L16;
        boolean r22 = true;
    L7:
        long r23 = ((Long) AbstractC1062Ln.A01(this.A0F.peek())).longValue();
        long bufferPresentationTimeUs = r23 + this.A01;
        long r3 = C3W.A05(this.A0C, r30, framePresentationTimeUs, SystemClock.elapsedRealtime() * 1000, bufferPresentationTimeUs, r22);
        if (this.A0A == false) goto L13;
        if (this.A0F.size() != 1) goto L13;
        r7 = true;
    L13:
        if (C3W.A0t(this.A0C, r30, r3) == false) goto L17;
        A03(-1, r7);
        throw null;
    L17:
        if (r22 == true) goto L19;
        return;
    L19:
        if (r30 != C3W.A04(this.A0C)) goto L22;
        return;
    L22:
        if (A04(r3) == true) goto L39;
        this.A0D.A0G(bufferPresentationTimeUs);
        long r5 = System.nanoTime() + (r3 * 1000);
        long r4 = this.A0D.A0B(r5);
        long r9 = (r4 - System.nanoTime()) / 1000;
        if (this.A0C.A28(r9, framePresentationTimeUs, r7) == false) goto L29;
        A03(-2, r7);
        throw null;
    L29:
        if (this.A0E.isEmpty() == false) goto L31;
    L33:
        C3W.A0e(this.A0C, r23, r4, (C1278Uk) this.A05.second, null);
        if (this.A03 < bufferPresentationTimeUs) goto L36;
        this.A03 = -9223372036854775807L;
    L36:
        A03(r4, r7);
        throw null;
    L31:
        if (bufferPresentationTimeUs <= ((Long) this.A0E.peek().first).longValue()) goto L33;
        this.A05 = this.A0E.remove();
        goto L33
    L39:
        return;
    L16:
        r22 = false;
        goto L7
    }

    public final void A0C(Surface r5, C1088Mo r6) {
        if (this.A06 == null) goto L13;
        Object r3 = this.A06.first;
        String[] r4 = A0I;
        String r7 = r4[2];
        String r8 = r4[1];
        if (r7.length() == r8.length()) goto L12;
        String[] r9 = A0I;
        r9[0] = "weZPnhnySgxnP6Qt1MCLx3NPY7FBtlfF";
        r9[5] = "uRJSlQTye4wEepPBnCSWGuRtoYUEdPzW";
        if (((Surface) r3).equals(r5) == false) goto L13;
        if (((C1088Mo) this.A06.second).equals(r6) == false) goto L13;
        return;
    L12:
        throw new RuntimeException();
    L13:
        this.A06 = Pair.create(r5, r6);
        if (A0G() == false) goto L17;
        AbstractC1062Ln.A01(null);
        new C1089Mp(r5, r6.A03(), r6.A02());
        throw new NullPointerException(A01(108, 20, 31));
    }

    public final void A0D(C1278Uk r4) {
        AbstractC1062Ln.A01(null);
        new M7(r4.A0L, r4.A0A).A00(r4.A02).A01();
        throw new NullPointerException(A01(91, 17, 23));
    }

    public final void A0E(String r3) {
        this.A00 = N1.A09(C3W.A06(this.A0C), r3, false);
    }

    public final void A0F(List<M6> r3) {
        if (this.A08 != null) goto L6;
        this.A08 = new CopyOnWriteArrayList(r3);
        return;
    L6:
        this.A08.clear();
        this.A08.addAll(r3);
    }

    @MetaExoPlayerCustomization
    public final boolean A0G() {
        if (this.A0G == true) goto L5;
    L10:
        return false;
    L5:
        if (0 == 0) goto L10;
        if (C3W.A0s(this.A0C) == true) goto L10;
        return true;
    }

    public final boolean A0H() {
        if (this.A06 != null) goto L5;
    L6:
        return true;
    L5:
        if (((C1088Mo) this.A06.second).equals(C1088Mo.A04) == false) goto L6;
        return false;
    }

    public final boolean A0I() {
        return this.A0B;
    }

    public final boolean A0J(C1278Uk r6, long r7) throws AnonymousClass95 {
        AbstractC1062Ln.A08(!A0G());
        if (this.A09 == true) goto L5;
        return false;
    L5:
        CopyOnWriteArrayList<M6> r4 = this.A08;
        if (A0I[6].length() != 8) goto L8;
        A0I[4] = "WrCX8mf8mqG6Y2I";
        if (r4 != null) goto L13;
        this.A09 = false;
        return false;
    L13:
        this.A04 = N1.A0Y();
        this.A0C.A26(r6.A0N);
    L21:
        e = move-exception;
        throw C3W.A09(this.A0C, e, r6, 7000);
    L15:
        if (C3W.A0j() == false) goto L17;
    L19:
        XZ.A01();     // Catch: Exception -> L21
        C3W.A06(this.A0C);     // Catch: Exception -> L21
        AbstractC1062Ln.A01(this.A08);     // Catch: Exception -> L21
        Handler r3 = this.A04;     // Catch: Exception -> L21
        Objects.requireNonNull(r3);     // Catch: Exception -> L21
        new ExecutorC0977Ib(r3);     // Catch: Exception -> L21
        new QJ(this);     // Catch: Exception -> L21
        throw new NullPointerException(A01(16, 6, 5));     // Catch: Exception -> L21
    L17:
        if (r6.A0F == 0) goto L19;
        CopyOnWriteArrayList<M6> r5 = this.A08;     // Catch: Exception -> L21
        XZ.A00(r6.A0F);     // Catch: Exception -> L21
        r5.add(0, null);     // Catch: Exception -> L21
        goto L19
    L8:
        throw new RuntimeException();
    }

    public final boolean A0K(C1278Uk r4, long r5, boolean r7) {
        AbstractC1062Ln.A02(null);
        if (this.A00 == (-1)) goto L7;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        throw new NullPointerException(A01(42, 25, 104));
    L7:
        r3 = false;
        goto L5
    }
}
