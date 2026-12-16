package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1007Jh implements InterfaceC1791g7 {
    public static byte[] A09;
    public static String[] A0A;
    public static final String A0B = null;
    public long A00;
    public long A01;
    public RewardedVideoAd A02;
    public AbstractC1736fD A03;
    public C7Z A04;
    public boolean A05;
    public final C0952Hc A06;
    public final S2SRewardedVideoAdExtendedListener A07;
    public final JW A08;

    public static String A09(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 93);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0A() {
        A09 = new byte[]{120, 87, 25, 88, 93, 25, 85, 86, 88, 93, 25, 80, 74, 25, 88, 85, 75, 92, 88, 93, 64, 25, 80, 87, 25, 73, 75, 86, 94, 75, 92, 74, 74, 23, 25, 96, 86, 76, 25, 74, 81, 86, 76, 85, 93, 25, 78, 88, 80, 77, 25, 95, 86, 75, 25, 88, 93, 117, 86, 88, 93, 92, 93, 17, 16, 25, 77, 86, 25, 91, 92, 25, 90, 88, 85, 85, 92, 93, 47, 24, 24, 5, 24, 74, 6, 5, 11, 14, 3, 4, 13, 74, 24, 15, 29, 11, 24, 14, 15, 14, 74, 28, 3, 14, 15, 5, 74, 11, 14, 92, 77, 84};
        if (A0A[6].length() != 24) goto L5;
        String[] r3 = A0A;
        r3[4] = "OGOVhUIoezz1oHK";
        r3[0] = "xl2MkcRK0CWEWUY";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0A = new String[]{"gd6Snq8TqC5qGLc", "5Vo8FrFWo5Fl4YG5W1yHT6ZfMsOXSACT", "HYpFHiAeuVvng5d4eXQK0awgijL0SEef", "zgL9OdntC9Jt", "c4pha1QVXZPHNWU", "oPtBq8V8zceab2K03f0YSkruz1vfGvQp", "tGZii7gSURWSZ1CI0FSKqsks", "YmWpveYB3lCv"};
        A0A();
        A0B = C1007Jh.class.getSimpleName();
    }

    public C1007Jh(JW r3, InterfaceC1810gQ r4, String r5) {
        this.A05 = false;
        this.A00 = -1;
        this.A08 = r3;
        this.A06 = r3.A0B;
        this.A07 = new JT(r5, r4, this, r3);
    }

    public static /* synthetic */ long A00(C1007Jh r3) {
        return r3.A00;
    }

    public static /* synthetic */ long A01(C1007Jh r3) {
        return r3.A01;
    }

    public static /* synthetic */ RewardedVideoAd A02(C1007Jh r3) {
        return r3.A02;
    }

    public static /* synthetic */ RewardedVideoAd A03(C1007Jh r3, RewardedVideoAd r4) {
        r3.A02 = r4;
        return r4;
    }

    public static /* synthetic */ S2SRewardedVideoAdExtendedListener A04(C1007Jh r3) {
        return r3.A07;
    }

    public static /* synthetic */ AbstractC1736fD A05(C1007Jh r3) {
        return r3.A03;
    }

    public static /* synthetic */ AbstractC1736fD A06(C1007Jh r3, AbstractC1736fD r4) {
        r3.A03 = r4;
        return r4;
    }

    public static /* synthetic */ C7Z A07(C1007Jh r3) {
        return r3.A04;
    }

    public static /* synthetic */ JW A08(C1007Jh r3) {
        return r3.A08;
    }

    public static /* synthetic */ void A0B(C1007Jh r3, boolean r4) {
        r3.A0D(r4);
    }

    private void A0C(String r13, AdExperienceType r14, boolean r15) {
        if (this.A05 == false) goto L5;
    L7:
        A0D(false);
        this.A05 = false;
        C1782fy r5 = new C1782fy(this.A08.A0D, EnumC2267nx.A06, AdPlacementType.REWARDED_VIDEO, EnumC2266nw.A07, 1, this.A08.A0C);
        r5.A08(r15);
        if (C2205mv.A2j(this.A06) == false) goto L16;
        String r4 = C2355pQ.A02(this.A06, this.A08.A06);
        if (r4 == null) goto L16;
        JW r3 = this.A08;
        String[] r6 = A0A;
        String extraHints = r6[2];
        String r7 = r6[1];
        if (extraHints.charAt(28) != r7.charAt(28)) goto L14;
        A0A[6] = "NRWBzlFLQPOGySbiiYXSLDN6";
        r3.A06 = r4;
        goto L16
    L14:
        throw new RuntimeException();
    L16:
        r5.A06(this.A08.A06);
        r5.A07(this.A08.A07);
        this.A04 = new C7Z(this.A08.A0B, r5);
        this.A04.A0R(new C1008Jj(this));
        this.A04.A0W(r13, r14);
        return;
    L5:
        if (this.A04 == null) goto L7;
        Log.w(A0B, A09(0, 78, 100));
        goto L7
    }

    private void A0D(boolean r3) {
        if (this.A04 == null) goto L6;
        this.A04.A0R(new Ji(this));
        this.A04.A0X(r3);
        this.A04.A0J();
        this.A04 = null;
        return;
    }

    public static /* synthetic */ boolean A0E(C1007Jh r3, boolean r4) {
        r3.A05 = r4;
        return r4;
    }

    public final long A0F() {
        if (this.A04 != null) goto L5;
        return -1;
    L5:
        return this.A04.A0F();
    }

    public final JW A0G() {
        return this.A08;
    }

    public final C0952Hc A0H() {
        return this.A06;
    }

    public final void A0I(RewardData r3) {
        this.A08.A03 = r3;
        if (this.A05 == true) goto L5;
        return;
    L5:
        if (this.A04 == null) goto L9;
        this.A04.A0Z(r3);
        return;
    }

    public final void A0J(String r8, AdExperienceType r9, boolean r10) {
        this.A00 = System.currentTimeMillis();
        A0C(r8, r9, r10);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e(A0B, A09(78, 31, 55), e);
        InterfaceC2127le r5 = this.A08.A0B.A08();
        int r4 = AbstractC2128lf.A0b;
        C2129lg r3 = new C2129lg(e);
        r5.ABz(A09(109, 3, 96), r4, r3);
        AdError r6 = AdError.internalError(2004);
        this.A08.A0B.A0F().A3j(C2418qS.A01(this.A00), r6.getErrorCode(), r6.getErrorMessage());
        this.A07.onError(this.A08.A7K(), r6);
    }

    public final boolean A0K() {
        if (this.A04 != null) goto L5;
    L6:
        return true;
    L5:
        if (this.A04.A0Y() == true) goto L6;
        return false;
    }

    public final boolean A0L() {
        return this.A05;
    }

    public final boolean A0M(int r5, long r6) {
        if (this.A05 == true) goto L7;
        this.A07.onError(this.A08.A7K(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
        return false;
    L7:
        if (this.A04 == null) goto L10;
        this.A01 = System.currentTimeMillis();
        this.A04.A08.A02(r5);
        this.A04.A08.A03(r6);
        this.A04.A0L();
        this.A05 = false;
        return true;
    L10:
        this.A05 = false;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1791g7
    public final void destroy() {
        A0D(true);
    }
}
