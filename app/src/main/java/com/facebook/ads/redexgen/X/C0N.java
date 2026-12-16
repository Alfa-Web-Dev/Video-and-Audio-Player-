package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C0N extends C0Z {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[1].length() != 4) goto L6;
        String[] r9 = A01;
        r9[7] = "XfQDV0VqZv3K9UnXizNZ7bbr68zZYHhA";
        r9[6] = "coLTNVJt0XyLafWTd1INRD9bcnQGC09j";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 24);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        byte[] r3 = {113, 57, 37, 36, 62, 115};
        if (A01[1].length() != 4) goto L5;
        A01[2] = "VQH0NvI5Tq9CthRFZqmgudCB6WJoJACM";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"2Eapa7KtK0wSgzlkcTL0OrWvIYaASrqh", "7AM1", "4hMQ8PAfDkPo2kfhgRDpGvNAghgImc3L", "GB2s4QYAUVM0qVBDeiHE0w", "fjdqEhctDRIlzZPqOzw3mTRyt7JskPzY", "6rlxXzp39gnLUgSE1TTgxQosRHuP402M", "22X0o5fZOkv1sokdlQgxprlX3QFYhwki", "v1k86ykcE5Y4zX6tZrCvduYm7c8XqD2p"};
        A03();
    }

    public static final <T> T A00(T[] r3) {
        C1g.A09(r3, A02(0, 6, 85));
        if (r3.length == 1) goto L5;
        return null;
    L5:
        return r3[0];
    }

    public static final <T> T A01(T[] r3, int r4) {
        C1g.A09(r3, A02(0, 6, 85));
        boolean r5 = false;
        if (r4 >= 0) goto L5;
    L7:
        if (r5 == true) goto L9;
        return null;
    L9:
        return r3[r4];
    L5:
        if (r4 >= r3.length) goto L7;
        r5 = true;
        goto L7
    }
}
