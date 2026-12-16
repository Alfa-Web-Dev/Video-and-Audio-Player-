package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.AbstractC1980jE;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1950ik<VH extends AbstractC1980jE> {
    public static byte[] A02;
    public static String[] A03;
    public boolean A00;
    public final C1951il A01;

    public static String A08(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[2].charAt(21) != '7') goto L6;
        String[] r9 = A03;
        r9[1] = "WHsKZN6zyncpMK6d";
        r9[4] = "wlW4";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 32);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A09() {
        A02 = new byte[]{-48, -44, -98, -63, -16, -29, -33, -14, -29, -44, -25, -29, -11, -54, -50, -104, -57, -26, -70, -31, -26, -36, -50, -31, -35, -17};
    }

    public abstract int A0B();

    public abstract VH A0F(ViewGroup r3, int r4);

    public abstract void A0M(VH r3, int r4);

    static {
        A03 = new String[]{"W324oDAhe3QD27ZyNAxx1dE4409WhTwA", "Ikg10MzvREcGgl38", "tAS262iMJzRr57vvpxPoG7SYxewns3xN", "rCt", "3uu7", "cbDGC8uMMSmc1mSYy17nilWnTwttZfvA", "2T", "U5f6pdP97"};
        A09();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public AbstractC1950ik() {
        this.A01 = new C1951il();
        this.A00 = false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    private final void A0A(VH holder, int r3, List<Object> payloads) {
        A0M(holder, r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public int A0C(int r3) {
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final long A0D(int r3) {
        return -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final VH A0E(ViewGroup r4, int r5) {
        AbstractC1844gy.A01(A08(0, 13, 94));
        VH r3 = (VH) A0F(r4, r5);
        r3.A00 = r5;
        AbstractC1844gy.A00();
        return r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final void A0G() {
        this.A01.A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final void A0H(int r3) {
        this.A01.A01(r3, 1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final void A0I(AbstractC1952im r3) {
        this.A01.registerObserver(r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final void A0J(AbstractC1952im r3) {
        this.A01.unregisterObserver(r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public void A0K(VH holder) {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final void A0L(VH r6, int r7) {
        r6.A03 = r7;
        if (A0O() == false) goto L7;
        long r3 = A0D(r7);
        String[] r4 = A03;
        String r5 = r4[7];
        String r8 = r4[6];
        if (r5.length() == r8.length()) goto L13;
        String[] r9 = A03;
        r9[7] = "OgtetI94x";
        r9[6] = "QU";
        r6.A05 = r3;
    L13:
        throw new RuntimeException();
    L7:
        r6.A0f(1, 519);
        AbstractC1844gy.A01(A08(13, 13, 88));
        A0A(r6, r7, r6.A0W());
        r6.A0Y();
        ViewGroup.LayoutParams r10 = r6.A0H.getLayoutParams();
        if ((r10 instanceof C1963ix) == false) goto L10;
        ((C1963ix) r10).A01 = true;
    L10:
        AbstractC1844gy.A00();
        String[] r11 = A03;
        String r12 = r11[5];
        String r13 = r11[0];
        if (r12.charAt(31) != r13.charAt(31)) goto L13;
        String[] r14 = A03;
        r14[7] = "GQKIQ0ZEK";
        r14[6] = "Zf";
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public void A0N(C7N r3) {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final boolean A0O() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ik != com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$Adapter<VH extends com.facebook.ads.redexgen.X.jE> */
    public final boolean A0P(VH holder) {
        return false;
    }
}
