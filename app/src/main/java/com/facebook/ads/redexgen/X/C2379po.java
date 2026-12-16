package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2379po {
    public static byte[] A09;
    public static final C2374pj A0A = null;
    public long A00;
    public long A01;
    public InterfaceC2376pl A02;
    public boolean A03;
    public final long A04;
    public final Handler A05;
    public final InterfaceC2375pk A06;
    public final RunnableC2378pn A07;
    public final Runnable A08;

    static {
        A08();
        A0A = new C2374pj(null);
    }

    public static String A07(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 51);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        A09 = new byte[]{68, 65, 91, 92, 77, 70, 77, 90};
    }

    public C2379po(long r4, InterfaceC2375pk r6) {
        C1g.A09(r6, A07(0, 8, 27));
        this.A04 = r4;
        this.A06 = r6;
        this.A05 = new Handler(Looper.getMainLooper());
        this.A08 = new RunnableC2377pm(this);
        this.A07 = new RunnableC2378pn(this);
        this.A00 = this.A04;
    }

    public static final /* synthetic */ long A00(C2379po r3) {
        return r3.A00;
    }

    public static final /* synthetic */ long A01(C2379po r3) {
        return r3.A01;
    }

    public static final /* synthetic */ long A02(C2379po r3) {
        return r3.A04;
    }

    public static final /* synthetic */ Handler A03(C2379po r3) {
        return r3.A05;
    }

    public static final /* synthetic */ InterfaceC2375pk A04(C2379po r3) {
        return r3.A06;
    }

    public static final /* synthetic */ InterfaceC2376pl A05(C2379po r3) {
        return r3.A02;
    }

    public static final /* synthetic */ RunnableC2378pn A06(C2379po r3) {
        return r3.A07;
    }

    public static final /* synthetic */ void A09(C2379po r3, long r4) {
        r3.A00 = r4;
    }

    public static final /* synthetic */ void A0A(C2379po r3, boolean r4) {
        r3.A03 = r4;
    }

    public final long A0B() {
        if (this.A03 == false) goto L7;
        long r4 = (this.A04 - this.A00) + (SystemClock.elapsedRealtime() - this.A01);
    L6:
        return AbstractC05570i.A00(r4, 0, this.A04);
    L7:
        r4 = this.A04 - this.A00;
        goto L6
    }

    public final long A0C() {
        return this.A04;
    }

    public final void A0D() {
        this.A05.removeCallbacks(this.A08);
        this.A05.removeCallbacks(this.A07);
        this.A03 = false;
    }

    public final void A0E() {
        if (this.A03 == true) goto L5;
        return;
    L5:
        this.A05.removeCallbacks(this.A08);
        this.A05.removeCallbacks(this.A07);
        long r4 = SystemClock.elapsedRealtime() - this.A01;
        long elapsed = Math.max(0, this.A00 - r4);
        this.A00 = elapsed;
        this.A03 = false;
    }

    public final void A0F() {
        if (this.A03 == false) goto L5;
        return;
    L5:
        if (this.A00 <= 0) goto L11;
        this.A01 = SystemClock.elapsedRealtime();
        this.A03 = true;
        this.A05.postDelayed(this.A08, this.A00);
        if (this.A02 == null) goto L12;
        this.A05.post(this.A07);
        return;
    L12:
        return;
    }

    public final void A0G() {
        if (this.A03 == false) goto L5;
        return;
    L5:
        this.A01 = SystemClock.elapsedRealtime();
        this.A03 = true;
        this.A05.postDelayed(this.A08, this.A00);
        if (this.A02 == null) goto L9;
        this.A05.post(this.A07);
        return;
    }

    public final void A0H(InterfaceC2376pl r3) {
        this.A02 = r3;
    }

    public final boolean A0I() {
        return this.A03;
    }
}
