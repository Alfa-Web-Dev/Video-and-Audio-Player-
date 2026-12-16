package com.facebook.ads.redexgen.X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ax, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0792Ax implements InterfaceC1657dv {
    public static String[] A0E;
    public int A00;
    public C0798Bd A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Handler A07;
    public final BL A08;
    public final BF A09;
    public final BD A0A;
    public final BA A0B;
    public final B4 A0C;
    public final List<InterfaceC1598cx> A0D;

    static {
        A0E = new String[]{"ua4Z1F3Vn1tdURaP0tTj5Z", "VlqKJtfjGqtNso0qX2A6lmnvOZsZ2xTE", "1pb0xsuTqC4ySw1JjiCpjHk6a0KK", "HW9a8amQa56v9usqS4J3KzzxMBRp7oUY", "lzg290ZQq0ECc78zj7A2Pt", "9JBQniCNh78hbF6UnJo6", "DIRAqcjzgSQz4x9q8OrEXdtc6Zce0V5V", "FPN1H6gS7aT4O5CCkRk249I"};
    }

    public C0792Ax(boolean r3, boolean r4) {
        this.A09 = new C5T(this);
        this.A08 = new C5S(this);
        this.A0A = new C5R(this);
        this.A0B = new C5Q(this);
        this.A0C = new C5P(this);
        this.A07 = new Handler();
        this.A0D = new ArrayList();
        this.A00 = 2000;
        this.A02 = false;
        this.A04 = r3;
        this.A03 = r4;
    }

    public static /* synthetic */ int A00(C0792Ax r3) {
        return r3.A00;
    }

    public static /* synthetic */ Handler A01(C0792Ax r3) {
        return r3.A07;
    }

    public static /* synthetic */ C0798Bd A02(C0792Ax r3) {
        return r3.A01;
    }

    private void A03() {
        this.A07.removeCallbacksAndMessages(null);
        Iterator<InterfaceC1598cx> r4 = this.A0D.iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A0E[2].length() != 28) goto L6;
        A0E[1] = "SzC94btdcN1119JNHgRanzsWdfoutew0";
        if (r3 == false) goto L10;
        r4.next().cancel();
        goto L3
    L10:
        return;
    L6:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A04(C0792Ax r3) {
        r3.A03();
    }

    public static /* synthetic */ void A05(C0792Ax r3, boolean r4, boolean r5) {
        r3.A06(r4, r5);
    }

    private void A06(boolean r6, boolean r7) {
        Iterator<InterfaceC1598cx> r4 = this.A0D.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        InterfaceC1598cx r3 = r4.next();
        if (A0E[2].length() != 28) goto L8;
        A0E[1] = "qWrr7wKcnD6M25Nm7U3j0NNRElcnIA4d";
        r3.A4b(r6, r7);
        goto L4
    L8:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A07(C0792Ax r3) {
        return r3.A05;
    }

    public static /* synthetic */ boolean A08(C0792Ax r3) {
        return r3.A02;
    }

    public static /* synthetic */ boolean A09(C0792Ax r3) {
        return r3.A03;
    }

    public static /* synthetic */ boolean A0A(C0792Ax r3) {
        return r3.A04;
    }

    public static /* synthetic */ boolean A0B(C0792Ax r3) {
        return r3.A06;
    }

    public static /* synthetic */ boolean A0C(C0792Ax r3, EnumC1602d1 r4) {
        return r3.A0G(r4);
    }

    public static /* synthetic */ boolean A0D(C0792Ax r3, boolean r4) {
        r3.A05 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A0E(C0792Ax r3, boolean r4) {
        r3.A02 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A0F(C0792Ax r3, boolean r4) {
        r3.A06 = r4;
        return r4;
    }

    private boolean A0G(EnumC1602d1 r3) {
        Iterator<InterfaceC1598cx> r4 = this.A0D.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (r4.next().A9o() == r3) goto L4;
        return false;
    L9:
        return true;
    }

    public final void A0H() {
        this.A0D.clear();
    }

    public final void A0I() {
        if (this.A04 == false) goto L6;
        this.A07.removeCallbacksAndMessages(null);
        this.A04 = false;
        return;
    }

    public final void A0J() {
        this.A06 = true;
        this.A05 = true;
        A06(false, false);
    }

    public final void A0K(int r3) {
        this.A00 = r3;
    }

    public final void A0L(InterfaceC1598cx r3) {
        this.A0D.add(r3);
    }

    public final boolean A0M() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1657dv
    public final void ABd(C0798Bd r5) {
        this.A01 = r5;
        r5.getEventBus().A03(new AbstractC2174mQ[]{this.A09, this.A0C, this.A0A, this.A0B, this.A08});
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1657dv
    public final void ALq(C0798Bd r5) {
        A03();
        this.A01 = null;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.getEventBus().A04(new AbstractC2174mQ[]{this.A08, this.A0C, this.A0A, this.A0B, this.A09});
    }
}
