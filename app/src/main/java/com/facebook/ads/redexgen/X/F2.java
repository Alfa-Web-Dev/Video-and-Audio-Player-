package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class F2 extends LinearLayout implements InterfaceC2606tU {
    public static byte[] A0C;
    public static String[] A0D;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public static final Uri A0H = null;
    public static final View.OnTouchListener A0I = null;
    public ImageView A00;
    public ImageView A01;
    public ImageView A02;
    public ImageView A03;
    public C2597tL A04;
    public InterfaceC2605tT A05;
    public String A06;
    public final WebView A07;
    public final C0952Hc A08;
    public final InterfaceC2602tQ A09;
    public final boolean A0A;
    public final boolean A0B;

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0C, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 110);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0A() {
        A0C = new byte[]{-18, 13, 15, 23, -21, 20, 23, 27, 13, 17, 58, 61, 66, 44, 61, 47, -53, -20, -31, -22, -100, -22, -35, -16, -27, -14, -31, -100, -34, -18, -21, -13, -17, -31, -18, 27, 28, 41, 47, 46, -12, 28, 38, 27, 40, 37, 42, 55, 45, 59, 56, 50, 45, -9, 50, 55, 61, 46, 55, 61, -9, 42, 44, 61, 50, 56, 55, -9, 31, 18, 14, 32, 72, 84, 82, 19, 70, 83, 73, 87, 84, 78, 73, 19, 72, 77, 87, 84, 82, 74, 53, 65, 65, 61, 7, -4, -4, 68, 68, 68, -5, 51, 46, 48, 50, 47, 60, 60, 56, -5, 48, 60, 58};
    }

    static {
        A0D = new String[]{"BcFQtfDK9hAKOHqMXZ8WU6w7kFFUFtET", "X99THADY", "xrszHQ9U", "LYniCeaA4In2f6PN1EUmKn0u4UFNnAjg", "67LwLf7vOYRi", "KnFyaMa0IlAp039IMTM4cUE050arzdiU", "KZPDiGlj7ylPLpBKS8aEPn6szpzZSRmX", "X62cFkrE6UVt0O0iOT2HQ44CPhejJ5g7"};
        A0A();
        A0F = Color.rgb(224, 224, 224);
        A0G = Color.argb(34, 0, 0, 0);
        A0E = AbstractC2386pv.A0n;
        A0H = AbstractC2354pP.A00(A06(90, 23, 95));
        A0I = new ViewOnTouchListenerC2582t6();
    }

    public F2(C0952Hc r3, WebView r4, boolean r5) {
        super(r3);
        this.A09 = new F3(this);
        this.A07 = r4;
        this.A08 = r3;
        this.A0A = AbstractC2206mw.A06(r3);
        this.A0B = r5;
        A08();
        A0C(false);
        AbstractC2428qc.A0H(1113, this);
    }

    public static /* synthetic */ int A00() {
        return A0G;
    }

    public static /* synthetic */ WebView A01(F2 r3) {
        return r3.A07;
    }

    public static /* synthetic */ ImageView A02(F2 r3) {
        return r3.A00;
    }

    public static /* synthetic */ ImageView A03(F2 r3) {
        return r3.A02;
    }

    public static /* synthetic */ C0952Hc A04(F2 r3) {
        return r3.A08;
    }

    public static /* synthetic */ InterfaceC2605tT A05(F2 r3) {
        return r3.A05;
    }

    public static /* synthetic */ String A07(F2 r3) {
        return r3.A06;
    }

    private void A08() {
        AbstractC2428qc.A0O(this, -1);
        setGravity(16);
        this.A01 = new ImageView(this.A08);
        this.A01.setContentDescription(A06(4, 5, 58));
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(A0E, A0E);
        r3.setMargins(0, 0, AbstractC2386pv.A0e, 0);
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0N));
        this.A01.setOnTouchListener(A0I);
        this.A01.setOnClickListener(new ViewOnClickListenerC2583t7(this));
        addView(this.A01, r3);
        if (this.A0A == true) goto L5;
    L7:
        this.A04 = new C2597tL(this.A08);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(0, -2);
        if (this.A0A == false) goto L10;
    L11:
        float r5 = 0.5f;
    L12:
        r4.weight = r5;
        this.A04.setGravity(17);
        if (C2205mv.A2z(this.A08) == true) goto L15;
    L24:
        View r6 = this.A04;
        String[] r7 = A0D;
        String r8 = r7[3];
        String r9 = r7[6];
        if (r8.charAt(7) == r9.charAt(7)) goto L29;
        String[] r10 = A0D;
        r10[1] = "wak0M6ib";
        r10[2] = "1XgxFmUy";
        addView(r6, r4);
    L18:
        if (this.A0A == true) goto L20;
    L22:
        this.A03 = new ImageView(this.A08);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(A0E, A0E);
        r11.setMargins(AbstractC2386pv.A0e, 0, 0, 0);
        this.A03.setContentDescription(A06(16, 19, 14));
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setOnTouchListener(A0I);
        this.A03.setOnClickListener(new ViewOnClickListenerC2586tA(this));
        addView(this.A03, r11);
        AbstractC2428qc.A0H(1115, this.A03);
        A09();
        return;
    L20:
        if (C2205mv.A2z(this.A08) == true) goto L22;
        this.A02 = new ImageView(this.A08);
        this.A02.setEnabled(false);
        this.A02.setAlpha(0.3f);
        this.A02.setContentDescription(A06(9, 7, 93));
        ViewGroup.LayoutParams titleViewsParams = new LinearLayout.LayoutParams(A0E, A0E);
        this.A02.setScaleType(ImageView.ScaleType.CENTER);
        this.A02.setImageBitmap(AbstractC2440qo.A02(EnumC2439qn.A0M));
        this.A02.setOnTouchListener(A0I);
        this.A02.setOnClickListener(new ViewOnClickListenerC2585t9(this));
        addView(this.A02, titleViewsParams);
        goto L22
    L29:
        throw new RuntimeException();
    L15:
        if (this.A0B == true) goto L24;
        LinearLayout r12 = new LinearLayout(this.A08);
        r12.setOrientation(1);
        addView(r12, r4);
        AbstractC2428qc.A0L(r12);
        ImageView r13 = new ImageView(this.A08);
        r13.setScaleType(ImageView.ScaleType.CENTER);
        r13.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0k));
        r12.addView(r13, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams closeButtonParams = new LinearLayout.LayoutParams(-1, -2);
        r12.addView(this.A04, closeButtonParams);
        goto L18
    L10:
        if (C2205mv.A2z(this.A08) == true) goto L11;
        r5 = 1.0f;
        goto L12
    L5:
        if (C2205mv.A2z(this.A08) == true) goto L7;
        this.A00 = new ImageView(this.A08);
        this.A00.setEnabled(false);
        this.A00.setAlpha(0.3f);
        this.A00.setContentDescription(A06(0, 4, 62));
        ViewGroup.LayoutParams backButtonParams = new LinearLayout.LayoutParams(A0E, A0E);
        this.A00.setScaleType(ImageView.ScaleType.CENTER);
        this.A00.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0M));
        this.A00.setOnTouchListener(A0I);
        this.A00.setOnClickListener(new ViewOnClickListenerC2584t8(this));
        addView(this.A00, backButtonParams);
        goto L7
    }

    private void A09() {
        Bitmap r4 = null;
        boolean r6 = C2205mv.A0i(this.A08);
        if (r6 == true) goto L14;
        PackageManager r5 = this.A08.getPackageManager();
        String[] r3 = A0D;
        String r7 = r3[3];
        String r8 = r3[6];
        if (r7.charAt(7) == r8.charAt(7)) goto L29;
        A0D[0] = "lQYGsBWT24Q2YVMaF1tmmHwBjIp9uckf";
        if (r5 == null) goto L14;
        List<ResolveInfo> r9 = r5.queryIntentActivities(new Intent(A06(46, 26, 91), A0H), 65536);
        if (r9.isEmpty() == false) goto L21;
        ImageView r10 = this.A03;
        String[] r11 = A0D;
        String r12 = r11[5];
        String r13 = r11[7];
        if (r12.charAt(10) == r13.charAt(10)) goto L19;
        String[] r14 = A0D;
        r14[3] = "k9u9nASwQo9p6YeHFfN1cTIckCKFKkxM";
        r14[6] = "FVRvmn8raceFS21tZwAIPV0R9ueq98qI";
        r10.setVisibility(8);
        goto L14
    L19:
        r10.setVisibility(8);
        goto L14
    L21:
        if (r9.size() == 1) goto L23;
    L27:
        r4 = getExternalBrowserBitmap();
        goto L14
    L23:
        if (r9.get(0).activityInfo == null) goto L27;
        String r15 = r9.get(0).activityInfo.packageName;
        if (A06(72, 18, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE).equals(r15) == false) goto L27;
        r4 = AbstractC2440qo.A01(EnumC2439qn.A0O);
        goto L14
    L29:
        throw new RuntimeException();
    L14:
        if (C2205mv.A2z(this.A08) == true) goto L16;
        if (r6 == true) goto L16;
    L17:
        this.A03.setImageBitmap(r4);
        return;
    L16:
        this.A03.setVisibility(0);
        r4 = getExternalBrowserBitmap();
        goto L17
    }

    public static /* synthetic */ void A0B(F2 r3, boolean r4) {
        r3.A0D(r4);
    }

    private void A0C(boolean r3) {
        if (r3 == false) goto L11;
        int r4 = 0;
    L5:
        if (this.A00 == null) goto L8;
        this.A00.setVisibility(r4);
    L8:
        if (this.A02 == null) goto L12;
        this.A02.setVisibility(r4);
        return;
    L12:
        return;
    L11:
        r4 = 8;
        goto L5
    }

    private void A0D(boolean r3) {
        if (r3 == false) goto L5;
        A0C(true);
        return;
    }

    public static /* synthetic */ boolean A0E(F2 r3) {
        return r3.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public InterfaceC2602tQ getBrowserNavigationListener() {
        return this.A09;
    }

    public static Bitmap getExternalBrowserBitmap() {
        return AbstractC2440qo.A01(EnumC2439qn.A0Q);
    }

    public void setCloseButtonVisibility(int r3) {
        this.A01.setVisibility(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public void setListener(InterfaceC2605tT r3) {
        this.A05 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public void setTitle(String r3) {
        this.A04.setTitle(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public void setUrl(String r7) {
        this.A06 = r7;
        if (TextUtils.isEmpty(this.A06) == true) goto L8;
        String r5 = A06(35, 11, 76);
        String r4 = this.A06;
        if (A0D[4].length() == 25) goto L15;
        A0D[0] = "AeRJB9OTfMvsbBGGlXyED2wo8BwDWifT";
        if (r5.equals(r4) == true) goto L8;
        this.A04.setSubtitle(this.A06);
        ImageView r6 = this.A03;
        String[] r3 = A0D;
        String r8 = r3[5];
        String r9 = r3[7];
        if (r8.charAt(10) == r9.charAt(10)) goto L13;
        String[] r10 = A0D;
        r10[3] = "CdcgRHbkiupQGtXo0S5IQ6iiLJJUYX6Y";
        r10[6] = "vmQ5n0yhFYv8xX8lqJCwlk97Jzxr9JD0";
        r6.setEnabled(true);
        this.A03.setColorFilter(null);
        return;
    L13:
        String[] r11 = A0D;
        r11[1] = "st1TAnSo";
        r11[2] = "hb2Gh0RK";
        r6.setEnabled(false);
        this.A03.setColorFilter(null);
        return;
    L15:
        throw new RuntimeException();
    L8:
        this.A04.setSubtitle(null);
        this.A03.setEnabled(false);
        this.A03.setColorFilter(new PorterDuffColorFilter(A0F, PorterDuff.Mode.SRC_IN));
    }
}
