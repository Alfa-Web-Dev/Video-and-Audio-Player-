package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2661uO extends LinearLayout {
    public static String[] A05;
    public int A00;
    public List<GradientDrawable> A01;
    public final int A02;
    public final int A03;
    public final int A04;

    static {
        A05 = new String[]{"JiUd07qZ", "phaLMHqUBlp6P5RZzzm", "VtPMRXbuUkVLmtGCwM", "RgvNiIo52t", "FYi9K2JmgPw1hqWSXD3EPgcEPQmLRiB", "yPPKnDMDveXTdnfoUUkFxo3t2NtgVDwK", "Cr", "5lHXxybE2bQiDNmNKuHItJ8Sueck67l"};
    }

    public C2661uO(C0952Hc r9, C1746fN r10, int r11) {
        super(r9);
        this.A00 = -1;
        setOrientation(0);
        setGravity(17);
        float r3 = AbstractC2388px.A02;
        int r5 = (int) (8.0f * r3);
        this.A02 = (int) (1.0f * r3);
        this.A04 = r10.A05(false);
        this.A03 = AbstractC1843gx.A02(this.A04, 128);
        this.A01 = new ArrayList();
        int i3 = 0;
    L3:
        if (i3 >= r11) goto L5;
        GradientDrawable r4 = new GradientDrawable();
        r4.setShape(1);
        r4.setSize(r5, r5);
        r4.setStroke(this.A02, 0);
        ImageView r6 = new ImageView(r9);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.setMargins(0, 0, AbstractC2386pv.A0w, 0);
        r7.gravity = 17;
        r6.setLayoutParams(r7);
        r6.setImageDrawable(r4);
        this.A01.add(r4);
        addView(r6);
        i3 = i3 + 1;
        goto L3
    L5:
        A00(0);
    }

    public final void A00(int r6) {
        if (this.A00 != r6) goto L5;
        return;
    L5:
        this.A00 = r6;
        if (A05[2].length() == 22) goto L16;
        String[] r3 = A05;
        r3[4] = "BJqXxH8n0fuaHx3JVwGHjWVcPjmBGjI";
        r3[7] = "ZUGfW6Md7SIL60yz7Eq8Bq3LU56iFcm";
        int i3 = 0;
    L9:
        if (i3 >= this.A01.size()) goto L14;
        if (i3 != r6) goto L13;
        int r4 = this.A04;
        int r5 = this.A04;
    L12:
        GradientDrawable r7 = this.A01.get(i3);
        int bgColor = this.A02;
        r7.setStroke(bgColor, r5);
        this.A01.get(i3).setColor(r4);
        this.A01.get(i3).invalidateSelf();
        i3 = i3 + 1;
        goto L9
    L13:
        r4 = this.A03;
        r5 = 0;
        goto L12
    L14:
        return;
    L16:
        throw new RuntimeException();
    }
}
