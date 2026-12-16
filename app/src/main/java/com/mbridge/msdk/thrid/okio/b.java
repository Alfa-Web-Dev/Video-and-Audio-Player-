package com.mbridge.msdk.thrid.okio;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f56886a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f56887b = null;

    static {
        f56886a = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f56887b = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    }

    public static String a(byte[] r3) {
        return a(r3, f56886a);
    }

    private static String a(byte[] r10, byte[] r11) {
        byte[] r3 = new byte[((r10.length + 2) / 3) * 4];
        int r4 = r10.length - (r10.length % 3);
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3[r6] = r11[(r10[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
        int r8 = r5 + 1;
        r3[r6 + 1] = r11[((r10[r5] & 3) << 4) | ((r10[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4)];
        int r7 = r6 + 3;
        int r9 = (r10[r8] & 15) << 2;
        int r12 = r5 + 2;
        r3[r6 + 2] = r11[r9 | ((r10[r12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 6)];
        r6 = r6 + 4;
        r3[r7] = r11[r10[r12] & 63];
        r5 = r5 + 3;
        goto L3
    L5:
        int r13 = r10.length % 3;
        if (r13 == 1) goto L10;
        if (r13 != 2) goto L16;
        r3[r6] = r11[(r10[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
        int r14 = (r10[r4] & 3) << 4;
        int r15 = r4 + 1;
        r3[r6 + 1] = r11[((r10[r15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4) | r14];
        r3[r6 + 2] = r11[(r10[r15] & 15) << 2];
        r3[r6 + 3] = 61;
    L16:
        return new String(r3, "US-ASCII");
    L13:
        e = move-exception;
        throw new AssertionError(e);
    L10:
        r3[r6] = r11[(r10[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 2];
        r3[r6 + 1] = r11[(r10[r4] & 3) << 4];
        r3[r6 + 2] = 61;
        r3[r6 + 3] = 61;
        goto L16
    }
}
