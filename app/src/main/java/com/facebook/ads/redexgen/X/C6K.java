package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C6K extends AbstractC0859Dm implements InterfaceC0865Ds, InterfaceC05740z {
    public static byte[] A0C;
    public static String[] A0D;
    public long A00;
    public C2373pi A01;
    public C05550g A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C0952Hc A07;
    public final InterfaceC2461r9 A08;
    public final InterfaceC2517s3 A09;
    public final AnonymousClass30 A0A;
    public final InterfaceC2460r8 A0B;

    public static String A03(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0C, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A0D[1].charAt(8) != 'z') goto L6;
        String[] r9 = A0D;
        r9[3] = "vGGKdTv0LVMI5qtK45xehlVrCYmR9ReM";
        r9[5] = "CVmeLshquPTB5IABvxChkEnG2eCTjyrB";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 106);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A05() {
        byte[] r3 = {108, 103, 122, 47, 104, 99, 106, 98, 101, 110, 111, 84, 106, 111, 43, 32, 41, 33, 38, 45, 44, 23, 41, 44, 23, 33, 38, 44, 45, 48, 35, 40, 33, 41, 46, 37, 36, 31, 33, 36, 31, 44, 33, 34, 37, 44, 31, 52, 37, 56, 52, 74, 65, 72, 64, 71, 76, 77, 118, 72, 77, 118, 93, 70, 93, 72, 69, 41, 34, 43, 35, 36, 47, 46, 21, 44, 37, 56, 41, 47, 46, 21, 60, 35, 47, 61, 21, 62, 35, 39, 47, 118, 121, 124, 118, 126, 74, 102, 122, 96, 103, 118, 112, 4, 13, 16, 1, 7, 6, 61, 20, 11, 7, 21, 61, 22, 11, 15, 7, 68, 66, 84, 67, 82, 93, 88, 82, 90};
        if (A0D[7].charAt(2) != '2') goto L5;
        A0D[1] = "fHE1wtNMzNzduPkXrAld0R8bV2ZATAuq";
        A0C = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0D = new String[]{"IUuJYYFIfMZJQnInmWPJcDnPayAbLtq1", "UkdSzm4WzkqymnPkDVkoo5CtKnw7iFnm", "FSH1ZQ4L68njZokAq4EGwWbOvh", "4MXLHL9ciI9L5xZSDPnIT5401SuLkPxD", "ZeTnalGsTkJhEt2lgmWxCbn8YeQ0RUO0", "t5SvOIIIG2cl5CJ0KBXCjedpkIP4iETu", "wUmwZuWUmWjdiRe3tWUvZyJzJegZdAy1", "iP2fdsb8J6oVBDOPPbJwmmhRNmQDJh6m"};
        A05();
    }

    public C6K(C0952Hc r17, InterfaceC2517s3 r18, InterfaceC2226nG r19, AbstractC1043Ks r20, int r21, boolean r22, boolean r23, InterfaceC2461r9 r24, InterfaceC2460r8 r25, int r26, int r27, int r28, int r29) {
        super(r17, r18, r19, r20, r21, r22, r23, r24, r26);
        this.A03 = false;
        this.A04 = false;
        this.A05 = false;
        this.A07 = r17;
        this.A09 = r18;
        this.A08 = r24;
        this.A0B = r25;
        int r7 = Math.max(0, r28 - r29);
        this.A06 = r7;
        this.A0A = new AnonymousClass30(r17, r20, r19, r27);
        if (TextUtils.isEmpty(this.A00) == true) goto L5;
        this.A0A.A0q(A03(30, 21, 42), this.A00);
    L5:
        this.A0A.A0q(A03(67, 24, 32), String.format(Locale.US, A03(0, 4, 35), new Object[]{Double.valueOf(((double) r7) / 1000.0d)}));
        this.A0A.A0q(A03(103, 16, 8), Integer.toString(r7));
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L9
        r4.put(A03(4, 10, 97), true);     // Catch: JSONException -> L9
        r4.put(A03(51, 16, 67), r26);     // Catch: JSONException -> L9
        r4.put(A03(14, 16, 34), r21);     // Catch: JSONException -> L9
        this.A0A.A0t(r4);     // Catch: JSONException -> L9
    L7:
        AbstractC2428qc.A0O(this, ViewCompat.MEASURED_STATE_MASK);
    }

    public static /* synthetic */ int A00(C6K r3) {
        return r3.A06;
    }

    public static /* synthetic */ InterfaceC2461r9 A01(C6K r3) {
        return r3.A08;
    }

    public static /* synthetic */ InterfaceC2460r8 A02(C6K r3) {
        return r3.A0B;
    }

    private void A04() {
        if (this.A03 == false) goto L5;
        return;
    L5:
        if (this.A00 <= 0) goto L9;
        this.A03 = true;
        int elapsedMs = (int) (System.currentTimeMillis() - this.A00);
        this.A0B.AEd(elapsedMs);
        return;
    }

    private void A06(String r20, String r21) {
        String r4 = r21;
        if (TextUtils.isEmpty(r20) == false) goto L6;
        return;
    L6:
        if (this.A08.A32().A0U() == true) goto L8;
    L13:
        HashMap r3 = new HashMap();
        if (TextUtils.isEmpty(r4) == false) goto L16;
        r4 = A03(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 9, 91);
    L16:
        r3.put(A03(91, 12, 127), r4);
        C2645u8 r5 = new C2645u8(this.A07, this.A09.A7x(), this.A0F, this.A0C, this.A0A, this.A08.A33(), this.A08);
        r5.A0A(this.A08);
        r5.A06(this.A08.A37(), r20, r3);
        return;
    L8:
        if (this.A02 != null) goto L11;
        this.A02 = new C05550g(this.A07, this, this, this.A08.A1V(), new C1I(this.A07, this.A08, this.A0A, this.A08, this.A0A.A0M(), this.A0F, this.A0C));
        this.A0A.A0k(this.A02);
    L11:
        if (this.A02.A0b(r20, r4, this.A0A.A0Q(), null) == false) goto L13;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final EnumC1700ec A1f(String r3) {
        AAJ(r3);
        return EnumC1700ec.A08;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final void A1g() {
        super.A1g();
        A04();
        if (this.A01 == null) goto L5;
        this.A01.A06();
        this.A01 = null;
    L5:
        C05550g r3 = this.A02;
        if (A0D[2].length() == 4) goto L13;
        String[] r4 = A0D;
        r4[4] = "Gms856nYL4wdZmM2RF8KUCnfJTcG3zKK";
        r4[0] = "XGbpTuOv9k2uupmc7j9zznncRMJnGoeP";
        if (r3 == null) goto L10;
        this.A02.A0W();
        this.A02 = null;
    L10:
        this.A0F.A0V();
        return;
    L13:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final void A1l() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final void A1m() {
        this.A0A.A0j(this);
        this.A0A.A0a();
        ViewGroup r3 = (ViewGroup) this.A0A.A0Q().getParent();
        if (r3 == null) goto L5;
        ViewGroup parent = this.A0A.A0Q();
        r3.removeView(parent);
    L5:
        addView(this.A0A.A0Q(), new FrameLayout.LayoutParams(-1, -1));
        this.A0A.A0d();
        if (this.A06 > 0) goto L8;
    L11:
        this.A0B.AH4(true);
        return;
    L8:
        if (this.A04 == true) goto L11;
        this.A00 = System.currentTimeMillis();
        this.A01 = new C2373pi(this.A06, 100.0f, 100, new Handler(Looper.getMainLooper()), new C0855Di(this));
        this.A01.A07();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final void A1n(boolean r5) {
        if (r5 == true) goto L4;
        return;
    L4:
        if (A0D[6].charAt(5) == '0') goto L8;
        String[] r3 = A0D;
        r3[4] = "5mlyA1Jsc0PWAbQGHDKAeTnsP3ty69hA";
        r3[0] = "EDrOZSRInWKqYiTZNVqbYgnHVeqR0HHX";
        this.A04 = true;
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final void A1o(boolean r3) {
        if (this.A02 == null) goto L8;
        if (this.A02.A0Z() == false) goto L8;
        return;
    L8:
        if (this.A01 == null) goto L10;
        this.A01.A06();
    L10:
        if (r3 == false) goto L13;
        this.A0A.A0W();
        return;
    L13:
        this.A0A.A0b();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final void A1p(boolean r5) {
        if (this.A01 != null) goto L5;
    L9:
        if (r5 == false) goto L12;
        this.A0A.A0V();
        return;
    L12:
        AnonymousClass30 r3 = this.A0A;
        if (A0D[1].charAt(8) != 'z') goto L15;
        A0D[2] = "fJpRK4l9eTZXHwTP0FR";
        r3.A0c();
        return;
    L15:
        throw new RuntimeException();
    L5:
        if (this.A01.A05() == true) goto L9;
        if (this.A01.A04() == true) goto L9;
        this.A01.A07();
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final boolean A1t() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final boolean A1u() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final boolean A1v() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public final boolean A1w(int r5, int r6, Intent r7) {
        if (r5 != C05550g.A0H) goto L19;
        C05550g r3 = this.A02;
        if (A0D[6].charAt(5) == '0') goto L18;
        A0D[1] = "W7Vegf5azP6B6EfIwTJLzc0rw74bFnMR";
        if (r3 == null) goto L21;
        boolean r4 = this.A02.A0Z();
        if (A0D[2].length() == 4) goto L14;
        A0D[7] = "AX2lZp3if2L7aivV8T1NwgyldhdrQZW6";
        if (r4 == false) goto L22;
    L12:
        this.A0A.A0X();
        return true;
    L22:
        return false;
    L14:
        A0D[2] = "225jJAAJ441v1XcW";
        if (r4 == true) goto L12;
        return false;
    L21:
        return false;
    L18:
        throw new RuntimeException();
    L19:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AAJ(String r3) {
        A06(this.A08.A32().A0K().A06(), r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AAK(String r3, String r4) {
        A06(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AAO() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void ABU() {
        new Handler(Looper.getMainLooper()).post(new C0854Dh(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05740z
    public final void AEF() {
        if (this.A05 == false) goto L5;
        return;
    L5:
        this.A05 = true;
        this.A0A.A0b();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05740z
    public final void AEG() {
        if (this.A05 == true) goto L5;
        return;
    L5:
        this.A05 = false;
        this.A0A.A0c();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AF3() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AF7() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AFz(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AH7() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AHi(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AHk(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05740z
    public final void AHr() {
        this.A0A.A0X();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05740z
    public final void AHs() {
        this.A0A.A0Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05740z
    public final void AHt() {
        this.A0A.A0X();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void AI2(String r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void ALX() {
        A1k();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0865Ds
    public final void close() {
        A04();
        this.A0B.AE6();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0859Dm
    public C2502ro getFullScreenAdStyle() {
        return new C2502ro(true, C2502ro.A07, this.A08.A31().A01(), false, ViewCompat.MEASURED_STATE_MASK, null);
    }
}
