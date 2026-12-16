package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class CX extends AbstractC1980jE implements InterfaceC2468rG {
    public C1752fT A00;
    public AbstractC1528bp A01;
    public C1518bf A02;
    public C1518bf A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C0952Hc A06;
    public final C06896h A07;

    public CX(C06896h r3, SparseBooleanArray r4, C1518bf r5, int r6, C0952Hc r7, C1752fT r8) {
        super(r3);
        this.A06 = r7;
        this.A07 = r3;
        this.A05 = r4;
        this.A02 = r5;
        this.A04 = r6;
        this.A00 = r8;
    }

    public static /* synthetic */ SparseBooleanArray A00(CX r3) {
        return r3.A05;
    }

    public static /* synthetic */ C1752fT A01(CX r3) {
        return r3.A00;
    }

    public static /* synthetic */ C0952Hc A02(CX r3) {
        return r3.A06;
    }

    public static /* synthetic */ C1518bf A03(CX r3) {
        return r3.A02;
    }

    public static /* synthetic */ C1518bf A04(CX r3) {
        return r3.A03;
    }

    private void A05(InterfaceC2226nG r10, C2419qT r11, String r12, C2282oC r13) {
        if (this.A05.get(r13.A02()) == false) goto L6;
        return;
    L6:
        if (this.A03 == null) goto L8;
        this.A03.A0V();
        this.A03 = null;
    L8:
        this.A01 = new CZ(this, r12, r13, r10, r13.A04(), r11);
        this.A03 = new C1518bf(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new CY(this, r13));
    }

    public final void A0w(C2282oC r7, InterfaceC2226nG r8, C2088kz r9, C2419qT r10, String r11, int r12, int r13, int r14) {
        int leftMargin = r7.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A07.setupNativeCtaExtension(r7);
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(r12, -2);
        if (leftMargin != 0) goto L14;
        int r4 = r14;
    L6:
        if (leftMargin < (this.A04 - 1)) goto L13;
    L7:
        r3.setMargins(r4, 0, r14, 0);
        String r5 = r7.A03().A0I().A08();
        String r6 = r7.A03().A0I().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(r6));
        if (this.A07.A1t() == false) goto L12;
        this.A07.setVideoPlaceholderUrl(r5);
        this.A07.setVideoUrl(r9.A0T(r6));
    L10:
        this.A07.setLayoutParams(r3);
        this.A07.setCTAInfo(r7.A03().A0K(), r7.A04());
        this.A07.A1u(r7.A04());
        A05(r8, r10, r11, r7);
        return;
    L12:
        this.A07.setImageUrl(r5);
        goto L10
    L13:
        r14 = r13;
        goto L7
    L14:
        r4 = r13;
        goto L6
    }

    public final void A0x(C1518bf r3) {
        this.A02 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2468rG
    public final void AKY() {
        this.A07.A1o();
    }
}
