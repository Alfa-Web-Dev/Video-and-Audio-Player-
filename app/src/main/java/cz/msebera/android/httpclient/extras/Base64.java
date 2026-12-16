package cz.msebera.android.httpclient.extras;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes6.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    static abstract class Coder {
        public int op;
        public byte[] output;

        Coder() {
        }

        public abstract int maxOutputSize(int r3);

        public abstract boolean process(byte[] r3, int r4, int r5, boolean r6);
    }

    static class Decoder extends Coder {
        private static final int[] DECODE = null;
        private static final int[] DECODE_WEBSAFE = null;
        private static final int EQUALS = -2;
        private static final int SKIP = -1;
        private final int[] alphabet;
        private int state;
        private int value;

        static {
            DECODE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
            DECODE_WEBSAFE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        }

        public Decoder(int r3, byte[] r4) {
            this.output = r4;
            if ((r3 & 8) != 0) goto L5;
            int[] r5 = DECODE;
        L6:
            this.alphabet = r5;
            this.state = 0;
            this.value = 0;
            return;
        L5:
            r5 = DECODE_WEBSAFE;
            goto L6
        }

        @Override // cz.msebera.android.httpclient.extras.Base64.Coder
        public int maxOutputSize(int r3) {
            return ((r3 * 3) / 4) + 10;
        }

        @Override // cz.msebera.android.httpclient.extras.Base64.Coder
        public boolean process(byte[] r17, int r18, int r19, boolean r20) {
            int r3 = this.state;
            if (r3 != 6) goto L5;
            return false;
        L5:
            int r4 = r19 + r18;
            int r5 = this.value;
            byte[] r6 = this.output;
            int[] r7 = this.alphabet;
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
            this.state = 6;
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
            this.state = 6;
            return false;
        L22:
            if (r10 == 3) goto L34;
            if (r10 == 4) goto L29;
            if (r10 != 5) goto L59;
            if (r12 == (-1)) goto L59;
            this.state = 6;
            return false;
        L29:
            if (r12 != (-2)) goto L31;
            r10 = r10 + 1;
            goto L59
        L31:
            if (r12 == (-1)) goto L59;
            this.state = 6;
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
            this.state = 6;
            return false;
        L54:
            if (r12 >= 0) goto L43;
            if (r12 == (-1)) goto L59;
            this.state = 6;
            return false;
        L60:
            if (r20 == true) goto L63;
            this.state = r10;
            this.value = r8;
            this.op = r9;
            return true;
        L63:
            if (r10 == 1) goto L74;
            if (r10 == 2) goto L71;
            if (r10 == 3) goto L70;
            if (r10 != 4) goto L72;
            this.state = 6;
            return false;
        L72:
            this.state = r10;
            this.op = r9;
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
            this.state = 6;
            return false;
        }
    }

    static class Encoder extends Coder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final byte[] ENCODE = null;
        private static final byte[] ENCODE_WEBSAFE = null;
        public static final int LINE_GROUPS = 19;
        private final byte[] alphabet;
        private int count;
        public final boolean do_cr;
        public final boolean do_newline;
        public final boolean do_padding;
        private final byte[] tail;
        int tailLen;

        static {
            ENCODE = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
            ENCODE_WEBSAFE = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        }

        public Encoder(int r4, byte[] r5) {
            this.output = r5;
            boolean r3 = true;
            if ((r4 & 1) != 0) goto L5;
            boolean r6 = true;
        L6:
            this.do_padding = r6;
            if ((r4 & 2) != 0) goto L9;
            boolean r7 = true;
        L10:
            this.do_newline = r7;
            if ((r4 & 4) != 0) goto L14;
            r3 = false;
        L14:
            this.do_cr = r3;
            if ((r4 & 8) != 0) goto L17;
            byte[] r8 = ENCODE;
        L18:
            this.alphabet = r8;
            this.tail = new byte[2];
            this.tailLen = 0;
            if (r7 == false) goto L21;
            int r9 = 19;
        L22:
            this.count = r9;
            return;
        L21:
            r9 = -1;
            goto L22
        L17:
            r8 = ENCODE_WEBSAFE;
            goto L18
        L9:
            r7 = false;
            goto L10
        L5:
            r6 = false;
            goto L6
        }

        @Override // cz.msebera.android.httpclient.extras.Base64.Coder
        public int maxOutputSize(int r3) {
            return ((r3 * 8) / 5) + 10;
        }

        @Override // cz.msebera.android.httpclient.extras.Base64.Coder
        public boolean process(byte[] r18, int r19, int r20, boolean r21) {
            byte[] r3 = this.alphabet;
            byte[] r4 = this.output;
            int r5 = this.count;
            int r6 = r20 + r19;
            int r7 = this.tailLen;
            char r8 = 2;
            int r9 = 0;
            if (r7 == 1) goto L10;
            if (r7 != 2) goto L12;
            int r10 = r19 + 1;
            if (r10 > r6) goto L12;
            byte[] r11 = this.tail;
            int r12 = (((r11[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r11[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | (r18[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.tailLen = 0;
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
            if (this.do_cr == false) goto L31;
            r4[r16] = 13;
            r16 = r14 + 5;
        L31:
            r14 = r16 + 1;
            r4[r16] = 10;
            r5 = 19;
            goto L24
        L34:
            if (r21 == false) goto L79;
            int r17 = this.tailLen;
            if ((r13 - r17) != (r6 - 1)) goto L52;
            if (r17 <= 0) goto L39;
            byte r22 = this.tail[0];
            r9 = 1;
        L40:
            int r23 = (r22 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
            this.tailLen = r17 - r9;
            r4[r14] = r3[(r23 >> 6) & 63];
            int r24 = r14 + 2;
            r4[r14 + 1] = r3[r23 & 63];
            if (this.do_padding == false) goto L44;
            r4[r24] = 61;
            r24 = r14 + 4;
            r4[r14 + 3] = 61;
        L44:
            if (this.do_newline == true) goto L46;
            r14 = r24;
        L84:
            this.op = r14;
            this.count = r5;
            return true;
        L46:
            if (this.do_cr == false) goto L48;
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
            byte r26 = this.tail[0];
            r9 = 1;
        L56:
            int r27 = (r26 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 10;
            if (r17 <= 0) goto L59;
            byte r28 = this.tail[r9];
            r9 = r9 + 1;
        L60:
            int r29 = r27 | ((r28 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2);
            this.tailLen = r17 - r9;
            r4[r14] = r3[(r29 >> 12) & 63];
            r4[r14 + 1] = r3[(r29 >> 6) & 63];
            int r30 = r14 + 3;
            r4[r14 + 2] = r3[r29 & 63];
            if (this.do_padding == false) goto L64;
            r4[r30] = 61;
            r30 = r14 + 4;
        L64:
            if (this.do_newline == true) goto L66;
            r14 = r30;
            goto L84
        L66:
            if (this.do_cr == false) goto L68;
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
            if (this.do_newline == false) goto L84;
            if (r14 <= 0) goto L84;
            if (r5 == 19) goto L84;
            if (this.do_cr == false) goto L77;
            r4[r14] = 13;
            r14 = r14 + 1;
        L77:
            r25 = r14 + 1;
            r4[r14] = 10;
            goto L49
        L79:
            if (r13 != (r6 - 1)) goto L82;
            byte[] r32 = this.tail;
            int r33 = this.tailLen;
            this.tailLen = r33 + 1;
            r32[r33] = r18[r13];
            goto L84
        L82:
            if (r13 != (r6 - 2)) goto L84;
            byte[] r34 = this.tail;
            int r35 = this.tailLen;
            int r36 = r35 + 1;
            this.tailLen = r36;
            r34[r35] = r18[r13];
            this.tailLen = r35 + 2;
            r34[r36] = r18[r13 + 1];
            goto L84
        L18:
            if (this.do_cr == false) goto L20;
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
            r12 = (r18[r19 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((this.tail[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r18[r19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
            this.tailLen = 0;
            goto L14
        }
    }

    static {
    }

    private Base64() {
    }

    public static byte[] decode(String r3, int r4) {
        return decode(r3.getBytes(), r4);
    }

    public static byte[] encode(byte[] r3, int r4) {
        return encode(r3, 0, r3.length, r4);
    }

    public static String encodeToString(byte[] r3, int r4) {
        return new String(encode(r3, r4), "US-ASCII");
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public static byte[] decode(byte[] r3, int r4) {
        return decode(r3, 0, r3.length, r4);
    }

    public static byte[] encode(byte[] r5, int r6, int r7, int r8) {
        Encoder r3 = new Encoder(r8, null);
        int r9 = (r7 / 3) * 4;
        int r4 = 2;
        if (r3.do_padding == true) goto L5;
        int r10 = r7 % 3;
        if (r10 == 1) goto L12;
        if (r10 != 2) goto L14;
        r9 = r9 + 3;
    L14:
        if (r3.do_newline == false) goto L21;
        if (r7 <= 0) goto L21;
        int r11 = ((r7 - 1) / 57) + 1;
        if (r3.do_cr == true) goto L20;
        r4 = 1;
    L20:
        r9 = r9 + (r11 * r4);
    L21:
        r3.output = new byte[r9];
        r3.process(r5, r6, r7, true);
        return r3.output;
    L12:
        r9 = r9 + 2;
        goto L14
    L5:
        if ((r7 % 3) <= 0) goto L14;
        r9 = r9 + 4;
        goto L14
    }

    public static byte[] decode(byte[] r3, int r4, int r5, int r6) {
        Decoder r7 = new Decoder(r6, new byte[(r5 * 3) / 4]);
        if (r7.process(r3, r4, r5, true) == false) goto L10;
        int r8 = r7.op;
        byte[] r9 = r7.output;
        if (r8 != r9.length) goto L7;
        return r9;
    L7:
        byte[] r10 = new byte[r8];
        System.arraycopy(r9, 0, r10, 0, r8);
        return r10;
    L10:
        throw new IllegalArgumentException("bad base-64");
    }

    public static String encodeToString(byte[] r3, int r4, int r5, int r6) {
        return new String(encode(r3, r4, r5, r6), "US-ASCII");
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }
}
