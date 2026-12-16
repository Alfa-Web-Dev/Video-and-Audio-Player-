package com.bytedance.sdk.openadsdk.utils;

import com.inmobi.media.core.config.models.AdConfig;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class xb {
    private static final ThreadLocal<SecureRandom> qam = null;

    static {
        qam = new ThreadLocal();
    }

    public static String qam() {
        byte[] r3 = new byte[16];
        ThreadLocal<SecureRandom> r4 = qam;
        SecureRandom r5 = r4.get();
        if (r5 != null) goto L5;
        r5 = new SecureRandom();
        r4.set(r5);
    L5:
        r5.nextBytes(r3);
        byte r6 = (byte) (r3[6] & 15);
        r3[6] = r6;
        r3[6] = (byte) (r6 | 64);
        byte r7 = (byte) (r3[8] & 63);
        r3[8] = r7;
        r3[8] = (byte) (r7 | 128);
        long r8 = 0;
        int r9 = 0;
        long r10 = 0;
    L6:
        if (r9 >= 8) goto L8;
        r10 = (r10 << 8) | ((long) (r3[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r9 = r9 + 1;
        goto L6
    L8:
        int r11 = 8;
    L9:
        if (r11 >= 16) goto L12;
        r8 = (r8 << 8) | ((long) (r3[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r11 = r11 + 1;
        goto L9
    L12:
        return new UUID(r10, r8).toString();
    }
}
