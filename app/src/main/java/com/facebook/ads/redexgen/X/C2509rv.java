package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2509rv extends LinearLayout {
    public static String[] A0C;
    public static final int A0D = 0;
    public int A00;
    public AbstractC1043Ks A01;
    public int A02;
    public TextView A03;
    public C2650uD A04;
    public final GradientDrawable A05;
    public final GradientDrawable A06;
    public final ImageView A07;
    public final LinearLayout A08;
    public final RelativeLayout A09;
    public final TextView A0A;
    public final C0952Hc A0B;

    static {
        A0C = new String[]{"qGr1oM6ze2ZvFDq8Ki3qRyObr5yzRiJx", "GLhQikeqKozzt8o0SUwffnX5udb8oJhX", "2L4KKrHXh4pefLzkJRf8f09TlA9KR0NV", "T9fSNkPH9eMciWKd16clkbXZ3ykgb54M", "faicLsaAheKF2xUwCFU0HAFzkiHnyWgp", "0QtCZdrMF7Ex6Wq3s19CgAsJPWeoHmD8", "KP6WAOmVSLY7bWYEX9zVsd7UruvbgzkW", "NylqH8MrhRt2V7B6iVtXBwRRmORn3eZu"};
        A0D = AbstractC2386pv.A0H;
    }

    public C2509rv(C0952Hc r3, AbstractC1043Ks r4, int r5) {
        super(r3);
        this.A05 = new GradientDrawable();
        this.A06 = new GradientDrawable();
        this.A0B = r3;
        this.A01 = r4;
        this.A02 = this.A01.A36().A00();
        this.A07 = new ImageView(r3);
        this.A08 = new LinearLayout(r3);
        this.A09 = new RelativeLayout(r3);
        this.A0A = new TextView(r3);
        this.A00 = r5;
        A02();
    }

    private void A00() {
        if (this.A04 != null) goto L6;
        A05();
        return;
    }

    private void A01() {
        if (this.A03 != null) goto L6;
        A06();
        return;
    }

    private void A02() {
        this.A05.setShape(1);
        this.A05.setColor(Integer.MIN_VALUE);
        this.A06.setShape(0);
        this.A06.setColor(Integer.MIN_VALUE);
        this.A06.setCornerRadii(new float[]{50.0f, 50.0f, 50.0f, 50.0f, 50.0f, 50.0f, 50.0f, 50.0f});
        A04();
        this.A09.addView(this.A0A);
        A03();
        this.A09.addView(this.A07);
        setToolbarActionMode(this.A00);
        setGravity(17);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.setMargins(AbstractC2386pv.A0e, 0, AbstractC2386pv.A0e, 0);
        this.A08.addView(this.A09, r3);
        addView(this.A08, new LinearLayout.LayoutParams(-2, -2));
    }

    private void A03() {
        this.A07.setColorFilter(-1);
        this.A07.setPadding(AbstractC2386pv.A0y, AbstractC2386pv.A0y, AbstractC2386pv.A0y, AbstractC2386pv.A0y);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(A0D, A0D);
        r3.addRule(1, this.A0A.getId());
        this.A07.setLayoutParams(r3);
    }

    private void A04() {
        this.A0A.setTextColor(-1);
        this.A0A.setTextSize(12.0f);
        if (Build.VERSION.SDK_INT < 28) goto L5;
        Typeface r3 = Typeface.create(Typeface.SANS_SERIF, 500, false);
        this.A0A.setTypeface(r3);
    L5:
        this.A0A.setPadding(AbstractC2386pv.A0c, 0, 0, 0);
        AbstractC2428qc.A0L(this.A0A);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r4.addRule(15);
        this.A0A.setLayoutParams(r4);
    }

    private void A05() {
        this.A04 = new C2650uD(this.A0B, true);
        this.A04.A05(1308622847, -1, 255, false);
        this.A04.setCountdownTextSize((int) (AbstractC2388px.A02 * 15.0f));
        this.A04.setVisibility(8);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(A0D, A0D);
        r3.addRule(13);
        this.A09.addView(this.A04, r3);
    }

    private void A06() {
        this.A03 = new TextView(this.A0B);
        this.A03.setTextColor(-1);
        this.A03.setTextSize(14.0f);
        if (Build.VERSION.SDK_INT < 28) goto L7;
        this.A03.setTypeface(Typeface.create(Typeface.SANS_SERIF, 700, false));
    L5:
        this.A03.setShadowLayer(2.0f, 1.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
        this.A03.setVisibility(8);
        this.A03.setPadding(AbstractC2386pv.A0c, 0, AbstractC2386pv.A0c, 0);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
        r3.gravity = 16;
        this.A08.addView(this.A03, 0, r3);
        return;
    L7:
        this.A03.setTypeface(Typeface.DEFAULT_BOLD);
        goto L5
    }

    private void A07(String r9) {
        if (TextUtils.isEmpty(r9) == false) goto L5;
        return;
    L5:
        this.A0A.setText(r9);
        this.A0A.setVisibility(0);
        ImageView r6 = this.A07;
        int r5 = AbstractC2386pv.A0y;
        int r4 = AbstractC2386pv.A0y;
        int r3 = AbstractC2386pv.A0y;
        String[] r7 = A0C;
        String r8 = r7[0];
        String r10 = r7[6];
        if (r8.charAt(24) != r10.charAt(24)) goto L8;
        String[] r11 = A0C;
        r11[1] = "AZx3si48BrJIzI6lxarAMnuTy1jTylGn";
        r11[7] = "jJOuKs0IpXdaj5Qo3UCZMDuYZwm2lMwx";
        r6.setPadding(0, r5, r4, r3);
        this.A09.setBackground(this.A06);
        return;
    L8:
        throw new RuntimeException();
    }

    public final void A08() {
        if (this.A04 == null) goto L6;
        this.A04.A02();
        return;
    }

    public final void A09() {
        if (this.A04 == null) goto L10;
        C2650uD r3 = this.A04;
        String[] r4 = A0C;
        String r5 = r4[1];
        String r6 = r4[7];
        if (r5.charAt(13) == r6.charAt(13)) goto L9;
        String[] r7 = A0C;
        r7[4] = "sI3SeYbT8wRhKF2d6rzgQUgbiMyMiEih";
        r7[2] = "5PHiyS0s9LvMufB4gTB8mVsnJdFfCX5C";
        r3.A03();
        return;
    L9:
        throw new RuntimeException();
    }

    public final void A0A(int r4, int r5) {
        A01();
        A00();
        setVisibility(0);
        this.A09.setBackground(null);
        this.A07.setVisibility(4);
        this.A0A.setVisibility(8);
        if (this.A03 == null) goto L6;
        this.A03.setVisibility(8);
    L6:
        if (this.A04 == null) goto L9;
        float progress = ((r5 - r4) * 100.0f) / r5;
        this.A04.A04(progress, r4);
        this.A04.setVisibility(0);
        return;
    }

    public final void A0B(AbstractC1043Ks r3) {
        this.A01 = r3;
        this.A02 = this.A01.A36().A00();
    }

    public final void A0C(boolean r4) {
        if (this.A03 == null) goto L13;
        TextView r3 = this.A03;
        int r5 = 0;
        if (r4 == false) goto L12;
        int r6 = 0;
    L7:
        r3.setVisibility(r6);
        if (r4 == false) goto L11;
    L9:
        setVisibility(r5);
        return;
    L11:
        r5 = 4;
        goto L9
    L12:
        r6 = 8;
        goto L7
    }

    public final boolean A0D() {
        if (this.A00 != 2) goto L5;
    L8:
        return false;
    L5:
        if (this.A00 == 4) goto L8;
        return true;
    }

    private EnumC2439qn getNtdIcon() {
        switch(this.A02) {
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L4;
            case 4: goto L4;
            case 5: goto L4;
            case 6: goto L7;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        EnumC2439qn actionEncodedImage = EnumC2439qn.A0w;
        return actionEncodedImage;
    L6:
        EnumC2439qn actionEncodedImage2 = EnumC2439qn.A0H;
        return actionEncodedImage2;
    L7:
        EnumC2439qn actionEncodedImage3 = EnumC2439qn.A0G;
        return actionEncodedImage3;
    L8:
        EnumC2439qn actionEncodedImage4 = EnumC2439qn.A0F;
        return actionEncodedImage4;
    L9:
        EnumC2439qn actionEncodedImage5 = EnumC2439qn.A0n;
        return actionEncodedImage5;
    }

    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener r3) {
        setOnClickListener(r3);
    }

    public void setCountdownText(String r3) {
        A01();
        if (this.A03 == null) goto L6;
        this.A03.setText(r3);
        this.A03.setVisibility(0);
        return;
    }

    public void setInitialUnskippableSeconds(int r3) {
        if (r3 <= 0) goto L5;
        setToolbarActionMode(2);
        return;
    }

    public void setToolbarActionMode(int r8) {
        this.A0B.A0F().AHL(r8);
        this.A00 = r8;
        setVisibility(4);
        this.A0A.setVisibility(8);
        if (this.A01.A2Z() == false) goto L12;
        C2650uD r5 = this.A04;
        String[] r3 = A0C;
        String r4 = r3[0];
        String r6 = r3[6];
        if (r4.charAt(24) != r6.charAt(24)) goto L7;
        String[] r7 = A0C;
        r7[1] = "Zfh21neEYHGrqu6AehVHGLHZIiTgPzux";
        r7[7] = "LUYmK6n3EQhvaZrbcn1uq5zIxM57Ekrm";
        if (r5 == null) goto L11;
        this.A04.setVisibility(8);
    L11:
        this.A07.setVisibility(0);
    L7:
        throw new RuntimeException();
    L12:
        this.A09.setBackground(this.A05);
        this.A07.setPadding(AbstractC2386pv.A0y, AbstractC2386pv.A0y, AbstractC2386pv.A0y, AbstractC2386pv.A0y);
        switch(r8) {
            case 0: goto L34;
            case 1: goto L33;
            case 8: goto L26;
            case 9: goto L25;
            default: goto L14;
        };
    L14:
        EnumC2439qn r9 = EnumC2439qn.A0t;
    L15:
        Bitmap r10 = AbstractC2440qo.A01(r9);
        this.A07.setImageBitmap(r10);
        if (r8 != 1) goto L19;
        AbstractC2428qc.A0H(1005, this.A07);
        return;
    L19:
        if (r8 != 8) goto L21;
        AbstractC2428qc.A0H(1009, this.A07);
        return;
    L21:
        ImageView r11 = this.A07;
        String[] r12 = A0C;
        String r13 = r12[0];
        String r14 = r12[6];
        if (r13.charAt(24) != r14.charAt(24)) goto L7;
        A0C[5] = "K9a8xkZfDY2e81FBiuSbRpEw5l9HcCeI";
        AbstractC2428qc.A0H(1002, r11);
        return;
    L25:
        r9 = EnumC2439qn.A0w;
        A07(this.A01.A36().A05());
        setVisibility(0);
        goto L15
    L26:
        r9 = getNtdIcon();
        A07(this.A01.A36().A06());
        boolean r15 = this.A01.A2Z();
        if (A0C[3].charAt(16) != '1') goto L7;
        String[] r16 = A0C;
        r16[1] = "kSspEgPHff5bTec2yY1OzwZgNUNGbpOv";
        r16[7] = "8sBya8qMoblwRLZo0ZyILnJ6YfiCL582";
        if (r15 == false) goto L32;
        A0C(false);
    L32:
        setVisibility(0);
        goto L15
    L33:
        r9 = EnumC2439qn.A0n;
        A07(this.A01.A36().A0A());
        setVisibility(0);
        goto L15
    L34:
        r9 = EnumC2439qn.A0t;
        setVisibility(0);
        goto L15
    }
}
