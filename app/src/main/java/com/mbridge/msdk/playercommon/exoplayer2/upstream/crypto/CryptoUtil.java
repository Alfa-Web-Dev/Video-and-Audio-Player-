package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

/* JADX INFO: loaded from: classes5.dex */
final class CryptoUtil {
    private CryptoUtil() {
    }

    public static long getFNV64Hash(String r7) {
        long r3 = 0;
        if (r7 != null) goto L5;
        return 0;
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r7.length()) goto L9;
        long r5 = r3 ^ ((long) r7.charAt(r4));
        r3 = r5 + ((((((r5 << 1) + (r5 << 4)) + (r5 << 5)) + (r5 << 7)) + (r5 << 8)) + (r5 << 40));
        r4 = r4 + 1;
        goto L7
    L9:
        return r3;
    }
}
