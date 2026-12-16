package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2M {
    public static byte[] A00;
    public static String[] A01;
    public static final C2M A02 = null;
    public static final Point A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{101, 127, 126, 77, 102, 101, 104, 107, 102, 88, 111, 105, 126, 79, 85, 84, 103, 76, 79, 66, 65, 76, 118, 73, 83, 73, 66, 76, 69, 114, 69, 67, 84, 4, 27, 23, 5, 6, 25, 21, 7, 0, 31, 2, 4, 34, 21, 19, 4};
    }

    static {
        A01 = new String[]{"TtNs1UbtruECXot", "tpaue", "s90Sw2xfipZOkULUf4YVkqTv1ri2JEFZ", "UW9U9pyLqubavRm8Co8t1ARkgbl4JN3Q", "Ubll", "jCd34Nuc8OSCD22", "PumDfveAcRoz4mAMU1oiRh2I021HXL7u", "7XnL499JY0auPeNFsvc8kwtFVWOKtFwM"};
        A01();
        A02 = new C2M();
        A03 = new Point();
    }

    public C2M() {
    }

    @JvmStatic
    public static final boolean A02(View r5, Rect r6, Rect r7, Rect r8) {
        C1g.A09(r5, A00(33, 4, 88));
        C1g.A09(r6, A00(13, 20, 10));
        C1g.A09(r7, A00(0, 13, 32));
        C1g.A09(r8, A00(37, 12, 90));
        if (r5.isShown() == true) goto L7;
        r6.setEmpty();
        r7.setEmpty();
        return false;
    L7:
        if (r5.getGlobalVisibleRect(r6, A03) == true) goto L11;
        r7.setEmpty();
        r6.setEmpty();
        return false;
    L11:
        if (r6.intersect(r8) == true) goto L18;
        r7.setEmpty();
        r6.setEmpty();
        if (A01[6].charAt(7) != 'A') goto L15;
        String[] r3 = A01;
        r3[2] = "uPGJEhgdW6Zw1Sj0lSecSmwhOYLW8VRR";
        r3[7] = "8DkF2pCK7gEKj1aPHzeGQpXB8g2QomLh";
        return false;
    L15:
        throw new RuntimeException();
    L18:
        r7.set(A03.x, A03.y, A03.x + r5.getWidth(), A03.y + r5.getHeight());
        return true;
    }
}
