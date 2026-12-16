package com.bytedance.sdk.component.utils;

/* JADX INFO: loaded from: classes2.dex */
public class dvi {
    private static final byte[] qam = null;

    static {
        qam = qam("VP8X");
    }

    private static byte[] qam(String r4) {
        return r4.getBytes("ASCII");
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "cuMskgaQZsaEf8NUgAI=", "Wv0unAqecNOFWQ==", 14);
        return new byte[1];
    }

    public static boolean qam(byte[] r4, int r5) {
        boolean r3 = qam(r4, r5 + 12, qam);     // Catch: Throwable -> L15
        int r6 = r5 + 20;     // Catch: Throwable -> L15
        if (r4.length > r6) goto L6;
        return false;
    L6:
        if ((r4[r6] & 2) != 2) goto L10;
        boolean r7 = true;
    L11:
        if (r3 == false) goto L14;
        if (r7 == false) goto L14;
        return true;
    L14:
        return false;
    L10:
        r7 = false;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "cuMskgaQZsaEf8NUgAI=", "Uv0MmwqxaNOFTuBYjgGILVrqKIc=", 30);
        return false;
    }

    private static boolean qam(byte[] r4, int r5, byte[] r6) {
        if (r6 == null) goto L18;
        if (r4 == null) goto L18;
        if ((r6.length + r5) <= r4.length) goto L9;
        return false;
    L9:
        int r3 = 0;
    L11:
        if (r3 >= r6.length) goto L16;
        if (r4[r3 + r5] != r6[r3]) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return false;
    }
}
