package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1918iC {
    public static byte[] A00;
    public static final C1918iC A01 = null;

    static {
        A01();
        A01 = new C1918iC();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-34, -22, -23, -17, -32, -13, -17};
    }

    public C1918iC() {
    }

    public final ImageView A02(C0952Hc r5) {
        C1g.A09(r5, A00(0, 7, 109));
        int screenWidth = Math.min(r5.getResources().getDisplayMetrics().widthPixels, r5.getResources().getDisplayMetrics().heightPixels);
        int r3 = (int) (screenWidth * 0.2f);
        int height = (int) (r3 * 1.25f);
        ImageView r4 = new ImageView(r5);
        r4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r4.setLayoutParams(new C1963ix(r3, height));
        return r4;
    }
}
