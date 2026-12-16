package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1946ig {
    public static byte[] A03;
    public int A00;
    public final Rect A01;
    public final AbstractC1962iw A02;

    static {
        A04();
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 54);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A03 = new byte[]{84, 83, 75, 92, 81, 84, 89, 29, 82, 79, 84, 88, 83, 73, 92, 73, 84, 82, 83};
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A08();

    public abstract int A09();

    public abstract int A0A();

    public abstract int A0B();

    public abstract int A0C();

    public abstract int A0D(View r3);

    public abstract int A0E(View r3);

    public abstract int A0F(View r3);

    public abstract int A0G(View r3);

    public abstract int A0H(View r3);

    public abstract int A0I(View r3);

    public abstract void A0K(int r3);

    public AbstractC1946ig(AbstractC1962iw r3) {
        this.A00 = Integer.MIN_VALUE;
        this.A01 = new Rect();
        this.A02 = r3;
    }

    public /* synthetic */ AbstractC1946ig(AbstractC1962iw r3, C0995It r4) {
        this(r3);
    }

    public static C0995It A00(AbstractC1962iw r3) {
        return new C0995It(r3);
    }

    public static C0994Is A01(AbstractC1962iw r3) {
        return new C0994Is(r3);
    }

    public static AbstractC1946ig A02(AbstractC1962iw r3, int r4) {
        switch(r4) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException(A03(0, 19, 11));
    L6:
        return A01(r3);
    L8:
        return A00(r3);
    }

    public final int A05() {
        if (Integer.MIN_VALUE != this.A00) goto L7;
        return 0;
    L7:
        return A0C() - this.A00;
    }

    public final void A0J() {
        this.A00 = A0C();
    }
}
