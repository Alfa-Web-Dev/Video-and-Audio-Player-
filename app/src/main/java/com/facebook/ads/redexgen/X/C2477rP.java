package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2477rP extends RelativeLayout {
    public static byte[] A03;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public final ImageView A00;
    public final ImageView A01;
    public final C0952Hc A02;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_DECOMPRESSION_FAILURE_ALERT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{1, 20, 31, 30, 33, 35, -49, -16, 19};
    }

    static {
        A02();
        A05 = (int) (AbstractC2388px.A02 * 4.0f);
        A04 = (int) (AbstractC2388px.A02 * 6.0f);
    }

    public C2477rP(C0952Hc r5) {
        super(r5);
        this.A02 = r5;
        AbstractC2428qc.A0W(this, AbstractC2428qc.A06(855638016, A04));
        this.A01 = A00(EnumC2439qn.A0c);
        this.A00 = A00(EnumC2439qn.A07);
        this.A00.setContentDescription(A01(0, 9, 50));
        LinearLayout r3 = new LinearLayout(r5);
        r3.setOrientation(0);
        r3.addView(this.A01);
        r3.addView(this.A00);
        addView(r3, new RelativeLayout.LayoutParams(-1, -1));
        setClickable(true);
        setFocusable(true);
    }

    private ImageView A00(EnumC2439qn r5) {
        ImageView r3 = new ImageView(this.A02);
        r3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r3.setPadding(0, A05, 0, A05);
        r3.setImageBitmap(AbstractC2440qo.A01(r5));
        r3.setColorFilter(-1);
        LinearLayout.LayoutParams iconLayoutParams = new LinearLayout.LayoutParams(0, -1);
        iconLayoutParams.weight = 1.0f;
        r3.setLayoutParams(iconLayoutParams);
        return r3;
    }
}
