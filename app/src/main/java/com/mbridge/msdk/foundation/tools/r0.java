package com.mbridge.msdk.foundation.tools;

import androidx.mediarouter.media.MediaRouter;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: loaded from: classes5.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f54224a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f54225b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Character, Character> f54226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static char[] f54227d;

    static {
        f54224a = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        f54225b = new byte[128];
        HashMap r3 = new HashMap();
        f54226c = r3;
        r3.put('A', 'v');
        f54226c.put('B', 'S');
        f54226c.put('C', 'o');
        f54226c.put('D', 'a');
        f54226c.put('E', 'j');
        f54226c.put('F', 'c');
        f54226c.put('G', '7');
        f54226c.put('H', 'd');
        f54226c.put('I', 'R');
        f54226c.put('J', 'z');
        f54226c.put('K', 'p');
        f54226c.put('L', 'W');
        f54226c.put('M', 'i');
        f54226c.put('N', 'f');
        f54226c.put('O', 'G');
        f54226c.put('P', 'y');
        f54226c.put('Q', 'N');
        f54226c.put('R', 'x');
        f54226c.put('S', 'Z');
        f54226c.put('T', 'n');
        f54226c.put('U', 'V');
        f54226c.put('V', '5');
        f54226c.put('W', 'k');
        f54226c.put('X', '+');
        f54226c.put('Y', 'D');
        f54226c.put('Z', 'H');
        f54226c.put('a', 'L');
        f54226c.put('b', 'Y');
        f54226c.put('c', 'h');
        f54226c.put('d', 'J');
        f54226c.put('e', '4');
        f54226c.put('f', '6');
        f54226c.put('g', 'l');
        f54226c.put('h', 't');
        f54226c.put('i', '0');
        f54226c.put('j', 'U');
        f54226c.put('k', '3');
        f54226c.put('l', 'Q');
        f54226c.put('m', 'r');
        f54226c.put('n', 'g');
        f54226c.put('o', 'E');
        f54226c.put('p', 'u');
        f54226c.put('q', 'q');
        f54226c.put('r', '8');
        f54226c.put('s', 's');
        f54226c.put('t', 'w');
        f54226c.put('u', '/');
        f54226c.put('v', 'X');
        f54226c.put('w', 'M');
        f54226c.put('x', 'e');
        f54226c.put('y', 'B');
        f54226c.put('z', 'A');
        f54226c.put('0', 'T');
        f54226c.put('1', '2');
        f54226c.put('2', 'F');
        f54226c.put('3', 'b');
        f54226c.put('4', '9');
        f54226c.put('5', 'P');
        f54226c.put('6', '1');
        f54226c.put('7', 'O');
        f54226c.put('8', 'I');
        f54226c.put('9', 'K');
        f54226c.put('+', 'm');
        f54226c.put('/', 'C');
        f54227d = new char[64];
        int r4 = 0;
        int r5 = 0;
    L3:
        char[] r6 = f54224a;
        if (r5 >= r6.length) goto L6;
        f54227d[r5] = f54226c.get(Character.valueOf(r6[r5])).charValue();
        r5 = r5 + 1;
        goto L3
    L6:
        int r7 = 0;
    L7:
        byte[] r8 = f54225b;
        if (r7 >= r8.length) goto L10;
        r8[r7] = 127;
        r7 = r7 + 1;
    L10:
        char[] r9 = f54227d;
        if (r4 >= r9.length) goto L13;
        f54225b[r9[r4]] = (byte) r4;
        r4 = r4 + 1;
        goto L10
    }

    private static int a(char[] r9, byte[] r10, int r11) {
        char r3 = r9[3];     // Catch: Exception -> L22
        if (r3 != '=') goto L6;
        char r5 = 2;
    L7:
        char r6 = r9[2];     // Catch: Exception -> L22
        if (r6 != '=') goto L10;
        r5 = 1;
    L10:
        byte[] r4 = f54225b;     // Catch: Exception -> L22
        byte r8 = r4[r9[0]];     // Catch: Exception -> L22
        byte r12 = r4[r9[1]];     // Catch: Exception -> L22
        byte r7 = r4[r6];     // Catch: Exception -> L22
        byte r13 = r4[r3];     // Catch: Exception -> L22
        if (r5 == 1) goto L20;
        if (r5 == 2) goto L18;
        if (r5 != 3) goto L17;
        r10[r11] = (byte) (((r8 << 2) & MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3) | ((r12 >> 4) & 3));     // Catch: Exception -> L22
        r10[r11 + 1] = (byte) (((r12 << 4) & 240) | ((r7 >> 2) & 15));     // Catch: Exception -> L22
        r10[r11 + 2] = (byte) (((r7 << 6) & 192) | (r13 & 63));     // Catch: Exception -> L22
        return 3;
    L17:
        throw new RuntimeException("Internal Error");     // Catch: Exception -> L22
    L18:
        r10[r11] = (byte) ((3 & (r12 >> 4)) | ((r8 << 2) & MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3));     // Catch: Exception -> L22
        r10[r11 + 1] = (byte) (((r12 << 4) & 240) | ((r7 >> 2) & 15));     // Catch: Exception -> L22
        return 2;
    L20:
        r10[r11] = (byte) (((r12 >> 4) & 3) | ((r8 << 2) & MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3));     // Catch: Exception -> L22
        return 1;
    L6:
        r5 = 3;
    L22:
        return 0;
    }

    public static String b(String r3) {
        byte[] r4 = a(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length > 0) goto L7;
        return null;
    L7:
        return new String(r4);
    }

    public static String c(String r3) {
        return a(r3.getBytes());
    }

    public static byte[] a(String r13) {
        int r3 = r13.length();     // Catch: Exception -> L29
        int r4 = MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED;
        if (r3 >= 259) goto L5;
        r4 = r3;
    L5:
        char[] r5 = new char[r4];     // Catch: Exception -> L29
        int r6 = ((r3 >> 2) * 3) + 3;     // Catch: Exception -> L29
        byte[] r7 = new byte[r6];     // Catch: Exception -> L29
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L6:
        if (r8 >= r3) goto L25;
        int r11 = r8 + 256;     // Catch: Exception -> L29
        if (r11 > r3) goto L10;
        r13.getChars(r8, r11, r5, r10);     // Catch: Exception -> L29
        int r12 = r10 + 256;     // Catch: Exception -> L29
    L11:
        int r14 = r10;
    L12:
        if (r10 >= r12) goto L24;
        char r15 = r5[r10];     // Catch: Exception -> L29
        if (r15 == '=') goto L19;
        byte[] r16 = f54225b;     // Catch: Exception -> L29
        if (r15 >= r16.length) goto L23;
        if (r16[r15] != 127) goto L19;
    L23:
        r10 = r10 + 1;     // Catch: Exception -> L29
    L19:
        int r17 = r14 + 1;     // Catch: Exception -> L29
        r5[r14] = r15;     // Catch: Exception -> L29
        if (r17 != 4) goto L22;
        r9 = r9 + a(r5, r7, r9);     // Catch: Exception -> L29
        r14 = 0;
        goto L23
    L22:
        r14 = r17;
        goto L23
    L24:
        r8 = r11;
        r10 = r14;
        goto L6
    L10:
        r13.getChars(r8, r3, r5, r10);     // Catch: Exception -> L29
        r12 = (r3 - r8) + r10;     // Catch: Exception -> L29
        goto L11
    L25:
        if (r9 != r6) goto L27;
        return r7;
    L27:
        byte[] r18 = new byte[r9];     // Catch: Exception -> L29
        System.arraycopy(r7, 0, r18, 0, r9);     // Catch: Exception -> L29
        return r18;
    L29:
        return null;
    }

    public static String a(byte[] r3) {
        return a(r3, 0, r3.length);
    }

    public static String a(byte[] r9, int r10, int r11) {
        if (r11 > 0) goto L18;
        return "";
    L18:
        char[] r3 = new char[((r11 / 3) << 2) + 4];     // Catch: Exception -> L16
        int r4 = 0;
    L7:
        if (r11 < 3) goto L10;
        int r5 = (((r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) + ((r9[r10 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) + (r9[r10 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: Exception -> L16
        char[] r6 = f54227d;     // Catch: Exception -> L16
        r3[r4] = r6[r5 >> 18];     // Catch: Exception -> L16
        r3[r4 + 1] = r6[(r5 >> 12) & 63];     // Catch: Exception -> L16
        int r7 = r4 + 3;     // Catch: Exception -> L16
        r3[r4 + 2] = r6[(r5 >> 6) & 63];     // Catch: Exception -> L16
        r4 = r4 + 4;     // Catch: Exception -> L16
        r3[r7] = r6[r5 & 63];     // Catch: Exception -> L16
        r10 = r10 + 3;     // Catch: Exception -> L16
        r11 = r11 - 3;     // Catch: Exception -> L16
        goto L7
    L10:
        if (r11 != 1) goto L12;
        int r12 = r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Exception -> L16
        char[] r13 = f54227d;     // Catch: Exception -> L16
        r3[r4] = r13[r12 >> 2];     // Catch: Exception -> L16
        r3[r4 + 1] = r13[(r12 << 4) & 63];     // Catch: Exception -> L16
        int r14 = r4 + 3;     // Catch: Exception -> L16
        r3[r4 + 2] = '=';     // Catch: Exception -> L16
        r4 = r4 + 4;     // Catch: Exception -> L16
        r3[r14] = '=';     // Catch: Exception -> L16
    L14:
        return new String(r3, 0, r4);
    L12:
        if (r11 != 2) goto L14;
        int r15 = ((r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) + (r9[r10 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: Exception -> L16
        char[] r16 = f54227d;     // Catch: Exception -> L16
        r3[r4] = r16[r15 >> 10];     // Catch: Exception -> L16
        r3[r4 + 1] = r16[(r15 >> 4) & 63];     // Catch: Exception -> L16
        int r17 = r4 + 3;     // Catch: Exception -> L16
        r3[r4 + 2] = r16[(r15 << 2) & 63];     // Catch: Exception -> L16
        r4 = r4 + 4;     // Catch: Exception -> L16
        r3[r17] = '=';     // Catch: Exception -> L16
    L16:
        return null;
    }
}
