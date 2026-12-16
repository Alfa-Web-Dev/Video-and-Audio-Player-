package com.facebook.ads.redexgen.X;

import java.util.Random;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class PK {
    public static String[] A04;
    public int A00;
    public int A01;
    public int A02;
    public final /* synthetic */ PL A03;

    static {
        A04 = new String[]{"rSzGATQq9zIEFUUVThQPSzcmEMv11Cxa", "OkdCK7YlKBr2", "2", "PbNxRaAVN2m5FCVJ2ZtbrRkFjPkqUQRm", "Ct6YKmjYPQJl4gWHu8fvoakTJhqjJ", "gWFc9MD5L0j1", "2lgCW0AVmyxYeMIKJbSHI5pscQvQ", "UIexY4kdeWQVXGZhwd4fYdFuc0jrDrd8"};
    }

    public PK(PL r3, int r4, int r5, int r6) {
        this.A03 = r3;
        this.A00 = r4;
        this.A01 = r5;
        this.A02 = r6;
    }

    public final int A00() {
        Random r3 = new Random();
        if (r3.nextInt(this.A02) == 0) goto L5;
        return 0;
    L5:
        if (this.A01 <= 0) goto L7;
        int variation = r3.nextInt() % this.A01;
        int r4 = this.A00 + variation;
        int variation2 = A04[2].length();
        if (variation2 != 1) goto L11;
        A04[0] = "shBG05MPcUVHxXBNycj93aqzeyUahsh9";
        return r4;
    L11:
        throw new RuntimeException();
    L7:
        return this.A00;
    }
}
