package org.jaudiotagger.audio.ogg.util;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class OggCRCFactory {
    private static long[] crc_lookup;
    private static boolean init;
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
        crc_lookup = new long[256];
        init = false;
    }

    public OggCRCFactory() {
    }

    public static byte[] computeCRC(byte[] r12) {
        if (init == true) goto L5;
        init();
    L5:
        int r3 = r12.length;
        long r4 = 0;
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L10;
        r4 = (r4 << 8) ^ crc_lookup[(int) (((r4 >>> 24) & 255) ^ ((long) u(r12[r5])))];
        r5 = r5 + 1;
        goto L7
    L10:
        return new byte[]{(byte) (r4 & 255), (byte) ((r4 >>> 8) & 255), (byte) ((r4 >>> 16) & 255), (byte) ((r4 >>> 24) & 255)};
    }

    public static void init() {
        int r3 = 0;
    L4:
        if (r3 >= 256) goto L14;
        long r4 = r3 << 24;
        int r5 = 0;
    L7:
        if (r5 >= 8) goto L13;
        if ((2147483648L & r4) == 0) goto L11;
        r4 = (r4 << 1) ^ 79764919;
    L12:
        r5 = r5 + 1;
        goto L7
    L11:
        r4 = r4 << 1;
        goto L12
    L13:
        crc_lookup[r3] = r4;
        r3 = r3 + 1;
        goto L4
    L14:
        init = true;
    }

    private static int u(int r3) {
        return r3 & 255;
    }

    public boolean checkCRC(byte[] r3, byte[] r4) {
        return new String(r4).equals(new String(computeCRC(r3)));
    }
}
