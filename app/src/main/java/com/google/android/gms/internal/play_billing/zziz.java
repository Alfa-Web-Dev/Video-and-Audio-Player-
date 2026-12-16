package com.google.android.gms.internal.play_billing;

import java.nio.charset.StandardCharsets;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
class zziz {
    protected static final int zza(String r3, byte[] r4, int r5, int r6) {
        byte[] r7 = r3.getBytes(StandardCharsets.UTF_8);
        int r8 = r7.length;
        if ((r8 - r5) > r6) goto L7;
        System.arraycopy(r7, 0, r4, r5, r8);
        return r5 + r8;
    L7:
        throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
    }

    static int zzb(String r8) {
        int r3 = r8.length();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L7;
        if (r8.charAt(r5) >= 128) goto L7;
        r5 = r5 + 1;
    L7:
        int r6 = r3;
    L8:
        if (r5 >= r3) goto L30;
        char r7 = r8.charAt(r5);
        if (r7 >= 2048) goto L34;
        r6 = r6 + ((127 - r7) >>> 31);
        r5 = r5 + 1;
        goto L8
    L34:
        int r9 = zzjc.zza;     // Catch: zzjb -> L28
        int r10 = r8.length();     // Catch: zzjb -> L28
    L13:
        if (r5 >= r10) goto L27;
        char r11 = r8.charAt(r5);     // Catch: zzjb -> L28
        if (r11 >= 2048) goto L17;
        r4 = r4 + ((127 - r11) >>> 31);     // Catch: zzjb -> L28
    L26:
        r5 = r5 + 1;
        goto L13
    L17:
        r4 = r4 + 2;     // Catch: zzjb -> L28
        if (r11 < 55296) goto L26;
        if (r11 > 57343) goto L26;
        if (Character.codePointAt(r8, r5) < 65536) goto L25;
        r5 = r5 + 1;     // Catch: zzjb -> L28
        goto L26
    L25:
        throw new zzjb(r5, r10);     // Catch: zzjb -> L28
    L27:
        r6 = r6 + r4;
    L29:
        return r8.getBytes(StandardCharsets.UTF_8).length;
    L30:
        if (r6 < r3) goto L33;
        return r6;
    L33:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
    }
}
