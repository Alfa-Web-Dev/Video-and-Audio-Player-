package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1864hJ {
    public static String[] A05;
    public ViewParent A00;
    public ViewParent A01;
    public boolean A02;
    public int[] A03;
    public final View A04;

    static {
        A05 = new String[]{"efs8eZdEWHsCfUb6qOzicmMnQm4SneBY", "GPD1kjm6fR3i7blABsL8PkfqVt5tQ0ec", "1ZMAOqgxiysbgCK2QhJ8YR6mzQdOOVTU", "tADzoHnDRwqyF4JfOWpRm", "", "2dCxtsKJi8key4A0", "YZUwpVg0T4azRRaUQd2X9mlkfrI9cQeh", "C6BrW2LKkOXM7XSn"};
    }

    public C1864hJ(View r3) {
        this.A04 = r3;
    }

    private ViewParent A00(int r3) {
        switch(r3) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return this.A00;
    L8:
        return this.A01;
    }

    private void A01(int r3, ViewParent r4) {
        switch(r3) {
            case 0: goto L5;
            case 1: goto L4;
            default: goto L3;
        };
    L3:
        return;
    L4:
        this.A00 = r4;
        return;
    L5:
        this.A01 = r4;
    }

    public final void A02() {
        A03(0);
    }

    public final void A03(int r3) {
        ViewParent r4 = A00(r3);
        if (r4 == null) goto L6;
        AbstractC1897hr.A02(r4, this.A04, r3);
        A01(r3, null);
        return;
    }

    public final void A04(boolean r3) {
        if (this.A02 == false) goto L5;
        AbstractC1882hb.A08(this.A04);
    L5:
        this.A02 = r3;
    }

    public final boolean A05() {
        return A09(0);
    }

    public final boolean A06() {
        return this.A02;
    }

    public final boolean A07(float r3, float r4) {
        if (A06() == false) goto L8;
        ViewParent r5 = A00(0);
        if (r5 == null) goto L8;
        return AbstractC1897hr.A06(r5, this.A04, r3, r4);
    L8:
        return false;
    }

    public final boolean A08(float r3, float r4, boolean r5) {
        if (A06() == false) goto L8;
        ViewParent r6 = A00(0);
        if (r6 == null) goto L8;
        return AbstractC1897hr.A07(r6, this.A04, r3, r4, r5);
    L8:
        return false;
    }

    public final boolean A09(int r3) {
        if (A00(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0A(int r3) {
        return A0B(r3, 0);
    }

    public final boolean A0B(int r6, int r7) {
        if (A09(r7) == false) goto L6;
        return true;
    L6:
        if (A06() == false) goto L21;
        ViewParent r3 = this.A04.getParent();
        if (A05[0].charAt(13) == 't') goto L20;
        String[] r4 = A05;
        r4[6] = "WHooJguTbRSPJrOooyt3LEnarcCTCzBe";
        r4[1] = "8Bjeqw0rr3DdKBFvYwfvH0FxnGa8049d";
        View r5 = this.A04;
    L10:
        if (r3 == null) goto L27;
        if (AbstractC1897hr.A08(r3, r5, this.A04, r6, r7) == true) goto L13;
        if ((r3 instanceof View) == false) goto L18;
        r5 = (View) r3;
    L18:
        r3 = r3.getParent();
        goto L10
    L13:
        A01(r7, r3);
        AbstractC1897hr.A05(r3, r5, this.A04, r6, r7);
        return true;
    L27:
        return false;
    L20:
        throw new RuntimeException();
    L21:
        return false;
    }

    public final boolean A0C(int r8, int r9, int r10, int r11, int[] r12) {
        return A0D(r8, r9, r10, r11, r12, 0);
    }

    public final boolean A0D(int r15, int r16, int r17, int r18, int[] r19, int startX) {
        if (A06() == false) goto L21;
        ViewParent r7 = A00(startX);
        if (r7 != null) goto L8;
        return false;
    L8:
        if (r15 != 0) goto L12;
        if (r16 != 0) goto L12;
        if (r17 != 0) goto L12;
        if (r18 != 0) goto L12;
        if (r19 == null) goto L21;
        r19[0] = 0;
        r19[1] = 0;
    L12:
        int r3 = 0;
        int r4 = 0;
        if (r19 == null) goto L15;
        this.A04.getLocationInWindow(r19);
        r3 = r19[0];
        r4 = r19[1];
    L15:
        AbstractC1897hr.A03(r7, this.A04, r15, r16, r17, r18, startX);
        if (r19 == null) goto L18;
        this.A04.getLocationInWindow(r19);
        r19[0] = r19[0] - r3;
        r19[1] = r19[1] - r4;
    L18:
        return true;
    L21:
        return false;
    }

    public final boolean A0E(int r7, int r8, int[] r9, int[] r10) {
        return A0F(r7, r8, r9, r10, 0);
    }

    public final boolean A0F(int startX, int startY, int[] r19, int[] r20, int r21) {
        int[] consumed = r19;
        if (A06() == false) goto L38;
        ViewParent parent = A00(r21);
        if (parent != null) goto L8;
        return false;
    L8:
        if (startX != 0) goto L10;
        if (startY != 0) goto L10;
        if (r20 == null) goto L38;
        r20[0] = 0;
        r20[1] = 0;
    L10:
        int r7 = 0;
        int r6 = 0;
        if (A05[3].length() == 9) goto L35;
        A05[0] = "3VbjZKhXDsexEmt2meqPVZABMNEQkFPW";
        if (r20 == null) goto L15;
        this.A04.getLocationInWindow(r20);
        r7 = r20[0];
        r6 = r20[1];
    L15:
        if (consumed != null) goto L22;
        int[] r5 = this.A03;
        String[] r3 = A05;
        String r4 = r3[5];
        String r8 = r3[7];
        if (r4.length() == r8.length()) goto L31;
        A05[4] = "";
        if (r5 != null) goto L21;
    L20:
        this.A03 = new int[2];
    L21:
        consumed = this.A03;
        goto L22
    L31:
        String[] r9 = A05;
        r9[5] = "gHL5QaZEq3qu3ZW6";
        r9[7] = "on2hgQBHubksAtN0";
        if (r5 != null) goto L21;
    L22:
        consumed[0] = 0;
        consumed[1] = 0;
        AbstractC1897hr.A04(parent, this.A04, startX, startY, consumed, r21);
        if (r20 == null) goto L26;
        this.A04.getLocationInWindow(r20);
        r20[0] = r20[0] - r7;
        r20[1] = r20[1] - r6;
    L26:
        if (consumed[0] == 0) goto L28;
    L29:
        return true;
    L28:
        if (consumed[1] != 0) goto L29;
        return false;
    L35:
        throw new RuntimeException();
    L38:
        return false;
    }
}
