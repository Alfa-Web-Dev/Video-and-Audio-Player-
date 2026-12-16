package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2660uN extends FrameLayout {
    public static String[] A08;
    public AbstractC2454r2 A00;
    public C2484rW A01;
    public final AbstractC1043Ks A02;
    public final C0952Hc A03;
    public final InterfaceC2461r9 A04;
    public final InterfaceC2659uM A05;
    public final C0798Bd A06;
    public final List<View> A07;

    static {
        A08 = new String[]{"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};
    }

    public C2660uN(C0952Hc r5, AbstractC2454r2 r6, AbstractC1043Ks r7, C0798Bd r8, InterfaceC2461r9 r9, InterfaceC2659uM r10, View... r11) {
        super(r5);
        this.A07 = new ArrayList();
        this.A03 = r5;
        this.A00 = r6;
        this.A02 = r7;
        int r3 = r11.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        View r12 = r11[r4];
        if (r12 == null) goto L7;
        this.A07.add(r12);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        this.A04 = r9;
        this.A06 = r8;
        this.A05 = r10;
        A04();
    }

    public C2660uN(C2690ur r8, AbstractC1043Ks r9, C0798Bd r10, C0780Al r11, AbstractC2626to r12, InterfaceC2461r9 r13, InterfaceC2659uM r14) {
        this(r8, r9, r10, r13, r14, new View[]{r11, r12});
    }

    public C2660uN(C2690ur r9, AbstractC1043Ks r10, C0798Bd r11, InterfaceC2461r9 r12, InterfaceC2659uM r13, View... r14) {
        this(r9.A06(), r9.A0B(), r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ AbstractC2454r2 A00(C2660uN r3) {
        return r3.A00;
    }

    public static /* synthetic */ InterfaceC2659uM A01(C2660uN r3) {
        return r3.A05;
    }

    public static /* synthetic */ C0798Bd A02(C2660uN r3) {
        return r3.A06;
    }

    public static /* synthetic */ List A03(C2660uN r3) {
        return r3.A07;
    }

    private void A04() {
        RewardData r3 = this.A02.A1R();
        if (r3 != null) goto L7;
        String r5 = this.A02.A34().A05();
    L5:
        this.A01 = new C2484rW(this.A03, -1, ViewCompat.MEASURED_STATE_MASK, r5, null, this.A02.A34().A04(), this.A02.A34().A03(), AbstractC2440qo.A01(EnumC2439qn.A14));
        this.A01.A02.setOnClickListener(new ViewOnClickListenerC2657uK(this));
        this.A01.A01.setOnClickListener(new ViewOnClickListenerC2658uL(this));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A01, layoutParams);
        return;
    L7:
        r5 = this.A02.A34().A06(r3.getCurrency(), r3.getQuantity());
        goto L5
    }

    private void A05() {
        if (this.A06 == null) goto L5;
        this.A06.A0e(EnumC1666e4.A08);
    L5:
        this.A05.ADp();
        if (this.A02.A32().A0W() == true) goto L9;
        this.A02.A3A(this.A04);
        return;
    }

    public static /* synthetic */ void A06(C2660uN r3) {
        r3.A05();
    }

    public final void A07(ViewGroup r6) {
        if (this.A06 != null) goto L5;
    L7:
        AbstractC2454r2 r4 = this.A00;
        String[] r3 = A08;
        String r5 = r3[7];
        String r7 = r3[1];
        if (r5.length() != r7.length()) goto L10;
        A08[0] = "vGH3jzSu";
        if (r4 == null) goto L14;
        AbstractC2428qc.A0I(this.A00);
    L14:
        Iterator<View> r8 = this.A07.iterator();
    L16:
        if (r8.hasNext() == false) goto L18;
        View r9 = r8.next();
        r9.clearAnimation();
        AbstractC2428qc.A0P(r9, 4);
        goto L16
    L18:
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        r6.addView(this, layoutParams);
        this.A05.AFs();
        return;
    L10:
        throw new RuntimeException();
    L5:
        if (this.A06.A0p() == true) goto L7;
        this.A06.A0k(false, false, 11);
        AbstractC2428qc.A0P(this.A06, 4);
        goto L7
    }
}
