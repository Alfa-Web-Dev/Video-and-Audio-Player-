package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1452ab {
    public static String[] A02;
    public int A00;
    public final C1084Mk A01;

    static {
        A02 = new String[]{"RilK1F7N344ypDKNPd", "AF2McISSatZntXc1OXfwhP6HhvcbVIA8", "68T7ON3jiWnjytd50OtPB1oihFsZq3Td", "9ltXOhe4rEl9D6Xz9Jj93gWCIKjfaKJ6", "RmFYNsK5OSBe6ctF2P", "7AaZtb9o8V0qzEqRiUo4F6zL3Y8e85QG", "84oEuapUC1wliP0bhFKbzwqSb8st3Ddw", "Z6ud32nN6RNV1ZOgUQtAKTx38wQVrCFc"};
    }

    public C1452ab() {
        this.A01 = new C1084Mk(8);
    }

    private long A00(Q3 r6) throws IOException {
        r6.AI7(this.A01.A0l(), 0, 1);
        int r4 = this.A01.A0l()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r4 != 0) goto L6;
        return Long.MIN_VALUE;
    L6:
        int mask = 128;
        int length = 0;
    L7:
        int value = r4 & mask;
        if (value != 0) goto L10;
        mask = mask >> 1;
        length = length + 1;
        goto L7
    L10:
        int value2 = ~mask;
        int r5 = r4 & value2;
        r6.AI7(this.A01.A0l(), 1, length);
        int i3 = 0;
    L11:
        if (i3 >= length) goto L13;
        int value3 = i3 + 1;
        r5 = (r5 << 8) + (this.A01.A0l()[value3] & 255);
        i3 = i3 + 1;
        goto L11
    L13:
        int mask2 = this.A00;
        int value4 = length + 1;
        this.A00 = mask2 + value4;
        return r5;
    }

    public final boolean A01(Q3 r20) throws IOException {
        long r17 = r20.A90();
        long inputLength = 1024;
        if (r17 == (-1)) goto L10;
        String[] r4 = A02;
        if (r4[4].length() != r4[0].length()) goto L7;
        String[] r5 = A02;
        r5[3] = "xnI6hG3YBopNkRZuC7s1TkxlBAtqgudv";
        r5[7] = "ZPHLQDCqV1TNGQ3V5dTKiVh0sKgYFh6X";
        if (r17 > 1024) goto L10;
        inputLength = r17;
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        int r6 = (int) inputLength;
        boolean r3 = false;
        r20.AI7(this.A01.A0l(), 0, 4);
        long tag = this.A01.A0Q();
        this.A00 = 4;
    L12:
        if (tag == 440786851) goto L18;
        int r7 = this.A00 + 1;
        this.A00 = r7;
        if (r7 == r6) goto L15;
        r20.AI7(this.A01.A0l(), 0, 1);
        tag = ((tag << 8) & (-256)) | ((long) (this.A01.A0l()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        goto L12
    L15:
        return false;
    L18:
        long r15 = A00(r20);
        long r8 = this.A00;
        if (r15 != Long.MIN_VALUE) goto L21;
        return false;
    L21:
        if (r17 == (-1)) goto L26;
        if ((r8 + r15) < r17) goto L26;
        return false;
    L26:
        long tag2 = r8 + r15;
        if (this.A00 >= tag2) goto L46;
        if (A00(r20) == Long.MIN_VALUE) goto L30;
        long inputLength2 = A00(r20);
        if (inputLength2 < 0) goto L35;
        if (inputLength2 > 2147483647L) goto L62;
        String[] r9 = A02;
        if (r9[4].length() == r9[0].length()) goto L42;
        if (inputLength2 == 0) goto L41;
    L40:
        int r10 = (int) inputLength2;
        r20.A4X(r10);
        this.A00 += r10;
    L41:
        r3 = false;
        goto L26
    L42:
        String[] r11 = A02;
        r11[4] = "buBxE24T7F7XbhqcZM";
        r11[0] = "5BVOi08EEwaH5CNGWm";
        if (inputLength2 == 0) goto L41;
    L62:
        return false;
    L35:
        return false;
    L30:
        return r3;
    L46:
        if (this.A00 != (r8 + r15)) goto L49;
        return true;
    L49:
        return false;
    }
}
