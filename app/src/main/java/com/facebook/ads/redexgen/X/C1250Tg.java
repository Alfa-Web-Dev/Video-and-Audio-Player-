package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1250Tg implements InterfaceC1018Jt {
    public static final InterfaceC1017Js<C1250Tg> A05 = null;
    public static final String A06 = null;
    public static final String A07 = null;
    public static final String A08 = null;
    public static final String A09 = null;
    public final int A00;
    public final C1268Tz A01;
    public final boolean A02;
    public final int[] A03;
    public final boolean[] A04;

    static {
        A07 = N1.A0h(0);
        A09 = N1.A0h(1);
        A08 = N1.A0h(3);
        A06 = N1.A0h(4);
        A05 = new C1251Th();
    }

    public C1250Tg(C1268Tz r5, boolean r6, int[] r7, boolean[] r8) {
        this.A00 = r5.A01;
        boolean r3 = false;
        if (this.A00 == r7.length) goto L5;
    L14:
        boolean r4 = false;
    L7:
        AbstractC1062Ln.A07(r4);
        this.A01 = r5;
        if (r6 == true) goto L10;
    L12:
        this.A02 = r3;
        this.A03 = (int[]) r7.clone();
        this.A04 = (boolean[]) r8.clone();
        return;
    L10:
        if (this.A00 <= 1) goto L12;
        r3 = true;
        goto L12
    L5:
        if (this.A00 != r8.length) goto L14;
        r4 = true;
        goto L7
    }

    public static /* synthetic */ C1250Tg A00(Bundle r5) {
        C1268Tz r4 = (C1268Tz) C1268Tz.A07.A7F((Bundle) AbstractC1062Ln.A01(r5.getBundle(A07)));
        int[] r3 = (int[]) AbstractC1320We.A00(r5.getIntArray(A09), new int[r4.A01]);
        boolean[] selected = (boolean[]) AbstractC1320We.A00(r5.getBooleanArray(A08), new boolean[r4.A01]);
        return new C1250Tg(r4, r5.getBoolean(A06, false), r3, selected);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        C1250Tg r6 = (C1250Tg) r5;
        if (this.A02 == r6.A02) goto L13;
    L19:
        return false;
    L13:
        if (this.A01.equals(r6.A01) == false) goto L19;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L19;
        if (Arrays.equals(this.A04, r6.A04) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        return (((((this.A01.hashCode() * 31) + (this.A02 ? 1 : 0)) * 31) + Arrays.hashCode(this.A03)) * 31) + Arrays.hashCode(this.A04);
    }
}
