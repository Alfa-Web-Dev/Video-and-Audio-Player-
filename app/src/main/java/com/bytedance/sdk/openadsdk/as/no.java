package com.bytedance.sdk.openadsdk.as;

import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class no {
    private static final int[] nf = null;
    static final Charset qam = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.as.no$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[cd.values().length];
            qam = r3;
            r3[cd.qam.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
        L24:
            qam[cd.nf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L22:
            qam[cd.lej.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L20:
            qam[cd.jdl.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
            return;
        L17:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
            return;
        L13:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
        L9:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
        L5:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5e4PR", "B+0hnA21fZk=", -1);
            goto L24
        }
    }

    static final class qam {
        private final byte[] nf;
        private final byte[] qam;

        qam(byte[] r3, byte[] r4) {
            this.qam = r3;
            this.nf = r4;
        }

        public byte[] nf() {
            return this.nf;
        }

        public byte[] qam() {
            return this.qam;
        }
    }

    static {
        nf = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
        qam = StandardCharsets.ISO_8859_1;
    }

    static void nf(CharSequence r5, com.bytedance.sdk.openadsdk.as.qam r6) throws vpf {
        int r3 = r5.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L16;
        int r7 = qam(r5.charAt(r4));
        if (r7 == (-1)) goto L15;
        int r8 = r4 + 1;
        if (r8 < r3) goto L8;
        r6.qam(r7, 6);
        r4 = r8;
        goto L3
    L8:
        int r9 = qam(r5.charAt(r8));
        if (r9 == (-1)) goto L12;
        r6.qam((r7 * 45) + r9, 11);
        r4 = r4 + 2;
        goto L3
    L12:
        throw new vpf();
    L15:
        throw new vpf();
    }

    private static int qam(lej r3) {
        return ((dvi.qam(r3) + dvi.nf(r3)) + dvi.lej(r3)) + dvi.sh(r3);
    }

    public static qi qam(String r9, qgq r10, Map<wc, ?> r11) throws vpf {
        boolean r3 = false;
        if (r11 == null) goto L9;
        wc r4 = wc.no;
        if (r11.containsKey(r4) == false) goto L9;
        if (Boolean.parseBoolean(r11.get(r4).toString()) == false) goto L9;
        boolean r5 = true;
    L10:
        if (r11 == null) goto L16;
        wc r6 = wc.wc;
        if (r11.containsKey(r6) == false) goto L16;
        if (Boolean.parseBoolean(r11.get(r6).toString()) == false) goto L16;
        boolean r7 = true;
    L17:
        Charset r8 = qam;
        if (r11 != null) goto L20;
    L22:
        if (r3 == true) goto L67;
    L27:
        if (r7 == false) goto L32;
        cd r12 = cd.qam;
        if (r8.equals(qam) == false) goto L31;
        r8 = null;
    L31:
        mug.nf r13 = mug.qam(r9, null, r8, r5, r10);
        com.bytedance.sdk.openadsdk.as.qam r14 = new com.bytedance.sdk.openadsdk.as.qam();
        r13.qam(r14);
        bb r15 = r13.nf();
    L55:
        bb.nf r16 = r15.qam(r10);
        int r17 = r15.nf() - r16.lej();
        qam(r17, r14);
        com.bytedance.sdk.openadsdk.as.qam r18 = qam(r14, r15.nf(), r17, r16.nf());
        qi r19 = new qi();
        int r20 = r15.lej();
        lej r21 = new lej(r20, r20);
        if (r11 == null) goto L62;
        wc r22 = wc.jdl;
        if (r11.containsKey(r22) == false) goto L62;
        int r110 = Integer.parseInt(r11.get(r22).toString());
        if (qi.qam(r110) == false) goto L62;
    L63:
        if (r110 != (-1)) goto L65;
        r110 = qam(r18, r10, r15, r21);
    L65:
        oe.qam(r18, r10, r15, r110, r21);
        r19.qam(r21);
        return r19;
    L62:
        r110 = -1;
        goto L63
    L32:
        cd r23 = qam(r9, r8);
        com.bytedance.sdk.openadsdk.as.qam r24 = new com.bytedance.sdk.openadsdk.as.qam();
        cd r25 = cd.lej;
        if (r23 != r25) goto L38;
        if (r3 == false) goto L38;
        sh r26 = sh.qam(r8);
        if (r26 == null) goto L38;
        qam(r26, r24);
    L38:
        if (r5 == false) goto L40;
        qam(cd.wc, r24);
    L40:
        qam(r23, r24);
        com.bytedance.sdk.openadsdk.as.qam r27 = new com.bytedance.sdk.openadsdk.as.qam();
        qam(r9, r23, r27, r8);
        if (r11 == null) goto L49;
        wc r28 = wc.sh;
        if (r11.containsKey(r28) == false) goto L49;
        bb r29 = bb.qam(Integer.parseInt(r11.get(r28).toString()));
        if (qam(qam(r23, r24, r27, r29), r29, r10) == false) goto L48;
    L50:
        com.bytedance.sdk.openadsdk.as.qam r30 = new com.bytedance.sdk.openadsdk.as.qam();
        r30.qam(r24);
        if (r23 != r25) goto L53;
        int r31 = r27.nf();
    L54:
        qam(r31, r29, r23, r30);
        r30.qam(r27);
        r15 = r29;
        r14 = r30;
        goto L55
    L53:
        r31 = r9.length();
        goto L54
    L48:
        throw new vpf("Data too big for requested version");
    L49:
        r29 = qam(r10, r23, r24, r27);
        goto L50
    L67:
        r8 = Charset.forName(r11.get(wc.nf).toString());     // Catch: UnsupportedCharsetException -> L25
    L25:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "fuAumge5ew==", "XuAumge5", 86);
        goto L27
    L20:
        if (r11.containsKey(wc.nf) == false) goto L22;
        r3 = true;
    L16:
        r7 = false;
    L9:
        r5 = false;
        goto L10
    }

    private static bb qam(qgq r3, cd r4, com.bytedance.sdk.openadsdk.as.qam r5, com.bytedance.sdk.openadsdk.as.qam r6) throws vpf {
        return qam(qam(r4, r5, r6, qam(qam(r4, r5, r6, bb.qam(1)), r3)), r3);
    }

    private static int qam(cd r3, com.bytedance.sdk.openadsdk.as.qam r4, com.bytedance.sdk.openadsdk.as.qam r5, bb r6) {
        return (r4.qam() + r3.qam(r6)) + r5.qam();
    }

    static int qam(int r3) {
        int[] r4 = nf;
        if (r3 < r4.length) goto L5;
        return -1;
    L5:
        return r4[r3];
    }

    private static cd qam(String r5, Charset r6) {
        Charset r3 = qz.qam;
        if (r3 != null) goto L5;
    L10:
        int r7 = 0;
        boolean r4 = false;
        boolean r8 = false;
    L12:
        if (r7 >= r5.length()) goto L24;
        char r9 = r5.charAt(r7);
        if (r9 < '0') goto L19;
        if (r9 > '9') goto L19;
        r8 = true;
    L21:
        r7 = r7 + 1;
    L19:
        if (qam(r9) == (-1)) goto L23;
        r4 = true;
        goto L21
    L23:
        return cd.lej;
    L24:
        if (r4 == true) goto L26;
        if (r8 == false) goto L31;
        return cd.qam;
    L31:
        return cd.lej;
    L26:
        return cd.nf;
    L5:
        if (r3.equals(r6) == false) goto L10;
        if (qam(r5) == false) goto L10;
        return cd.jdl;
    }

    static boolean qam(String r5) {
        byte[] r6 = r5.getBytes(qz.qam);
        int r3 = r6.length;
        if ((r3 % 2) == 0) goto L5;
        return false;
    L5:
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L18;
        int r7 = r6[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 < 129) goto L12;
        if (r7 > 159) goto L12;
    L16:
        r4 = r4 + 2;
    L12:
        if (r7 < 224) goto L17;
        if (r7 <= 235) goto L16;
    L17:
        return false;
    L18:
        return true;
    }

    private static int qam(com.bytedance.sdk.openadsdk.as.qam r4, qgq r5, bb r6, lej r7) throws vpf {
        int r3 = Integer.MAX_VALUE;
        int r8 = -1;
        int r9 = 0;
    L4:
        if (r9 >= 8) goto L9;
        oe.qam(r4, r5, r6, r9, r7);
        int r10 = qam(r7);
        if (r10 >= r3) goto L8;
        r8 = r9;
        r3 = r10;
    L8:
        r9 = r9 + 1;
        goto L4
    L9:
        return r8;
    }

    private static bb qam(int r3, qgq r4) throws vpf {
        int r5 = 1;
    L4:
        if (r5 > 40) goto L10;
        bb r6 = bb.qam(r5);
        if (qam(r3, r6, r4) == true) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r6;
    L10:
        throw new vpf("Data too big");
    }

    static boolean qam(int r3, bb r4, qgq r5) {
        if ((r4.nf() - r4.qam(r5).lej()) < ((r3 + 7) / 8)) goto L6;
        return true;
    L6:
        return false;
    }

    static void qam(int r4, com.bytedance.sdk.openadsdk.as.qam r5) throws vpf {
        int r3 = r4 * 8;
        if (r5.qam() > r3) goto L27;
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r7 >= 4) goto L10;
        if (r5.qam() >= r3) goto L10;
        r5.qam(false);
        r7 = r7 + 1;
    L10:
        int r8 = r5.qam() & 7;
        if (r8 <= 0) goto L14;
    L12:
        if (r8 >= 8) goto L14;
        r5.qam(false);
        r8 = r8 + 1;
    L14:
        int r9 = r4 - r5.nf();
    L15:
        if (r6 >= r9) goto L22;
        if ((r6 & 1) != 0) goto L19;
        int r10 = WebmConstants.MkvEbmlElement.VOID;
    L20:
        r5.qam(r10, 8);
        r6 = r6 + 1;
        goto L15
    L19:
        r10 = 17;
        goto L20
    L22:
        if (r5.qam() != r3) goto L25;
        return;
    L25:
        throw new vpf("Bits size does not equal capacity");
    L27:
        throw new vpf("data bits cannot fit in the QR Code" + r5.qam() + " > " + r3);
    }

    static void qam(int r6, int r7, int r8, int r9, int[] r10, int[] r11) throws vpf {
        if (r9 >= r8) goto L22;
        int r3 = r6 % r8;
        int r4 = r8 - r3;
        int r5 = r6 / r8;
        int r12 = r5 + 1;
        int r13 = r7 / r8;
        int r14 = r13 + 1;
        int r15 = r5 - r13;
        int r16 = r12 - r14;
        if (r15 != r16) goto L20;
        if (r8 != (r4 + r3)) goto L18;
        if (r6 != (((r13 + r15) * r4) + ((r14 + r16) * r3))) goto L16;
        if (r9 >= r4) goto L13;
        r10[0] = r13;
        r11[0] = r15;
        return;
    L13:
        r10[0] = r14;
        r11[0] = r16;
        return;
    L16:
        throw new vpf("Total bytes mismatch");
    L18:
        throw new vpf("RS blocks mismatch");
    L20:
        throw new vpf("EC bytes mismatch");
    L22:
        throw new vpf("Block ID too large");
    }

    static com.bytedance.sdk.openadsdk.as.qam qam(com.bytedance.sdk.openadsdk.as.qam r11, int r12, int r13, int r14) throws vpf {
        if (r11.nf() != r13) goto L35;
        ArrayList r3 = new ArrayList(r14);
        int r4 = 0;
        int r5 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L5:
        if (r5 >= r14) goto L7;
        int[] r6 = new int[1];
        int[] r7 = new int[1];
        int r15 = r12;
        int r16 = r13;
        int r17 = r14;
        qam(r15, r16, r17, r5, r6, r7);
        int r18 = r6[0];
        byte[] r19 = new byte[r18];
        r11.qam(r8 * 8, r19, 0, r18);
        byte[] r110 = qam(r19, r7[0]);
        r3.add(new qam(r19, r110));
        r9 = Math.max(r9, r18);
        r10 = Math.max(r10, r110.length);
        r8 = r8 + r6[0];
        r5 = r5 + 1;
        r12 = r15;
        r13 = r16;
        r14 = r17;
        goto L5
    L7:
        int r20 = r12;
        if (r13 != r8) goto L33;
        com.bytedance.sdk.openadsdk.as.qam r111 = new com.bytedance.sdk.openadsdk.as.qam();
        int r112 = 0;
    L11:
        if (r112 >= r9) goto L19;
        Iterator r113 = r3.iterator();
    L14:
        if (r113.hasNext() == false) goto L18;
        byte[] r21 = ((qam) r113.next()).qam();
        if (r112 >= r21.length) goto L14;
        r111.qam(r21[r112], 8);
        goto L14
    L18:
        r112 = r112 + 1;
    L19:
        if (r4 >= r10) goto L28;
        Iterator r114 = r3.iterator();
    L22:
        if (r114.hasNext() == false) goto L26;
        byte[] r115 = ((qam) r114.next()).nf();
        if (r4 >= r115.length) goto L22;
        r111.qam(r115[r4], 8);
        goto L22
    L26:
        r4 = r4 + 1;
        goto L19
    L28:
        if (r20 != r111.nf()) goto L31;
        return r111;
    L31:
        throw new vpf("Interleaving error: " + r20 + " and " + r111.nf() + " differ.");
    L33:
        throw new vpf("Data bytes does not match offset");
    L35:
        throw new vpf("Number of bits and data bytes does not match");
    }

    static byte[] qam(byte[] r5, int r6) {
        int r3 = r5.length;
        int[] r4 = new int[r3 + r6];
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L5;
        r4[r8] = r5[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r8 = r8 + 1;
        goto L3
    L5:
        new xp(xi.qam).qam(r4, r6);
        byte[] r9 = new byte[r6];
    L6:
        if (r7 >= r6) goto L8;
        r9[r7] = (byte) r4[r3 + r7];
        r7 = r7 + 1;
        goto L6
    L8:
        return r9;
    }

    static void qam(cd r3, com.bytedance.sdk.openadsdk.as.qam r4) {
        r4.qam(r3.qam(), 4);
    }

    static void qam(int r3, bb r4, cd r5, com.bytedance.sdk.openadsdk.as.qam r6) throws vpf {
        int r7 = r5.qam(r4);
        int r8 = 1 << r7;
        if (r3 >= r8) goto L7;
        r6.qam(r3, r7);
        return;
    L7:
        throw new vpf(r3 + " is bigger than " + (r8 - 1));
    }

    static void qam(String r3, cd r4, com.bytedance.sdk.openadsdk.as.qam r5, Charset r6) throws vpf {
        int r7 = AnonymousClass1.qam[r4.ordinal()];
        if (r7 != 1) goto L5;
        qam(r3, r5);
        return;
    L5:
        if (r7 != 2) goto L7;
        nf(r3, r5);
        return;
    L7:
        if (r7 != 3) goto L9;
        qam(r3, r5, r6);
        return;
    L9:
        if (r7 != 4) goto L13;
        qam(r3, r5);
        return;
    L13:
        throw new vpf("Invalid mode: ".concat(String.valueOf(r4)));
    }

    static void qam(CharSequence r6, com.bytedance.sdk.openadsdk.as.qam r7) {
        int r3 = r6.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        int r5 = r6.charAt(r4) - '0';
        int r8 = r4 + 2;
        if (r8 < r3) goto L6;
        r4 = r4 + 1;
        if (r4 < r3) goto L9;
        r7.qam(r5, 4);
        goto L3
    L9:
        r7.qam((r5 * 10) + (r6.charAt(r4) - '0'), 7);
        r4 = r8;
        goto L3
    L6:
        r7.qam(((r5 * 100) + ((r6.charAt(r4 + 1) - '0') * 10)) + (r6.charAt(r8) - '0'), 10);
        r4 = r4 + 3;
        goto L3
    }

    static void qam(String r3, com.bytedance.sdk.openadsdk.as.qam r4, Charset r5) {
        byte[] r6 = r3.getBytes(r5);
        int r7 = r6.length;
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        r4.qam(r6[r8], 8);
        r8 = r8 + 1;
        goto L3
    }

    static void qam(String r6, com.bytedance.sdk.openadsdk.as.qam r7) throws vpf {
        Charset r3 = qz.qam;
        if (r3 == null) goto L27;
        byte[] r8 = r6.getBytes(r3);
        if ((r8.length % 2) != 0) goto L25;
        int r4 = r8.length - 1;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L23;
        int r9 = ((r8[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r8[r5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r10 = 33088;
        if (r9 < 33088) goto L14;
        if (r9 > 40956) goto L14;
    L12:
        int r11 = r9 - r10;
    L19:
        if (r11 == (-1)) goto L22;
        r7.qam(((r11 >> 8) * 192) + (r11 & 255), 13);
        r5 = r5 + 2;
        goto L7
    L22:
        throw new vpf("Invalid byte sequence");
    L14:
        if (r9 >= 57408) goto L16;
    L18:
        r11 = -1;
        goto L19
    L16:
        if (r9 > 60351) goto L18;
        r10 = 49472;
        goto L12
    L23:
        return;
    L25:
        throw new vpf("Kanji byte size not even");
    L27:
        throw new vpf("SJIS Charset not supported on this platform");
    }

    private static void qam(sh r3, com.bytedance.sdk.openadsdk.as.qam r4) {
        r4.qam(cd.sh.qam(), 4);
        r4.qam(r3.qam(), 8);
    }
}
