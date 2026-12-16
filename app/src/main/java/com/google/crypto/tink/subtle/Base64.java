package com.google.crypto.tink.subtle;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public final class Base64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f41448a = null;

    static abstract class Coder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f41449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41450b;

        Coder() {
        }
    }

    static class Decoder extends Coder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int[] f41451f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int[] f41452g = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f41453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f41454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f41455e;

        static {
            f41451f = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
            f41452g = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        }

        public Decoder(int r3, byte[] r4) {
            this.f41449a = r4;
            if ((r3 & 8) != 0) goto L5;
            int[] r5 = f41451f;
        L6:
            this.f41455e = r5;
            this.f41453c = 0;
            this.f41454d = 0;
            return;
        L5:
            r5 = f41452g;
            goto L6
        }

        public boolean a(byte[] r17, int r18, int r19, boolean r20) {
            int r3 = this.f41453c;
            if (r3 != 6) goto L5;
            return false;
        L5:
            int r4 = r19 + r18;
            int r5 = this.f41454d;
            byte[] r6 = this.f41449a;
            int[] r7 = this.f41455e;
            int r9 = 0;
            int r8 = r5;
            int r10 = r3;
            int r11 = r18;
        L7:
            if (r11 >= r4) goto L60;
            if (r10 != 0) goto L16;
        L9:
            int r14 = r11 + 4;
            if (r14 > r4) goto L14;
            r8 = (((r7[r17[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 18) | (r7[r17[r11 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 12)) | (r7[r17[r11 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 6)) | r7[r17[r11 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            if (r8 < 0) goto L14;
            r6[r9 + 2] = (byte) r8;
            r6[r9 + 1] = (byte) (r8 >> 8);
            r6[r9] = (byte) (r8 >> 16);
            r9 = r9 + 3;
            r11 = r14;
        L14:
            if (r11 >= r4) goto L60;
        L16:
            int r15 = r11 + 1;
            int r12 = r7[r17[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            if (r10 == 0) goto L54;
            if (r10 != 1) goto L20;
            if (r12 >= 0) goto L42;
            if (r12 == (-1)) goto L59;
            this.f41453c = 6;
            return false;
        L59:
            r11 = r15;
        L42:
            r12 = r12 | (r8 << 6);
        L43:
            r10 = r10 + 1;
            r8 = r12;
            goto L59
        L20:
            if (r10 != 2) goto L22;
            if (r12 >= 0) goto L42;
            if (r12 != (-2)) goto L46;
            r6[r9] = (byte) (r8 >> 4);
            r9 = r9 + 1;
            r10 = 4;
            goto L59
        L46:
            if (r12 == (-1)) goto L59;
            this.f41453c = 6;
            return false;
        L22:
            if (r10 == 3) goto L34;
            if (r10 == 4) goto L29;
            if (r10 != 5) goto L59;
            if (r12 == (-1)) goto L59;
            this.f41453c = 6;
            return false;
        L29:
            if (r12 != (-2)) goto L31;
            r10 = r10 + 1;
            goto L59
        L31:
            if (r12 == (-1)) goto L59;
            this.f41453c = 6;
            return false;
        L34:
            if (r12 < 0) goto L36;
            int r13 = r12 | (r8 << 6);
            r6[r9 + 2] = (byte) r13;
            r6[r9 + 1] = (byte) (r13 >> 8);
            r6[r9] = (byte) (r13 >> 16);
            r9 = r9 + 3;
            r8 = r13;
            r10 = 0;
            goto L59
        L36:
            if (r12 != (-2)) goto L38;
            r6[r9 + 1] = (byte) (r8 >> 2);
            r6[r9] = (byte) (r8 >> 10);
            r9 = r9 + 2;
            r10 = 5;
            goto L59
        L38:
            if (r12 == (-1)) goto L59;
            this.f41453c = 6;
            return false;
        L54:
            if (r12 >= 0) goto L43;
            if (r12 == (-1)) goto L59;
            this.f41453c = 6;
            return false;
        L60:
            if (r20 == true) goto L63;
            this.f41453c = r10;
            this.f41454d = r8;
            this.f41450b = r9;
            return true;
        L63:
            if (r10 == 1) goto L74;
            if (r10 == 2) goto L71;
            if (r10 == 3) goto L70;
            if (r10 != 4) goto L72;
            this.f41453c = 6;
            return false;
        L72:
            this.f41453c = r10;
            this.f41450b = r9;
            return true;
        L70:
            int r16 = r9 + 1;
            r6[r9] = (byte) (r8 >> 10);
            r9 = r9 + 2;
            r6[r16] = (byte) (r8 >> 2);
            goto L72
        L71:
            r6[r9] = (byte) (r8 >> 4);
            r9 = r9 + 1;
            goto L72
        L74:
            this.f41453c = 6;
            return false;
        }
    }

    static class Encoder extends Coder {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final byte[] f41456j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final byte[] f41457k = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f41458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f41459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f41460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f41461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f41462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f41463h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f41464i;

        static {
            f41456j = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
            f41457k = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        }

        public Encoder(int r4, byte[] r5) {
            this.f41449a = r5;
            boolean r3 = true;
            if ((r4 & 1) != 0) goto L5;
            boolean r6 = true;
        L6:
            this.f41461f = r6;
            if ((r4 & 2) != 0) goto L9;
            boolean r7 = true;
        L10:
            this.f41462g = r7;
            if ((r4 & 4) != 0) goto L14;
            r3 = false;
        L14:
            this.f41463h = r3;
            if ((r4 & 8) != 0) goto L17;
            byte[] r8 = f41456j;
        L18:
            this.f41464i = r8;
            this.f41458c = new byte[2];
            this.f41459d = 0;
            if (r7 == false) goto L21;
            int r9 = 19;
        L22:
            this.f41460e = r9;
            return;
        L21:
            r9 = -1;
            goto L22
        L17:
            r8 = f41457k;
            goto L18
        L9:
            r7 = false;
            goto L10
        L5:
            r6 = false;
            goto L6
        }

        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            byte[] r3 = this.f41464i;
            byte[] r4 = this.f41449a;
            int r5 = this.f41460e;
            int r6 = r20 + r19;
            int r7 = this.f41459d;
            char r8 = 2;
            int r9 = 0;
            if (r7 == 1) goto L10;
            if (r7 != 2) goto L12;
            int r10 = r19 + 1;
            if (r10 > r6) goto L12;
            byte[] r11 = this.f41458c;
            int r12 = (((r11[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r11[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | (r18[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.f41459d = 0;
            int r13 = r10;
        L14:
            if (r12 == (-1)) goto L23;
            r4[0] = r3[(r12 >> 18) & 63];
            r4[1] = r3[(r12 >> 12) & 63];
            r4[2] = r3[(r12 >> 6) & 63];
            r4[3] = r3[r12 & 63];
            r5 = r5 - 1;
            if (r5 == 0) goto L18;
            int r14 = 4;
        L24:
            r13 = r13 + 3;
            if (r13 > r6) goto L34;
            r8 = r8;
            int r15 = (((r18[r13 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r18[r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | (r18[r13 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            r4[r14] = r3[(r15 >> 18) & 63];
            r4[r14 + 1] = r3[(r15 >> 12) & 63];
            r4[r14 + 2] = r3[(r15 >> 6) & 63];
            r4[r14 + 3] = r3[r15 & 63];
            int r16 = r14 + 4;
            r5 = r5 - 1;
            if (r5 == 0) goto L29;
            r14 = r16;
            goto L24
        L29:
            if (this.f41463h == false) goto L31;
            r4[r16] = 13;
            r16 = r14 + 5;
        L31:
            r14 = r16 + 1;
            r4[r16] = 10;
            r5 = 19;
            goto L24
        L34:
            if (r21 == false) goto L79;
            int r17 = this.f41459d;
            if ((r13 - r17) != (r6 - 1)) goto L52;
            if (r17 <= 0) goto L39;
            byte r22 = this.f41458c[0];
            r9 = 1;
        L40:
            int r23 = (r22 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
            this.f41459d = r17 - r9;
            r4[r14] = r3[(r23 >> 6) & 63];
            int r24 = r14 + 2;
            r4[r14 + 1] = r3[r23 & 63];
            if (this.f41461f == false) goto L44;
            r4[r24] = 61;
            r24 = r14 + 4;
            r4[r14 + 3] = 61;
        L44:
            if (this.f41462g == true) goto L46;
            r14 = r24;
        L84:
            this.f41450b = r14;
            this.f41460e = r5;
            return true;
        L46:
            if (this.f41463h == false) goto L48;
            r4[r24] = 13;
            r24 = r24 + 1;
        L48:
            int r25 = r24 + 1;
            r4[r24] = 10;
        L49:
            r14 = r25;
            goto L84
        L39:
            r22 = r18[r13];
            goto L40
        L52:
            if ((r13 - r17) != (r6 - 2)) goto L71;
            if (r17 <= 1) goto L55;
            byte r26 = this.f41458c[0];
            r9 = 1;
        L56:
            int r27 = (r26 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 10;
            if (r17 <= 0) goto L59;
            byte r28 = this.f41458c[r9];
            r9 = r9 + 1;
        L60:
            int r29 = r27 | ((r28 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2);
            this.f41459d = r17 - r9;
            r4[r14] = r3[(r29 >> 12) & 63];
            r4[r14 + 1] = r3[(r29 >> 6) & 63];
            int r30 = r14 + 3;
            r4[r14 + 2] = r3[r29 & 63];
            if (this.f41461f == false) goto L64;
            r4[r30] = 61;
            r30 = r14 + 4;
        L64:
            if (this.f41462g == true) goto L66;
            r14 = r30;
            goto L84
        L66:
            if (this.f41463h == false) goto L68;
            r4[r30] = 13;
            r30 = r30 + 1;
        L68:
            r25 = r30 + 1;
            r4[r30] = 10;
            goto L49
        L59:
            r28 = r18[r13];
            goto L60
        L55:
            byte r31 = r18[r13];
            r13 = r13 + 1;
            r26 = r31;
            goto L56
        L71:
            if (this.f41462g == false) goto L84;
            if (r14 <= 0) goto L84;
            if (r5 == 19) goto L84;
            if (this.f41463h == false) goto L77;
            r4[r14] = 13;
            r14 = r14 + 1;
        L77:
            r25 = r14 + 1;
            r4[r14] = 10;
            goto L49
        L79:
            if (r13 != (r6 - 1)) goto L82;
            byte[] r32 = this.f41458c;
            int r33 = this.f41459d;
            this.f41459d = r33 + 1;
            r32[r33] = r18[r13];
            goto L84
        L82:
            if (r13 != (r6 - 2)) goto L84;
            byte[] r34 = this.f41458c;
            int r35 = this.f41459d;
            int r36 = r35 + 1;
            this.f41459d = r36;
            r34[r35] = r18[r13];
            this.f41459d = r35 + 2;
            r34[r36] = r18[r13 + 1];
            goto L84
        L18:
            if (this.f41463h == false) goto L20;
            r4[4] = 13;
            int r37 = 5;
        L21:
            r14 = r37 + 1;
            r4[r37] = 10;
            r5 = 19;
            goto L24
        L20:
            r37 = 4;
            goto L21
        L23:
            r14 = 0;
        L12:
            r13 = r19;
            r12 = -1;
            goto L14
        L10:
            if ((r19 + 2) > r6) goto L12;
            r13 = r19 + 2;
            r12 = (r18[r19 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((this.f41458c[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r18[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
            this.f41459d = 0;
            goto L14
        }
    }

    static {
        f41448a = Charset.forName("UTF-8");
    }

    public static byte[] a(String r3) {
        return b(r3, 2);
    }

    public static byte[] b(String r3, int r4) {
        return c(r3.getBytes(f41448a), r4);
    }

    public static byte[] c(byte[] r3, int r4) {
        return d(r3, 0, r3.length, r4);
    }

    public static byte[] d(byte[] r3, int r4, int r5, int r6) {
        Decoder r7 = new Decoder(r6, new byte[(r5 * 3) / 4]);
        if (r7.a(r3, r4, r5, true) == false) goto L10;
        int r8 = r7.f41450b;
        byte[] r9 = r7.f41449a;
        if (r8 != r9.length) goto L7;
        return r9;
    L7:
        byte[] r10 = new byte[r8];
        System.arraycopy(r9, 0, r10, 0, r8);
        return r10;
    L10:
        throw new IllegalArgumentException("bad base-64");
    }

    public static String e(byte[] r3) {
        return h(r3, 2);
    }

    public static byte[] f(byte[] r3, int r4) {
        return g(r3, 0, r3.length, r4);
    }

    public static byte[] g(byte[] r5, int r6, int r7, int r8) {
        Encoder r3 = new Encoder(r8, null);
        int r9 = (r7 / 3) * 4;
        int r4 = 2;
        if (r3.f41461f == true) goto L5;
        int r10 = r7 % 3;
        if (r10 == 1) goto L12;
        if (r10 != 2) goto L14;
        r9 = r9 + 3;
    L14:
        if (r3.f41462g == false) goto L21;
        if (r7 <= 0) goto L21;
        int r11 = ((r7 - 1) / 57) + 1;
        if (r3.f41463h == true) goto L20;
        r4 = 1;
    L20:
        r9 = r9 + (r11 * r4);
    L21:
        r3.f41449a = new byte[r9];
        r3.a(r5, r6, r7, true);
        return r3.f41449a;
    L12:
        r9 = r9 + 2;
        goto L14
    L5:
        if ((r7 % 3) <= 0) goto L14;
        r9 = r9 + 4;
        goto L14
    }

    public static String h(byte[] r3, int r4) {
        return new String(f(r3, r4), StandardCharsets.US_ASCII);
    }

    public static byte[] i(String r3) {
        return b(r3, 11);
    }

    public static String j(byte[] r3) {
        return h(r3, 11);
    }
}
