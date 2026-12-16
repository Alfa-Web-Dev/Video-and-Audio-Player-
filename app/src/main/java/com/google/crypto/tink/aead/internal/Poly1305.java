package com.google.crypto.tink.aead.internal;

import androidx.media3.muxer.MuxerUtil;
import com.google.crypto.tink.subtle.Bytes;
import com.inmobi.media.core.config.models.AdConfig;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class Poly1305 {
    public static byte[] a(byte[] r57, byte[] r58) {
        if (r57.length != 32) goto L11;
        long r4 = c(r57, 0, 0) & 67108863;
        int r8 = 3;
        int r9 = 2;
        long r10 = c(r57, 3, 2) & 67108611;
        long r14 = c(r57, 6, 4) & 67092735;
        long r17 = c(r57, 9, 6) & 66076671;
        long r21 = c(r57, 12, 8) & 1048575;
        long r25 = r10 * 5;
        long r27 = r14 * 5;
        long r29 = r17 * 5;
        long r31 = r21 * 5;
        byte[] r6 = new byte[17];
        long r34 = 0;
        int r7 = 0;
        long r36 = 0;
        long r38 = 0;
        long r40 = 0;
        long r42 = 0;
    L6:
        if (r7 >= r58.length) goto L8;
        b(r6, r58, r7);
        long r43 = r42 + c(r6, 0, 0);
        long r35 = r34 + c(r6, r8, r9);
        long r37 = r36 + c(r6, 6, 4);
        long r39 = r38 + c(r6, 9, 6);
        long r51 = r10;
        long r41 = r40 + (c(r6, 12, 8) | ((long) (r6[16] << 24)));
        long r11 = ((((r43 * r4) + (r35 * r31)) + (r37 * r29)) + (r39 * r27)) + (r41 * r25);
        long r12 = ((((r43 * r51) + (r35 * r4)) + (r37 * r31)) + (r39 * r29)) + (r41 * r27);
        long r49 = ((((r43 * r14) + (r35 * r51)) + (r37 * r4)) + (r39 * r31)) + (r41 * r29);
        long r53 = ((((r43 * r17) + (r35 * r14)) + (r37 * r51)) + (r39 * r4)) + (r41 * r31);
        long r44 = ((((r43 * r21) + (r35 * r17)) + (r37 * r14)) + (r39 * r51)) + (r41 * r4);
        long r13 = r12 + (r11 >> 26);
        long r410 = r49 + (r13 >> 26);
        r36 = r410 & 67108863;
        long r54 = r53 + (r410 >> 26);
        r38 = r54 & 67108863;
        long r45 = r44 + (r54 >> 26);
        r40 = r45 & 67108863;
        long r15 = (r11 & 67108863) + ((r45 >> 26) * 5);
        r42 = r15 & 67108863;
        r34 = (r13 & 67108863) + (r15 >> 26);
        r7 = r7 + 16;
        r10 = r51;
        r8 = 3;
        r9 = 2;
        goto L6
    L8:
        long r310 = r36 + (r34 >> 26);
        long r16 = r310 & 67108863;
        long r311 = r38 + (r310 >> 26);
        long r18 = r311 & 67108863;
        long r46 = r40 + (r311 >> 26);
        long r19 = r46 & 67108863;
        long r47 = r42 + ((r46 >> 26) * 5);
        long r110 = r47 & 67108863;
        long r5 = (r34 & 67108863) + (r47 >> 26);
        long r23 = r110 + 5;
        long r22 = r23 & 67108863;
        long r3 = (r23 >> 26) + r5;
        long r24 = r16 + (r3 >> 26);
        long r26 = r18 + (r24 >> 26);
        long r111 = r26 & 67108863;
        long r28 = (r19 + (r26 >> 26)) - 67108864;
        long r112 = r28 >> 63;
        long r113 = r110 & r112;
        long r20 = r5 & r112;
        long r30 = r16 & r112;
        long r32 = r18 & r112;
        long r210 = r19 & r112;
        long r114 = ~r112;
        long r33 = ((r3 & 67108863) & r114) | r20;
        long r48 = ((r24 & 67108863) & r114) | r30;
        long r50 = (r111 & r114) | r32;
        long r52 = r210 | (r28 & r114);
        long r115 = ((r113 | (r22 & r114)) | (r33 << 26)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r55 = ((r33 >> 6) | (r48 << 20)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r56 = ((r48 >> 12) | (r50 << 14)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r59 = ((r50 >> 18) | (r52 << 8)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r116 = r115 + d(r57, 16);
        long r60 = r116 & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r61 = (r55 + d(r57, 20)) + (r116 >> 32);
        long r117 = r61 & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r62 = (r56 + d(r57, 24)) + (r61 >> 32);
        long r63 = r62 & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        long r64 = ((r59 + d(r57, 28)) + (r62 >> 32)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        byte[] r65 = new byte[16];
        e(r65, r60, 0);
        e(r65, r117, 4);
        e(r65, r63, 8);
        e(r65, r64, 12);
        return r65;
    L11:
        throw new IllegalArgumentException("The key length in bytes must be 32.");
    }

    private static void b(byte[] r3, byte[] r4, int r5) {
        int r6 = Math.min(16, r4.length - r5);
        System.arraycopy(r4, r5, r3, 0, r6);
        r3[r6] = 1;
        if (r6 == 16) goto L6;
        Arrays.fill(r3, r6 + 1, r3.length, (byte) 0);
        return;
    }

    private static long c(byte[] r3, int r4, int r5) {
        return (d(r3, r4) >> r5) & 67108863;
    }

    private static long d(byte[] r3, int r4) {
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        return ((long) (((r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    private static void e(byte[] r4, long r5, int r7) {
        int r3 = 0;
    L4:
        if (r3 >= 4) goto L6;
        r4[r7 + r3] = (byte) (255 & r5);
        r3 = r3 + 1;
        r5 = r5 >> 8;
        goto L4
    }

    public static void f(byte[] r3, byte[] r4, byte[] r5) {
        if (Bytes.b(a(r3, r4), r5) == false) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("invalid MAC");
    }
}
