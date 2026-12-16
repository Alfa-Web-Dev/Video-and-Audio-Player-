package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2507rt extends LinearLayout {
    public static String[] A0C;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public int A00;
    public boolean A01;
    public boolean A02;
    public int A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final ImageView A07;
    public final LinearLayout A08;
    public final TextView A09;
    public final C0952Hc A0A;
    public final C2650uD A0B;

    static {
        A0C = new String[]{"RdKbZKE5ShqjtspsYuId0BpVT", "jFs6Ox2yxsj", "", "O0DGVMIkWcl", "ZjYxtVw01iwSMNXN0b17Jtyc9gHU9Z2d", "b1LSaO6GQJOSELIr8C99", "", "wukZGaaSm"};
        A0D = (int) (AbstractC2388px.A02 * 15.0f);
        A0E = (int) (AbstractC2388px.A02 * 10.0f);
        A0F = (int) (AbstractC2388px.A02 * 44.0f);
    }

    public C2507rt(C0952Hc r7, int r8, boolean r9) {
        super(r7);
        this.A01 = false;
        this.A02 = false;
        this.A04 = "";
        this.A0A = r7;
        this.A05 = r9;
        this.A07 = new ImageView(r7);
        this.A07.setPadding(A0E, A0E, A0E, A0E);
        this.A0B = new C2650uD(r7, this.A05);
        this.A0B.setProgress(0.0f);
        this.A0B.setPadding(A0E, A0E, A0E, A0E);
        this.A09 = new TextView(r7);
        setOrientation(0);
        this.A08 = new LinearLayout(r7);
        this.A00 = r8;
        A01();
    }

    private void A00() {
        if (this.A06 == true) goto L5;
        return;
    L5:
        this.A09.setText("");
        this.A09.setVisibility(8);
        this.A06 = false;
    }

    private void A01() {
        setToolbarActionMode(this.A00);
        ViewGroup.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        setGravity(17);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(A0F, A0F);
        AbstractC2428qc.A0b(this.A09, true, 16);
        this.A09.setTextColor(-1);
        this.A09.setVisibility(8);
        this.A08.addView(this.A07, r6);
        this.A08.addView(this.A0B, r6);
        addView(this.A08, r5);
        LinearLayout.LayoutParams actionTextLayoutParams = new LinearLayout.LayoutParams(-2, -2);
        actionTextLayoutParams.gravity = 17;
        addView(this.A09, actionTextLayoutParams);
    }

    private void A02() {
        if (TextUtils.isEmpty(this.A04) == false) goto L5;
        return;
    L5:
        this.A09.setText(this.A04);
        this.A09.setVisibility(0);
        this.A06 = true;
    }

    private void A03() {
        int r3 = 0;
        if (this.A00 != 2) goto L5;
    L6:
        boolean r4 = true;
    L7:
        C2650uD r5 = this.A0B;
        if (r4 == false) goto L28;
        boolean isCountdownMode = this.A01;
        if (isCountdownMode == true) goto L13;
        boolean isCountdownMode2 = this.A02;
        if (isCountdownMode2 == true) goto L13;
        int r6 = 0;
    L14:
        r5.setVisibility(r6);
        if (this.A00 != 5) goto L25;
        r3 = 4;
    L17:
        boolean isCountdownMode3 = this.A02;
        if (isCountdownMode3 == false) goto L21;
        if (r3 != 0) goto L21;
        r3 = 8;
    L21:
        this.A07.setVisibility(r3);
        int actionIconVisibility = A0C[4].charAt(13);
        if (actionIconVisibility == 67) goto L31;
        A0C[5] = "hK85U6OgwPHC";
        return;
    L31:
        throw new RuntimeException();
    L25:
        if (r4 == false) goto L17;
        r3 = 8;
    L13:
        r6 = 4;
        goto L14
    L28:
        r6 = 8;
        goto L14
    L5:
        if (this.A00 == 6) goto L6;
        r4 = false;
        goto L7
    }

    public final void A04() {
        setVisibility(4);
    }

    public final void A05(float r3, int r4) {
        this.A0B.A04(r3, r4);
    }

    public final void A06(C1746fN r6, boolean r7, boolean r8) {
        int r4 = r6.A05(r7);
        this.A0B.A05(AbstractC1843gx.A02(r4, 77), r4, 110, true);
        this.A07.setColorFilter(r4);
        if (r8 == false) goto L6;
        TextView r3 = this.A09;
        int accentColor = AbstractC1843gx.A02(-1, 110);
        r3.setTextColor(accentColor);
        return;
    L6:
        this.A09.setTextColor(r4);
    }

    public final boolean A07() {
        return !this.A09.getText().toString().isEmpty();
    }

    public final boolean A08() {
        if (this.A00 != 2) goto L5;
    L8:
        return false;
    L5:
        if (this.A00 == 4) goto L8;
        return true;
    }

    private EnumC2439qn getNtdIcon() {
        switch(this.A03) {
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L9;
            case 7: goto L7;
            default: goto L5;
        };
    L5:
        return EnumC2439qn.A0w;
    L7:
        return EnumC2439qn.A0H;
    L9:
        return EnumC2439qn.A0G;
    L11:
        return EnumC2439qn.A0F;
    L13:
        return EnumC2439qn.A0n;
    }

    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener r3) {
        setOnClickListener(r3);
    }

    public void setInitialUnskippableSeconds(int r3) {
        if (r3 <= 0) goto L5;
        setToolbarActionMode(2);
        return;
    }

    public void setNTDStyle(int r3) {
        this.A03 = r3;
        if (this.A00 != 8) goto L6;
        this.A07.setImageBitmap(AbstractC2440qo.A01(getNtdIcon()));
        return;
    }

    public void setNTDText(String r3) {
        this.A04 = r3;
        if (this.A00 != 8) goto L6;
        A02();
        return;
    }

    public void setProgress(float r3) {
        this.A0B.setProgressWithAnimation(r3);
    }

    public void setProgressClickListener(View.OnClickListener r3) {
        this.A0B.setOnClickListener(r3);
    }

    public void setProgressImage(EnumC2439qn r3) {
        this.A0B.setImage(r3);
    }

    public void setProgressImmediate(float r3) {
        this.A0B.clearAnimation();
        this.A0B.setProgress(r3);
    }

    public void setProgressSpinnerInvisible(boolean r3) {
        this.A01 = r3;
        A03();
    }

    public void setSkipIconSuppressed(boolean r3) {
        this.A02 = r3;
        A03();
    }

    public void setToolbarActionMode(int r9) {
        this.A0A.A0F().AHL(r9);
        this.A00 = r9;
        A03();
        setVisibility(0);
        this.A07.setImageAlpha(255);
        this.A07.setPadding(A0E, A0E, A0E, A0E);
        if (r9 == 8) goto L5;
        A00();
    L5:
        switch(r9) {
            case 0: goto L26;
            case 1: goto L23;
            case 2: goto L6;
            case 3: goto L21;
            case 4: goto L20;
            case 5: goto L19;
            case 6: goto L18;
            case 7: goto L17;
            case 8: goto L14;
            default: goto L6;
        };
    L6:
        EnumC2439qn r7 = EnumC2439qn.A0a;
    L7:
        this.A07.setImageBitmap(AbstractC2440qo.A01(r7));
        if (r9 != 1) goto L11;
        AbstractC2428qc.A0H(1005, this.A07);
        setVisibility(0);
        return;
    L11:
        if (r9 != 8) goto L13;
        AbstractC2428qc.A0H(1009, this.A07);
        setVisibility(0);
        return;
    L13:
        AbstractC2428qc.A0H(1002, this.A07);
        return;
    L14:
        r7 = getNtdIcon();
        if (A0C[4].charAt(13) == 'C') goto L28;
        String[] r3 = A0C;
        r3[6] = "";
        r3[2] = "";
        A02();
        goto L7
    L28:
        throw new RuntimeException();
    L17:
        r7 = EnumC2439qn.A0a;
        this.A07.setImageAlpha(110);
        this.A07.setPadding(A0D, A0D, A0D, A0D);
        goto L7
    L18:
        r7 = EnumC2439qn.A0a;
        goto L7
    L19:
        r7 = EnumC2439qn.A0a;
        goto L7
    L20:
        r7 = EnumC2439qn.A0a;
        this.A07.setVisibility(8);
        setVisibility(8);
        goto L7
    L21:
        r7 = EnumC2439qn.A0r;
        goto L7
    L26:
        r7 = EnumC2439qn.A0a;
        goto L7
    L23:
        if (this.A05 == true) goto L25;
        r7 = EnumC2439qn.A18;
        goto L7
    L25:
        r7 = EnumC2439qn.A11;
        goto L7
    }

    public void setToolbarMessage(String r4) {
        this.A09.setText(r4);
        TextView r3 = this.A09;
        if (TextUtils.isEmpty(r4) == false) goto L7;
        int r5 = 8;
    L5:
        r3.setVisibility(r5);
        this.A06 = false;
        return;
    L7:
        r5 = 0;
        goto L5
    }

    public void setToolbarMessageEnabled(boolean r3) {
        TextView r4 = this.A09;
        if (r3 == false) goto L7;
        int r5 = 0;
    L5:
        r4.setVisibility(r5);
        return;
    L7:
        r5 = 4;
        goto L5
    }
}
