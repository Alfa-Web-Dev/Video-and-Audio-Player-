package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1638db extends LinearLayout {
    public static byte[] A00;
    public static final C1639dc A01 = null;
    public static final int A02 = 0;
    public static final int A03 = 0;
    public static final int A04 = 0;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 65);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{9, 21, 20, 26, 11, 30, 26, -71, -68, -59, -58, -57, -90, -72, -70, -64, -72, -63, -57, 16, 2, 0, 12, 11, 1, -16, 2, 4, 10, 2, 11, 17};
    }

    static {
        A04();
        A01 = new C1639dc(null);
        A04 = AbstractC2386pv.A0K;
        A03 = AbstractC1843gx.A02(-1, 128);
        A02 = AbstractC1843gx.A02(-1, 17);
    }

    public C1638db(C0952Hc r5, View r6, View r7) {
        C1g.A09(r5, A03(0, 7, 101));
        C1g.A09(r6, A03(7, 12, 18));
        C1g.A09(r7, A03(19, 13, 92));
        super(r5);
        setOrientation(0);
        C1639dc.A03(A01, r6);
        C1639dc.A03(A01, r7);
        LinearLayout.LayoutParams firstParams = new LinearLayout.LayoutParams(0, -1, 75.0f);
        firstParams.rightMargin = A04;
        addView(r6, firstParams);
        LinearLayout.LayoutParams secondParams = new LinearLayout.LayoutParams(0, -1, 25.0f);
        addView(r7, secondParams);
    }

    public static final /* synthetic */ int A00() {
        return A02;
    }

    @JvmStatic
    public static final C1638db A01(C0952Hc r3, C0780Al r4, int r5) {
        return A01.A04(r3, r4, r5);
    }

    @JvmStatic
    public static final C1638db A02(C0952Hc r3, C0780Al r4, int r5, int r6, int r7) {
        return A01.A05(r3, r4, r5, r6, r7);
    }
}
