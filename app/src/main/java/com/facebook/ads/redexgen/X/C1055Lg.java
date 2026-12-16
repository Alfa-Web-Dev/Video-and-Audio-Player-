package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1055Lg implements InterfaceC1710en, InterfaceC1769fk {
    public static byte[] A0B;
    public static String[] A0C;
    public long A00;
    public RewardData A01;
    public InterfaceC1721ey A02;
    public C1722ez A03;
    public C1770fl A04;
    public C0952Hc A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public final String A0A;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 8);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        byte[] r3 = {78, 108, 99, 42, 121, 45, 126, 121, 108, 127, 121, 45, 76, 120, 105, 100, 104, 99, 110, 104, 67, 104, 121, 122, 98, 127, 102, 76, 110, 121, 100, 123, 100, 121, 116, 35, 45, 64, 108, 102, 104, 45, 126, 120, 127, 104, 45, 121, 101, 108, 121, 45, 100, 121, 42, 126, 45, 100, 99, 45, 116, 98, 120, 127, 45, 76, 99, 105, 127, 98, 100, 105, 64, 108, 99, 100, 107, 104, 126, 121, 35, 117, 96, 97, 45, 107, 100, 97, 104, 35, 73, 77, 78, 122, 107, 102, 106, 97, 108, 106, 65, 106, 123, 120, 96, 125, 100, 68, 37, 42, 27, 37, 39, 48, 45, 50, 45, 48, 61, 83, 91, 90, 87, 95, 74, 87, 81, 80, 122, 95, 74, 95, 12, 16, 29, 31, 25, 17, 25, 18, 8, 53, 24, 52, 54, 33, 32, 33, 34, 45, 42, 33, 32, 11, 54, 45, 33, 42, 48, 37, 48, 45, 43, 42, 15, 33, 61, 6, 17, 5, 1, 17, 7, 0, 32, 29, 25, 17, 114, 105, 110, 118, 114, 98, 78, 99, 30, 1, 13, 31, 60, 17, 24, 13, 39, 57, 62, 52, 63, 39};
        if (A0C[1].charAt(29) == 'g') goto L7;
        String[] r4 = A0C;
        r4[4] = "6qgGoSyjmuhDFT94hunOHzgd3UUS7LMQ";
        r4[0] = "q1PjRK7gg6WFD8n4pAFO870HLaNMi7ir";
        A0B = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0C = new String[]{"PgLDGrk3t3a26fQCrT3IpIrRB5PMNBKm", "uls9HIPpriPjzjIXJVTR7HWmS4IMGzWu", "f2YRmtND2fanruA3kJYGXgN9aGwgjawI", "EZdssni07U2TMPMup9RmA63S0tAhTBNo", "xilKUxawUAlWzUTJOedtCKHAHwNBDRxA", "SxIuirRfQS0L7ik0LzQXw", "dF8CYh", "NQmOIXzIEfwTEqDrM9Z7TuMEUTKSiMNX"};
        A05();
    }

    public C1055Lg() {
        this.A0A = UUID.randomUUID().toString();
    }

    private int A00() {
        WindowManager windowManager = (WindowManager) this.A05.getSystemService(A03(194, 6, 88));
        int r3 = windowManager.getDefaultDisplay().getRotation();
        EnumC2624tm r4 = A02();
        if (r4 != EnumC2624tm.A06) goto L7;
        return -1;
    L7:
        if (r4 != EnumC2624tm.A04) goto L13;
        switch(r3) {
            case 2: goto L11;
            case 3: goto L11;
            default: goto L9;
        };
    L9:
        return 0;
    L11:
        return 8;
    L13:
        switch(r3) {
            case 2: goto L20;
            default: goto L14;
        };
    L14:
        String[] r5 = A0C;
        String r6 = r5[3];
        String r7 = r5[7];
        int rotation = r6.charAt(11);
        if (rotation != r7.charAt(11)) goto L17;
        String[] r8 = A0C;
        r8[3] = "CZdwi0h9oyeTk4ywD5LtkOxTOpQ29Yc4";
        r8[7] = "yy96Y2PoNFwTE84mLwUlYETryPZgGhEq";
        return 1;
    L17:
        throw new RuntimeException();
    L20:
        return 9;
    }

    private final EnumC2297oR A01() {
        return this.A04.A0E();
    }

    private EnumC2624tm A02() {
        return this.A04.A0F();
    }

    private void A04() {
        this.A09 = true;
    }

    private void A06(Intent r6) {
        this.A04.A0I(r6, this.A01, C1771fm.A04(this.A01, this.A0A, this.A06));
    }

    private final void A07(C0952Hc r7, InterfaceC1721ey r8, C1783fz r9, EnumSet<CacheFlag> r10, String r11) {
        C1770fl r3 = new C1770fl(r7, r9, this, r11);
        AbstractC1736fD r4 = r3.A0D();
        if (C2205mv.A0u(r7) == false) goto L17;
        boolean r5 = r4 instanceof AbstractC1043Ks;
        String[] r6 = A0C;
        String r12 = r6[3];
        String r13 = r6[7];
        if (r12.charAt(11) != r13.charAt(11)) goto L7;
        A0C[2] = "TkuXboGIr4gI6uBXxoSPLVsF8oObr4N9";
        if (r5 == false) goto L17;
        if (AbstractC1707ej.A06(this.A05, AbstractC1707ej.A01(r7, r9.A03(), ((AbstractC1043Ks) r4).A37()), r7.A0A()) == false) goto L17;
        this.A05.A0F().A5b();
        this.A02.AFJ(this, AdError.NO_FILL);
        String[] r14 = A0C;
        String r15 = r14[3];
        String r16 = r14[7];
        if (r15.charAt(11) != r16.charAt(11)) goto L7;
        A0C[1] = "78EqxHXjdVB4uq4fqkQnSqdXUgUnX7wU";
        return;
    L7:
        throw new RuntimeException();
    L17:
        this.A04 = r3;
        A08(r3.A0E());
        r3.A0J(r7, r10);
    }

    private void A08(EnumC2297oR r5) {
        if (r5.equals(EnumC2297oR.A05) == false) goto L7;
        this.A05.A0F().ALC(EnumC1653dr.A04);
        return;
    L7:
        if (r5.equals(EnumC2297oR.A0B) == false) goto L10;
        this.A05.A0F().ALC(EnumC1653dr.A03);
        return;
    L10:
        if (r5.equals(EnumC2297oR.A0C) == false) goto L13;
        this.A05.A0F().ALC(EnumC1653dr.A0B);
        return;
    L13:
        if (r5.equals(EnumC2297oR.A0E) == false) goto L16;
        this.A05.A0F().ALC(EnumC1653dr.A0D);
        return;
    L16:
        if (r5.equals(EnumC2297oR.A0D) == false) goto L18;
        this.A05.A0F().ALC(EnumC1653dr.A0C);
        return;
    L18:
        boolean r3 = r5.equals(EnumC2297oR.A07);
        String[] r4 = A0C;
        String r6 = r4[5];
        String r7 = r4[6];
        if (r6.length() == r7.length()) goto L32;
        A0C[2] = "SZ1DhKHJxqFOmux8c4F7iNiG5ZFRRvjL";
        if (r3 == true) goto L23;
        return;
    L23:
        if (this.A04.A0K() == false) goto L26;
        this.A05.A0F().ALC(EnumC1653dr.A08);
        return;
    L26:
        if ((A09() instanceof AbstractC1043Ks) == true) goto L28;
    L30:
        this.A05.A0F().ALC(EnumC1653dr.A09);
        return;
    L28:
        if (this.A04.A0L((AbstractC1043Ks) A09()) == false) goto L30;
        this.A05.A0F().ALC(EnumC1653dr.A0A);
        return;
    L32:
        throw new RuntimeException();
    }

    public final AbstractC1736fD A09() {
        return this.A04.A0D();
    }

    public final void A0A(C0952Hc r5, InterfaceC1721ey r6, C1783fz r7, EnumSet<CacheFlag> r8, String r9, String r10, RewardData r11) {
        this.A05 = r5;
        this.A02 = r6;
        this.A08 = r7.A02();
        if (this.A08 == null) goto L7;
        String r3 = this.A08.split(A03(107, 1, 19))[0];
    L5:
        this.A06 = r3;
        this.A00 = r7.A00();
        this.A07 = r10;
        this.A01 = r11;
        A07(r5, r6, r7, r8, r9);
        return;
    L7:
        r3 = A03(0, 0, 5);
        goto L5
    }

    public final boolean A0B() {
        if (this.A09 == false) goto L5;
        AdActivityIntent r3 = C2339p8.A06(this.A05);
        int r4 = A00();
        r3.putExtra(A03(143, 24, 76), r4);
        r3.putExtra(A03(178, 8, 15), this.A0A);
        r3.putExtra(A03(132, 11, 116), this.A08);
        r3.putExtra(A03(167, 11, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), this.A00);
        EnumC2297oR r5 = A01();
        A08(r5);
        r3.putExtra(A03(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 8, 96), r5);
        if (this.A07 == null) goto L11;
        r3.putExtra(A03(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 13, 54), this.A07);
    L11:
        A06(r3);
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L35;
        String[] r6 = A0C;
        String r7 = r6[5];
        String r8 = r6[6];
        if (r7.length() == r8.length()) goto L17;
        A0C[2] = "xZPvgBO8krDV4upi6ZXzWcYT2LzaCOyj";
        r3.addFlags(268435456);
        goto L35
    L17:
        throw new RuntimeException();
    L35:
        ActivityUtils.A03(this.A05);     // Catch: C2337p6 -> L29
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L21;
        C2339p8.A0D(this.A05, r3);     // Catch: C2337p6 -> L29
        return true;
    L21:
        if (C2339p8.A0K(this.A05, r3) == true) goto L36;
        this.A05.A0F().AJR();     // Catch: C2337p6 -> L29
        if (this.A02 == null) goto L25;
        this.A02.AFJ(this, AdError.AD_PRESENTATION_ERROR);     // Catch: C2337p6 -> L29
    L25:
        return false;
    L36:
        return true;
    L29:
        e = move-exception;
        Throwable r9 = e.getCause();
        C2337p6 r10 = e;
        if (r9 == null) goto L33;
        r10 = e.getCause();
    L33:
        InterfaceC2127le r11 = this.A05.A08();
        int r12 = AbstractC2128lf.A0D;
        C2129lg r13 = new C2129lg(r10);
        r11.ABz(A03(108, 11, 76), r12, r13);
        Log.e(A03(90, 17, 7), A03(0, 90, 5), r10);
        return false;
    L5:
        if (this.A02 == null) goto L7;
        this.A02.AFJ(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
    L7:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final String A7z() {
        return this.A04.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final AdPlacementType A9N() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1769fk
    public final void ADk(AdError r3) {
        if (this.A02 == null) goto L6;
        this.A02.AFJ(this, r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1769fk
    public final void ADl() {
        A04();
        this.A02.AFI(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1769fk
    public final void AIn() {
        this.A03 = new C1722ez(this.A05, this.A0A, this, this.A02);
        this.A03.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final boolean ALf() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1769fk
    public final void ALs() {
        if (this.A03 == null) goto L6;
        this.A03.A03();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final void onDestroy() {
        if (this.A04 == null) goto L6;
        this.A04.A0H();
        return;
    }
}
