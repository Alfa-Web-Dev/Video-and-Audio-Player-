package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.Button;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2653uG extends Button {
    public static byte[] A0A;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public int A00;
    public int A01;
    public int A02;
    public C1746fN A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final int A07;
    public final Runnable A08;
    public final Runnable A09;

    public static String A09(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 64);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0C() {
        A0A = new byte[]{120, 113, 94, 6};
    }

    static {
        A0C();
        A0B = (int) (AbstractC2388px.A02 * 16.0f);
        A0C = (int) (AbstractC2388px.A02 * 4.0f);
    }

    public AbstractC2653uG(C0952Hc r3, C1746fN r4) {
        super(r3);
        this.A04 = false;
        this.A02 = 0;
        this.A00 = 0;
        this.A01 = A0C;
        this.A05 = true;
        this.A06 = false;
        this.A08 = new C0877Ee(this);
        this.A09 = new C0876Ed(this);
        this.A03 = r4;
        this.A07 = C2205mv.A03(r3);
        AbstractC2428qc.A0b(this, false, 16);
        setGravity(17);
        if (C2205mv.A2J(r3) == false) goto L5;
        setAllCaps(false);
    L5:
        A0A();
    }

    public static /* synthetic */ int A06(AbstractC2653uG r3) {
        return r3.A07;
    }

    public static /* synthetic */ Runnable A07(AbstractC2653uG r3) {
        return r3.A09;
    }

    public static /* synthetic */ Runnable A08(AbstractC2653uG r3) {
        return r3.A08;
    }

    private void A0A() {
        if (this.A03 == null) goto L5;
        this.A00 = this.A03.A09(this.A06);
        this.A02 = this.A03.A0A(this.A06);
    L5:
        int r3 = this.A00;
        if (this.A05 == false) goto L10;
        int r4 = this.A01;
    L8:
        AbstractC2428qc.A0R(this, r3, r4);
        setTextColor(this.A02);
        return;
    L10:
        r4 = 0;
        goto L8
    }

    private void A0B() {
        if (this.A07 >= 0) goto L5;
        return;
    L5:
        if (this.A04 == true) goto L11;
        this.A04 = true;
        if (C2205mv.A2m(getContext()) == false) goto L12;
        postDelayed(this.A08, this.A07);
        return;
    L12:
        return;
    }

    public void A0D() {
        String r3 = getText().toString();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        String text = A09(1, 3, 109);
        String[] r4 = r3.split(text);
        int r5 = 0;
    L7:
        if (r5 >= r4.length) goto L9;
        StringBuilder r6 = new StringBuilder();
        String text2 = r4[r5].substring(0, 1).toUpperCase(Locale.getDefault());
        StringBuilder r7 = r6.append(text2);
        String text3 = r4[r5];
        String text4 = text3.substring(1).toLowerCase(Locale.getDefault());
        String text5 = r7.append(text4).toString();
        r4[r5] = text5;
        r5 = r5 + 1;
        goto L7
    L9:
        String text6 = A09(0, 1, 24);
        super.setText(AbstractC2646u9.A01(text6, r4));
    }

    public C1746fN getColorInfo() {
        return this.A03;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A0B();
    }

    public void setCornerRadiusPx(int r3) {
        this.A01 = r3;
    }

    public void setRoundedCornersEnabled(boolean r3) {
        this.A05 = r3;
        A0A();
    }

    public void setText(String r3) {
        super.setText(r3.toUpperCase(Locale.US));
    }

    public void setUpButtonColors(C1746fN r3) {
        this.A03 = r3;
        A0A();
    }

    public void setViewShowsOverMedia(boolean r3) {
        this.A06 = r3;
        A0A();
    }
}
