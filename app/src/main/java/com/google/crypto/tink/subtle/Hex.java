package com.google.crypto.tink.subtle;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class Hex {
    public static byte[] a(String r6) {
        if ((r6.length() % 2) != 0) goto L14;
        int r3 = r6.length() / 2;
        byte[] r4 = new byte[r3];
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L12;
        int r7 = r5 * 2;
        int r8 = Character.digit(r6.charAt(r7), 16);
        int r9 = Character.digit(r6.charAt(r7 + 1), 16);
        if (r8 == (-1)) goto L11;
        if (r9 == (-1)) goto L11;
        r4[r5] = (byte) ((r8 * 16) + r9);
        r5 = r5 + 1;
    L11:
        throw new IllegalArgumentException("input is not hexadecimal");
    L12:
        return r4;
    L14:
        throw new IllegalArgumentException("Expected a string of even length");
    }

    public static String b(byte[] r6) {
        StringBuilder r3 = new StringBuilder(r6.length * 2);
        int r4 = r6.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L6;
        int r7 = r6[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r3.append("0123456789abcdef".charAt(r7 / 16));
        r3.append("0123456789abcdef".charAt(r7 % 16));
        r5 = r5 + 1;
        goto L3
    L6:
        return r3.toString();
    }
}
