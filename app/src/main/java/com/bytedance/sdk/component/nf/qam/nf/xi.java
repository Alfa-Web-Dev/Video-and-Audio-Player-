package com.bytedance.sdk.component.nf.qam.nf;

import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class xi {
    public static final Charset qam = null;

    static {
        qam = Charset.forName("UTF-8");
    }

    private static InetAddress lej(String r12, int r13, int r14) {
        byte[] r3 = new byte[16];
        int r4 = 0;
        int r5 = -1;
        int r6 = -1;
    L4:
        if (r13 >= r14) goto L41;
        if (r4 == 16) goto L6;
        int r8 = r13 + 2;
        if (r8 <= r14) goto L10;
    L17:
        if (r4 != 0) goto L19;
    L21:
        r6 = r13;
    L29:
        int r9 = 0;
        r13 = r6;
    L30:
        if (r13 >= r14) goto L34;
        int r10 = qam(r12.charAt(r13));
        if (r10 == (-1)) goto L34;
        r9 = (r9 << 4) + r10;
        r13 = r13 + 1;
    L34:
        int r11 = r13 - r6;
        if (r11 == 0) goto L40;
        if (r11 > 4) goto L40;
        int r7 = r4 + 1;
        r3[r4] = (byte) ((r9 >>> 8) & 255);
        r4 = r4 + 2;
        r3[r7] = (byte) (r9 & 255);
    L40:
        return null;
    L19:
        if (r12.regionMatches(r13, ":", 0, 1) == false) goto L23;
        r13 = r13 + 1;
        goto L21
    L23:
        if (r12.regionMatches(r13, ".", 0, 1) == true) goto L25;
        return null;
    L25:
        if (qam(r12, r6, r14, r3, r4 - 2) == true) goto L27;
        return null;
    L27:
        r4 = r4 + 2;
        goto L41
    L10:
        if (r12.regionMatches(r13, "::", 0, 2) == false) goto L17;
        if (r5 != (-1)) goto L12;
        r4 = r4 + 2;
        r5 = r4;
        if (r8 == r14) goto L41;
        r6 = r8;
        goto L29
    L12:
        return null;
    L6:
        return null;
    L41:
        if (r4 == 16) goto L50;
        if (r5 != (-1)) goto L44;
        return null;
    L44:
        int r15 = r4 - r5;
        System.arraycopy(r3, r5, r3, 16 - r15, r15);
        Arrays.fill(r3, r5, (16 - r4) + r5, (byte) 0);
    L50:
        return InetAddress.getByAddress(r3);
    L47:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bCrM=", "bvokmQ==", "X+sumge5QNeWHA==", WebmConstants.MkvEbmlElement.PIXEL_HEIGHT);
        throw new AssertionError();
    }

    public static int nf(String r3, int r4, int r5) {
        int r6 = r5 - 1;
    L3:
        if (r6 < r4) goto L17;
        char r7 = r3.charAt(r6);
        if (r7 == '\t') goto L16;
        if (r7 == '\n') goto L16;
        if (r7 == '\f') goto L16;
        if (r7 == '\r') goto L16;
        if (r7 == ' ') goto L16;
        return r6 + 1;
    L16:
        r6 = r6 - 1;
        goto L3
    L17:
        return r4;
    }

    public static int qam(char r3) {
        if (r3 < '0') goto L9;
        if (r3 > '9') goto L9;
        return r3 - '0';
    L9:
        if (r3 < 'a') goto L15;
        if (r3 > 'f') goto L15;
        return r3 - 'W';
    L15:
        if (r3 >= 'A') goto L17;
        return -1;
    L17:
        if (r3 <= 'F') goto L19;
        return -1;
    L19:
        return r3 - '7';
    }

    private static boolean nf(String r5) {
        int r3 = 0;
    L4:
        if (r3 >= r5.length()) goto L15;
        char r4 = r5.charAt(r3);
        if (r4 <= 31) goto L14;
        if (r4 >= 127) goto L14;
        if (" #%/:?@[\\]".indexOf(r4) != (-1)) goto L12;
        r3 = r3 + 1;
        goto L4
    L12:
        return true;
    L14:
        return true;
    L15:
        return false;
    }

    public static void qam(long r4, long r6, long r8) {
        if ((r6 | r8) < 0) goto L10;
        if (r6 > r4) goto L10;
        if ((r4 - r6) < r8) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException();
    }

    public static int qam(String r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L15;
        char r6 = r3.charAt(r4);
        if (r6 == '\t') goto L14;
        if (r6 == '\n') goto L14;
        if (r6 == '\f') goto L14;
        if (r6 == '\r') goto L14;
        if (r6 == ' ') goto L14;
        return r4;
    L14:
        r4 = r4 + 1;
        goto L2
    L15:
        return r5;
    }

    public static int qam(String r3, int r4, int r5, String r6) {
    L2:
        if (r4 >= r5) goto L7;
        if (r6.indexOf(r3.charAt(r4)) != (-1)) goto L5;
        r4 = r4 + 1;
        goto L2
    L5:
        return r4;
    L7:
        return r5;
    }

    public static int qam(String r3, int r4, int r5, char r6) {
    L2:
        if (r4 >= r5) goto L7;
        if (r3.charAt(r4) == r6) goto L5;
        r4 = r4 + 1;
        goto L2
    L5:
        return r4;
    L7:
        return r5;
    }

    public static String qam(String r5) {
        if (r5.contains(":") == true) goto L5;
        String r6 = IDN.toASCII(r5).toLowerCase(Locale.US);     // Catch: IllegalArgumentException -> L25
        if (r6.isEmpty() == false) goto L21;
        return null;
    L21:
        if (nf(r6) == false) goto L24;
        return null;
    L24:
        return r6;
    L25:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bCrM=", "bvokmQ==", "WO8jmg21asaMQ81YpB6zPA==", 98);
        return null;
    L5:
        if (r5.startsWith("[") == true) goto L7;
    L9:
        InetAddress r3 = lej(r5, 0, r5.length());
    L10:
        if (r3 != null) goto L12;
        return null;
    L12:
        byte[] r4 = r3.getAddress();
        if (r4.length != 16) goto L17;
        return qam(r4);
    L17:
        throw new AssertionError("Invalid IPv6 address: '" + r5 + "'");
    L7:
        if (r5.endsWith("]") == false) goto L9;
        r3 = lej(r5, 1, r5.length() - 1);
        goto L10
    }

    private static boolean qam(String r7, int r8, int r9, byte[] r10, int r11) {
        int r3 = r11;
    L4:
        if (r8 >= r9) goto L31;
        if (r3 == r10.length) goto L7;
        if (r3 != r11) goto L10;
    L13:
        int r4 = r8;
        int r5 = 0;
    L14:
        if (r4 >= r9) goto L27;
        char r6 = r7.charAt(r4);
        if (r6 < '0') goto L27;
        if (r6 > '9') goto L27;
        if (r5 != 0) goto L22;
        if (r8 == r4) goto L22;
        return false;
    L22:
        r5 = ((r5 * 10) + r6) - 48;
        if (r5 > 255) goto L24;
        r4 = r4 + 1;
        goto L14
    L24:
        return false;
    L27:
        if ((r4 - r8) == 0) goto L28;
        r10[r3] = (byte) r5;
        r3 = r3 + 1;
        r8 = r4;
        goto L4
    L28:
        return false;
    L10:
        if (r7.charAt(r8) != '.') goto L11;
        r8 = r8 + 1;
        goto L13
    L11:
        return false;
    L7:
        return false;
    L31:
        if (r3 == (r11 + 4)) goto L33;
        return false;
    L33:
        return true;
    }

    private static String qam(byte[] r8) {
        int r3 = -1;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= r8.length) goto L18;
        int r7 = r5;
    L6:
        if (r7 >= 16) goto L12;
        if (r8[r7] != 0) goto L12;
        if (r8[r7 + 1] != 0) goto L12;
        r7 = r7 + 2;
    L12:
        int r9 = r7 - r5;
        if (r9 <= r6) goto L17;
        if (r9 < 4) goto L17;
        r3 = r5;
        r6 = r9;
    L17:
        r5 = r7 + 2;
        goto L4
    L18:
        qam r10 = new qam();
    L20:
        if (r4 >= r8.length) goto L30;
        if (r4 == r3) goto L23;
        if (r4 <= 0) goto L28;
        r10.nf(58);
    L28:
        r10.nf(((r8[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r8[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r4 = r4 + 2;
        goto L20
    L23:
        r10.nf(58);
        r4 = r4 + r6;
        if (r4 != 16) goto L20;
        r10.nf(58);
        goto L20
    L30:
        return r10.lej();
    }

    public static boolean qam(byte[] r4, int r5, byte[] r6, int r7, int r8) {
        int r3 = 0;
    L3:
        if (r3 >= r8) goto L8;
        if (r4[r3 + r5] != r6[r3 + r7]) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }
}
