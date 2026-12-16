package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class NQ extends IOException {
    public static final long serialVersionUID = 1;
    public final int A00;

    public NQ(int r3) {
        this.A00 = r3;
    }

    public NQ(String r3, int r4) {
        super(r3);
        this.A00 = r4;
    }

    public NQ(String r3, Throwable r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public NQ(Throwable r3, int r4) {
        super(r3);
        this.A00 = r4;
    }

    public static boolean A02(IOException r3) {
    L2:
        if (r2 == null) goto L10;
        if ((r2 instanceof NQ) == false) goto L9;
        if (((NQ) r2).A00 != 2008) goto L9;
        return true;
    L9:
        Throwable r4 = r4.getCause();
        goto L2
    L10:
        return false;
    }
}
