package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2544sU extends LinearLayout {
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public final C1824ge A00;
    public final C0952Hc A01;
    public final InterfaceC2528sE A02;

    static {
        A03 = (int) (AbstractC2388px.A02 * 40.0f);
        A04 = (int) (AbstractC2388px.A02 * 20.0f);
        A05 = (int) (AbstractC2388px.A02 * 10.0f);
    }

    public C2544sU(C0952Hc r7, C1824ge r8, InterfaceC2528sE r9, EnumC2439qn r10) {
        this(r7, r8, r9, null, r10);
    }

    public C2544sU(C0952Hc r8, C1824ge r9, InterfaceC2528sE r10, String r11, EnumC2439qn r12) {
        super(r8);
        this.A01 = r8;
        this.A00 = r9;
        this.A02 = r10;
        setOrientation(1);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -2);
        if (TextUtils.isEmpty(r11) == true) goto L6;
        View headerView = A01(r11);
        headerView.setPadding(0, 0, 0, 0);
        View r3 = new View(getContext());
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
        AbstractC2428qc.A0O(r3, -10459280);
        addView(headerView, r4);
        addView(r3);
    L6:
        if (TextUtils.isEmpty(this.A00.A03()) == true) goto L8;
        View r5 = A00(r12, this.A00.A03());
        r5.setPadding(0, A05, 0, A05);
        addView(r5, r4);
    L8:
        C2550sa r6 = A03();
        r6.setPadding(0, A05, 0, 0);
        addView(r6, r4);
    }

    private View A00(EnumC2439qn r9, String r10) {
        ImageView r7 = new ImageView(getContext());
        r7.setColorFilter(-10459280);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(A04, A04);
        r6.gravity = 16;
        r7.setImageBitmap(AbstractC2440qo.A01(r9));
        TextView r5 = new TextView(getContext());
        AbstractC2428qc.A0b(r5, true, 14);
        r5.setTextColor(-10459280);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        r5.setText(r10);
        r5.setPadding(A05, 0, 0, 0);
        r5.setFocusable(true);
        LinearLayout r4 = new LinearLayout(getContext());
        r4.setOrientation(0);
        r4.addView(r7, r6);
        r4.addView(r5, r3);
        return r4;
    }

    private View A01(String r9) {
        ImageView r7 = new ImageView(getContext());
        r7.setColorFilter(-10459280);
        r7.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0L));
        r7.setPadding(0, A05, A05 * 2, A05);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(A03, A03);
        r7.setOnClickListener(new ViewOnClickListenerC2542sS(this));
        TextView r4 = new TextView(getContext());
        r4.setGravity(17);
        r4.setText(r9);
        AbstractC2428qc.A0b(r4, true, 16);
        r4.setTextColor(-14934495);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        r3.setMargins(0, 0, A03, 0);
        r3.gravity = 17;
        LinearLayout r5 = new LinearLayout(getContext());
        r5.setOrientation(0);
        r5.addView(r7, titleParams);
        r5.addView(r4, r3);
        return r5;
    }

    public static /* synthetic */ InterfaceC2528sE A02(C2544sU r3) {
        return r3.A02;
    }

    private C2550sa A03() {
        C2550sa r5 = new C2550sa(this.A01);
        Iterator<C1824ge> r4 = this.A00.A05().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C1824ge r3 = r4.next();
        C2530sG r6 = new C2530sG(this.A01);
        r6.setData(r3.A04(), null);
        r6.setOnClickListener(new ViewOnClickListenerC2543sT(this, r6, r3));
        r5.addView(r6);
        goto L4
    L6:
        return r5;
    }
}
