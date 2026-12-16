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
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class F0 extends LinearLayout implements InterfaceC2606tU {
    public static byte[] A0E;
    public static String[] A0F;
    public static final int A0G = 0;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public static final int A0K = 0;
    public static final Uri A0L = null;
    public static final View.OnTouchListener A0M = null;
    public ImageView A00;
    public ImageView A01;
    public ImageView A02;
    public ImageView A03;
    public LinearLayout A04;
    public C2598tM A05;
    public InterfaceC2605tT A06;
    public String A07;
    public final WebView A08;
    public final C0952Hc A09;
    public final InterfaceC2602tQ A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public static String A06(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0E, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 39);
        String[] r9 = A0F;
        String r10 = r9[3];
        String r11 = r9[1];
        if (r10.charAt(13) == r11.charAt(13)) goto L9;
        String[] r12 = A0F;
        r12[6] = "2vQcPj1ELj1bu";
        r12[0] = "7aOELiI6quiDs";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A0A() {
        A0E = new byte[]{80, 115, 113, 121, 27, 52, 55, 43, 61, 39, 14, 19, 22, 0, 19, 5, 14, 49, 36, 47, 97, 47, 32, 53, 40, 55, 36, 97, 35, 51, 46, 54, 50, 36, 51, 5, 6, 11, 17, 16, 94, 6, 8, 5, 10, 15, 18, 29, 23, 1, 28, 26, 23, 93, 26, 29, 7, 22, 29, 7, 93, 18, 16, 7, 26, 28, 29, 93, 37, 58, 54, 36, 27, 23, 21, 86, 25, 22, 28, 10, 23, 17, 28, 86, 27, 16, 10, 23, 21, 29, 80, 76, 76, 72, 2, 23, 23, 79, 79, 79, 22, 94, 89, 91, 93, 90, 87, 87, 83, 22, 91, 87, 85};
    }

    static {
        A0F = new String[]{"knq4crm7fvqQP", "POuWJNR6FFtqsTvB6KeDXgsqVDDrfXB5", "10LYd3PkBnL3JTlwXO74lkb8laVhyfxM", "yGvyB2PsIdOlgSHN7xWAdIyeKrkcUuSJ", "30OsfDGqNeLBXhmKwxFpv8WuoKRgKdOB", "v4mwmIuaROl", "LuFvPWZsJ2RrZ", "py7QobRXpH9AZVstdVJJOkEIejHuBaN9"};
        A0A();
        A0I = Color.rgb(224, 224, 224);
        A0L = AbstractC2354pP.A00(A06(90, 23, 31));
        A0M = new ViewOnTouchListenerC2587tB();
        A0K = Color.argb(34, 0, 0, 0);
        A0G = AbstractC2386pv.A0R;
        A0H = AbstractC2386pv.A0K;
        A0J = AbstractC2386pv.A0B;
    }

    public F0(C0952Hc r3, WebView r4) {
        this(r3, r4, false, false);
    }

    public F0(C0952Hc r3, WebView r4, boolean r5, boolean r6) {
        super(r3);
        this.A0A = new F1(this);
        this.A08 = r4;
        this.A09 = r3;
        this.A0B = AbstractC2206mw.A06(r3);
        this.A0D = r5;
        this.A0C = r6;
        A08();
        if (r6 == false) goto L6;
        A0C(false);
        return;
    }

    public static /* synthetic */ int A00() {
        return A0K;
    }

    public static /* synthetic */ WebView A01(F0 r3) {
        return r3.A08;
    }

    public static /* synthetic */ ImageView A02(F0 r3) {
        return r3.A00;
    }

    public static /* synthetic */ ImageView A03(F0 r3) {
        return r3.A02;
    }

    public static /* synthetic */ C0952Hc A04(F0 r3) {
        return r3.A09;
    }

    public static /* synthetic */ InterfaceC2605tT A05(F0 r3) {
        return r3.A06;
    }

    public static /* synthetic */ String A07(F0 r3) {
        return r3.A07;
    }

    private void A08() {
        AbstractC2428qc.A0O(this, -1);
        setGravity(16);
        this.A01 = new ImageView(this.A09);
        this.A01.setContentDescription(A06(4, 5, 127));
        ViewGroup.LayoutParams r3 = new LinearLayout.LayoutParams(A0G, A0G);
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0N));
        this.A01.setOnTouchListener(A0M);
        this.A01.setOnClickListener(new ViewOnClickListenerC2588tC(this));
        addView(this.A01, r3);
        if (this.A0B == true) goto L5;
    L7:
        this.A05 = new C2598tM(this.A09);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(0, -2);
        if (this.A0B == false) goto L10;
    L11:
        float r4 = 0.5f;
    L12:
        r7.weight = r4;
        this.A05.setGravity(17);
        if (C2205mv.A2z(this.A09) == true) goto L15;
    L24:
        addView(this.A05, r7);
    L18:
        if (this.A0B == true) goto L20;
    L22:
        this.A03 = new ImageView(this.A09);
        ViewGroup.LayoutParams r5 = new LinearLayout.LayoutParams(A0G, A0G);
        this.A03.setContentDescription(A06(16, 19, 102));
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setOnTouchListener(A0M);
        this.A03.setOnClickListener(new ViewOnClickListenerC2591tF(this));
        addView(this.A03, r5);
        A09();
        return;
    L20:
        if (C2205mv.A2z(this.A09) == true) goto L22;
        this.A02 = new ImageView(this.A09);
        this.A02.setEnabled(false);
        this.A02.setAlpha(0.3f);
        this.A02.setContentDescription(A06(9, 7, 70));
        ViewGroup.LayoutParams titleViewsParams = new LinearLayout.LayoutParams(A0G, A0G);
        this.A02.setScaleType(ImageView.ScaleType.CENTER);
        this.A02.setImageBitmap(AbstractC2440qo.A02(EnumC2439qn.A0L));
        this.A02.setOnTouchListener(A0M);
        this.A02.setOnClickListener(new ViewOnClickListenerC2590tE(this));
        addView(this.A02, titleViewsParams);
        goto L22
    L15:
        if (this.A0D == true) goto L24;
        this.A04 = new LinearLayout(this.A09);
        this.A04.setOrientation(1);
        this.A04.setPadding(0, A0J, 0, A0J);
        r7.setMarginStart(0);
        addView(this.A04, r7);
        ImageView r6 = new ImageView(this.A09);
        r6.setScaleType(ImageView.ScaleType.CENTER);
        r6.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0k));
        r6.setPadding(0, A0H, 0, A0H);
        LinearLayout.LayoutParams closeButtonParams = new LinearLayout.LayoutParams(-1, -2);
        this.A04.addView(r6, closeButtonParams);
        LinearLayout.LayoutParams titleViewsParams2 = new LinearLayout.LayoutParams(-1, -2);
        this.A04.addView(this.A05, titleViewsParams2);
        goto L18
    L10:
        if (C2205mv.A2z(this.A09) == true) goto L11;
        r4 = 1.0f;
        goto L12
    L5:
        if (C2205mv.A2z(this.A09) == true) goto L7;
        this.A00 = new ImageView(this.A09);
        this.A00.setEnabled(false);
        this.A00.setAlpha(0.3f);
        this.A00.setContentDescription(A06(0, 4, 53));
        ViewGroup.LayoutParams backButtonParams = new LinearLayout.LayoutParams(A0G, A0G);
        this.A00.setScaleType(ImageView.ScaleType.CENTER);
        this.A00.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0L));
        this.A00.setOnTouchListener(A0M);
        this.A00.setOnClickListener(new ViewOnClickListenerC2589tD(this));
        addView(this.A00, backButtonParams);
        goto L7
    }

    private void A09() {
        Bitmap r3 = null;
        boolean r6 = C2205mv.A0i(this.A09);
        if (r6 == true) goto L10;
        PackageManager r5 = this.A09.getPackageManager();
        if (r5 == null) goto L10;
        List<ResolveInfo> r4 = r5.queryIntentActivities(new Intent(A06(46, 26, 84), A0L), 65536);
        if (r4.isEmpty() == false) goto L16;
        this.A03.setVisibility(8);
        goto L10
    L16:
        if (r4.size() == 1) goto L18;
    L24:
        r3 = getExternalBrowserBitmap();
        goto L10
    L18:
        if (r4.get(0).activityInfo == null) goto L24;
        String r7 = r4.get(0).activityInfo.packageName;
        if (A06(72, 18, 95).equals(r7) == false) goto L24;
        EnumC2439qn r8 = EnumC2439qn.A0O;
        if (A0F[4].charAt(28) == 'h') goto L26;
        String[] r9 = A0F;
        r9[3] = "wfUY0m3OLxiViQ5pYdTJeAjco4FSuRgM";
        r9[1] = "aNDMwOovjkuIBRKYf6vflm3uDfmFdOS8";
        r3 = AbstractC2440qo.A01(r8);
        goto L10
    L26:
        throw new RuntimeException();
    L10:
        if (C2205mv.A2z(this.A09) == true) goto L12;
        if (r6 == true) goto L12;
    L13:
        this.A03.setImageBitmap(r3);
        return;
    L12:
        this.A03.setVisibility(0);
        r3 = getExternalBrowserBitmap();
        goto L13
    }

    public static /* synthetic */ void A0B(F0 r3, boolean r4) {
        r3.A0D(r4);
    }

    private void A0C(boolean r6) {
        if (r6 == false) goto L13;
        int r4 = 0;
    L5:
        if (this.A00 == null) goto L7;
        this.A00.setVisibility(r4);
    L7:
        ImageView r3 = this.A02;
        String[] r5 = A0F;
        String r7 = r5[3];
        String r8 = r5[1];
        int r9 = r7.charAt(13);
        int visibility = r8.charAt(13);
        if (r9 == visibility) goto L15;
        A0F[4] = "60KYo7QhjtgENhj2KqPalgoBByrtiSu8";
        if (r3 == null) goto L16;
        this.A02.setVisibility(r4);
        return;
    L16:
        return;
    L15:
        throw new RuntimeException();
    L13:
        r4 = 8;
        goto L5
    }

    private void A0D(boolean r3) {
        if (r3 == false) goto L5;
        A0C(true);
        return;
    }

    public static /* synthetic */ boolean A0E(F0 r3) {
        return r3.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public InterfaceC2602tQ getBrowserNavigationListener() {
        return this.A0A;
    }

    private Bitmap getExternalBrowserBitmap() {
        if (this.A0C == false) goto L11;
        Bitmap r3 = AbstractC2440qo.A01(EnumC2439qn.A0Q);
        if (A0F[5].length() == 31) goto L9;
        A0F[4] = "wMzYYSB4aZPNeA9ARsTFIivGNhHq4oSc";
        return r3;
    L9:
        throw new RuntimeException();
    L11:
        return AbstractC2440qo.A01(EnumC2439qn.A0P);
    }

    public void setCloseButtonVisibility(int r3) {
        this.A01.setVisibility(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public void setListener(InterfaceC2605tT r3) {
        this.A06 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public void setTitle(String r3) {
        this.A05.setTitle(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2606tU
    public void setUrl(String r5) {
        this.A07 = r5;
        if (TextUtils.isEmpty(this.A07) == false) goto L5;
    L6:
        this.A05.setSubtitle(null);
        this.A03.setEnabled(false);
        this.A03.setColorFilter(new PorterDuffColorFilter(A0I, PorterDuff.Mode.SRC_IN));
        return;
    L5:
        if (A06(35, 11, 67).equals(this.A07) == true) goto L6;
        this.A05.setSubtitle(this.A07);
        this.A03.setEnabled(true);
        this.A03.setColorFilter(null);
    }
}
