package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1026Kb {
    public static String[] A02;
    public boolean A00;
    public final SparseBooleanArray A01;

    static {
        A02 = new String[]{"5FV08b95yLvtZwZrNxGpn8iKRE", "GXQcNhF1paiKbMyxV9", "Wo8eluhVPqVsTbP5KKxt", "wjBjQ78OlGhMWfzsjfzFWV8qQjT", "YpT7RYUrHnZfByTATm5ldFxQvD9tLwOd", "HeJj8ROU5xVgtZb2mGvRb", "dbFS2unVwrrJA2FQ7HsqBfbhqAqEC2Oq", "EEG8Nl4mUCP5n3Hlp7DD9mLhAb1vjNJk"};
    }

    public C1026Kb() {
        this.A01 = new SparseBooleanArray();
    }

    public final C1026Kb A00(int r3) {
        AbstractC1062Ln.A08(!this.A00);
        this.A01.append(r3, true);
        return this;
    }

    public final C1026Kb A01(int r5, boolean r6) {
        if (r6 == false) goto L9;
        C1026Kb r3 = A00(r5);
        if (A02[2].length() != 20) goto L6;
        A02[4] = "T7xmkUdaLIne0yF5owMg3GCob8tJwFRt";
        return r3;
    L6:
        throw new RuntimeException();
    L9:
        return this;
    }

    public final C1026Kb A02(C1027Kc r3) {
        int r4 = 0;
    L3:
        int i3 = r3.A00();
        if (r4 >= i3) goto L6;
        int i4 = r3.A01(r4);
        A00(i4);
        r4 = r4 + 1;
        goto L3
    L6:
        return this;
    }

    public final C1026Kb A03(int... r4) {
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        A00(r4[r5]);
        r5 = r5 + 1;
        goto L3
    L5:
        return this;
    }

    public final C1027Kc A04() {
        AbstractC1062Ln.A08(!this.A00);
        this.A00 = true;
        return new C1027Kc(this.A01, null);
    }
}
