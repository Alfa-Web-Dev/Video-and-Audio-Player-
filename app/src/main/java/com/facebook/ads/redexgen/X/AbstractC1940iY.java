package com.facebook.ads.redexgen.X;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1940iY {
    public static String[] A02;
    public boolean A00;
    public final SparseIntArray A01;

    public abstract int A00(int r3);

    public abstract int A03(int r3, int r4);

    static {
        A02 = new String[]{"M2pAxjSu7nMTN0L52z1HG", "Oj7dpXKJt8u9HX8PkBOtmY8GWQq8xFei", "fgP7oxhrfnrw7tpdsz9PEkCU3DKohM9c", "DjoZ5nSLMro4cQksWAoUzCyFIvukX2fT", "BtbDnGPUUM0y8q2pMjg8OyegT54lLRbg", "YpmoZ2F8p6dl9Oq9ddodcNmUDjjB58Sm", "7nkUe3zHu7FVR", "IF2bdXfh"};
    }

    public AbstractC1940iY() {
        this.A01 = new SparseIntArray();
        this.A00 = false;
    }

    public final int A01(int r5, int r6) {
        if (this.A00 == false) goto L5;
        int existing = this.A01.get(r5, -1);
        if (existing == (-1)) goto L9;
        return existing;
    L9:
        int r3 = A03(r5, r6);
        this.A01.put(r5, r3);
        int value = A02[4].charAt(2);
        if (value != 98) goto L12;
        A02[4] = "Uzb8bGozErrqq3DrZ5kzDdRGTXNZZG1G";
        return r3;
    L12:
        throw new RuntimeException();
    L5:
        return A03(r5, r6);
    }

    public final int A02(int r8, int r9) {
        int i3 = 0;
        int r6 = 0;
        int r5 = A00(r8);
        int size = 0;
    L3:
        if (size >= r8) goto L14;
        int span = A00(size);
        i3 = i3 + span;
        if (i3 != r9) goto L8;
        i3 = 0;
        r6 = r6 + 1;
    L7:
        size = size + 1;
        goto L3
    L8:
        if (i3 <= r9) goto L7;
        i3 = span;
        int group = A02[1].charAt(7);
        if (group == 100) goto L13;
        String[] r3 = A02;
        r3[5] = "qaKbL4HFQxJ8EsYIPwo8djbeZtUzhvLw";
        r3[3] = "vBYHvtiSzKKTOlLTNAokAITiGNHhYzko";
        r6 = r6 + 1;
        goto L7
    L13:
        throw new RuntimeException();
    L14:
        int i4 = i3 + r5;
        int group2 = A02[1].charAt(7);
        if (group2 == 100) goto L21;
        A02[4] = "JObd6IlQZBy3pGT3U4ZmxPZatKQE2Tlu";
        if (i4 > r9) goto L19;
        return r6;
    L19:
        return r6 + 1;
    L21:
        throw new RuntimeException();
    }

    public final void A04() {
        this.A01.clear();
    }
}
