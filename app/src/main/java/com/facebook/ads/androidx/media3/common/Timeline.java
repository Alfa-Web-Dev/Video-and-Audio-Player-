package com.facebook.ads.androidx.media3.common;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.facebook.ads.redexgen.X.AbstractBinderC1016Jr;
import com.facebook.ads.redexgen.X.AbstractC07539k;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.AbstractC1067Ls;
import com.facebook.ads.redexgen.X.C06334d;
import com.facebook.ads.redexgen.X.C9J;
import com.facebook.ads.redexgen.X.C9K;
import com.facebook.ads.redexgen.X.InterfaceC1017Js;
import com.facebook.ads.redexgen.X.InterfaceC1018Jt;
import com.facebook.ads.redexgen.X.N1;
import com.facebook.ads.redexgen.X.U4;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.U9;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class Timeline implements InterfaceC1018Jt {
    public static String[] A00;
    public static final InterfaceC1017Js<Timeline> A01 = null;
    public static final Timeline A02 = null;
    public static final String A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;

    public static /* synthetic */ Timeline A03(Bundle r3) {
        return A02(r3);
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A0A(Object r3);

    public abstract U7 A0I(int r3, U7 r4, boolean r5);

    public abstract U4 A0L(int r3, U4 r4, long r5);

    public abstract Object A0M(int r3);

    static {
        A00 = new String[]{"iXz9IdViaxesDvssZDMrU2", "902jBKsSGCUy3GN03syyWTT3P53HwN8i", "cpamzQxdPpEvHFLmNkiAWbWRCL8TRkXJ", "Q95qgWchppvAnnzyy7qtE", "ojHuVzavOvlzwT6yHvUIJXrejcAKIS2c", "owXJpSDSE9XS1nP6QheBZ461E5xkAMaW", "5XYUbYlnz0mvHoIalWBa3KrJNUzF58ks", "KAfJIHYhk4n7AndF2A7YvQ2XejzsQ4OX"};
        A02 = new C9K();
        A05 = N1.A0h(0);
        A03 = N1.A0h(1);
        A04 = N1.A0h(2);
        A01 = new U9();
    }

    public Timeline() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Period> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Window> */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.facebook.ads.redexgen.X.9J] */
    public static C9J A02(Bundle r4) {
        final AbstractC07539k r3 = A04(U4.A0J, AbstractC1067Ls.A00(r4, A05));
        final AbstractC07539k r5 = A04(U7.A08, AbstractC1067Ls.A00(r4, A03));
        final int[] r6 = r4.getIntArray(A04);
        if (r6 != null) goto L6;
        r6 = A05(r3.size());
    L6:
        return new C9J(r3, r5, r6);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4d != com.google.common.collect.ImmutableList$Builder<T extends com.facebook.ads.redexgen.X.Jt> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Js != com.facebook.ads.androidx.media3.common.Bundleable$Creator<T extends com.facebook.ads.redexgen.X.Jt> */
    public static <T extends InterfaceC1018Jt> AbstractC07539k<T> A04(InterfaceC1017Js<T> r4, IBinder r5) {
        if (r5 == null) goto L4;
        C06334d r3 = new C06334d();
        AbstractC07539k<Bundle> r6 = AbstractBinderC1016Jr.A00(r5);
        int r7 = 0;
    L7:
        if (r7 >= r6.size()) goto L10;
        r3.A04(r4.A7F(r6.get(r7)));
        r7 = r7 + 1;
        goto L7
    L10:
        return r3.A05();
    L4:
        return AbstractC07539k.A03();
    }

    public static int[] A05(int r3) {
        int[] r4 = new int[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = r5;
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public int A08(int r3, int r4, boolean r5) {
        switch(r4) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L6;
            default: goto L4;
        };
    L10:
        return r3;
    L4:
        throw new IllegalStateException();
    L6:
        if (r3 != A0C(r5)) goto L16;
        return A0B(r5);
    L16:
        return r3 + 1;
    L12:
        if (r3 != A0C(r5)) goto L17;
        return -1;
    L17:
        return r3 + 1;
    }

    public final int A09(int r3, U7 r4, U4 r5, int r6, boolean r7) {
        int r8 = A0H(r3, r4).A00;
        int windowIndex = A0K(r8, r5).A01;
        if (windowIndex != r3) goto L9;
        int nextWindowIndex = A08(r8, r6, r7);
        if (nextWindowIndex != (-1)) goto L7;
        return -1;
    L7:
        int windowIndex2 = A0K(nextWindowIndex, r5).A00;
        return windowIndex2;
    L9:
        int windowIndex3 = r3 + 1;
        return windowIndex3;
    }

    public int A0B(boolean r3) {
        if (A0N() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    public int A0C(boolean r3) {
        if (A0N() == false) goto L7;
        return -1;
    L7:
        return A07() - 1;
    }

    @Deprecated
    public final Pair<Object, Long> A0D(U4 r3, U7 r4, int r5, long r6) {
        return A0E(r3, r4, r5, r6);
    }

    public final Pair<Object, Long> A0E(U4 r9, U7 r10, int r11, long r12) {
        return (Pair) AbstractC1062Ln.A01(A0G(r9, r10, r11, r12, 0));
    }

    @Deprecated
    public final Pair<Object, Long> A0F(U4 r3, U7 r4, int r5, long r6, long r7) {
        return A0G(r3, r4, r5, r6, r7);
    }

    public final Pair<Object, Long> A0G(U4 r7, U7 r8, int r9, long r10, long r12) {
        AbstractC1062Ln.A00(r9, 0, A07());
        A0L(r9, r7, r12);
        if (r10 != (-9223372036854775807L)) goto L12;
        r10 = r7.A05();
        if (r10 != (-9223372036854775807L)) goto L12;
        if (A00[0].length() != 22) goto L9;
        A00[3] = "r7iFKwGABjGBgt08xi8xh";
        return null;
    L9:
        throw new RuntimeException();
    L12:
        int r3 = r7.A00;
        A0H(r3, r8);
    L14:
        if (r3 >= r7.A01) goto L20;
        if (r8.A02 == r10) goto L20;
        if (A0H(r3 + 1, r8).A02 > r10) goto L20;
        r3 = r3 + 1;
    L20:
        A0I(r3, r8, true);
        long r11 = r10 - r8.A02;
        if (r8.A01 == (-9223372036854775807L)) goto L23;
        r11 = Math.min(r11, r8.A01 - 1);
    L23:
        long r4 = Math.max(0, r11);
        Object r5 = r8.A04;
        if (A00[0].length() != 22) goto L26;
        String[] r6 = A00;
        r6[2] = "cpwMXKROxgxWbDhlucA1RyCwbmQORN5S";
        r6[4] = "qnIho8OZsEdG5rtbX5zMjqcNhamTc68f";
        return Pair.create(AbstractC1062Ln.A01(r5), Long.valueOf(r4));
    L26:
        throw new RuntimeException();
    }

    public final U7 A0H(int r3, U7 r4) {
        return A0I(r3, r4, false);
    }

    public U7 A0J(Object r3, U7 r4) {
        return A0I(A0A(r3), r4, true);
    }

    public final U4 A0K(int r3, U4 r4) {
        return A0L(r3, r4, 0);
    }

    public final boolean A0N() {
        if (A07() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0O(int r3, U7 r4, U4 r5, int r6, boolean r7) {
        if (A09(r3, r4, r5, r6, r7) != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r10) {
        if (this != r10) goto L6;
        return true;
    L6:
        if ((r10 instanceof Timeline) == true) goto L8;
        return false;
    L8:
        Timeline r11 = (Timeline) r10;
        if (r11.A07() == A07()) goto L11;
    L12:
        return false;
    L11:
        if (r11.A06() != A06()) goto L12;
        U4 r8 = new U4();
        U7 otherPeriod = new U7();
        U4 r7 = new U4();
        U7 r3 = new U7();
        int r4 = 0;
    L15:
        if (r4 >= A07()) goto L20;
        if (A0K(r4, r8).equals(r11.A0K(r4, r7)) == false) goto L18;
        r4 = r4 + 1;
        goto L15
    L18:
        return false;
    L20:
        int r5 = 0;
    L22:
        if (r5 >= A06()) goto L27;
        if (A0I(r5, otherPeriod, true).equals(r11.A0I(r5, r3, true)) == false) goto L25;
        r5 = r5 + 1;
        goto L22
    L25:
        return false;
    L27:
        int r6 = A0B(true);
        if (r6 == r11.A0B(true)) goto L30;
        return false;
    L30:
        int r9 = A0C(true);
        if (r9 == r11.A0C(true)) goto L33;
        return false;
    L33:
        if (r6 == r9) goto L38;
        int r12 = A08(r6, 0, true);
        if (r12 != r11.A08(r6, 0, true)) goto L36;
        r6 = r12;
        goto L33
    L36:
        return false;
    L38:
        return true;
    }

    public final int hashCode() {
        U4 r3 = new U4();
        U7 r4 = new U7();
        int result = 7 * 31;
        int i3 = result + A07();
        int r5 = 0;
    L4:
        if (r5 >= A07()) goto L6;
        U4 window = A0K(r5, r3);
        i3 = (i3 * 31) + window.hashCode();
        r5 = r5 + 1;
        goto L4
    L6:
        int result2 = i3 * 31;
        int i4 = result2 + A06();
        int r6 = 0;
    L8:
        if (r6 >= A06()) goto L10;
        i4 = (i4 * 31) + A0I(r6, r4, true).hashCode();
        r6 = r6 + 1;
        goto L8
    L10:
        int r7 = A0B(true);
    L12:
        if (r7 == (-1)) goto L14;
        int windowIndex = i4 * 31;
        i4 = windowIndex + r7;
        r7 = A08(r7, 0, true);
        goto L12
    L14:
        return i4;
    }
}
