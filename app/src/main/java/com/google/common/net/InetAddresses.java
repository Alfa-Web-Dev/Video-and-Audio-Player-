package com.google.common.net;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.CharMatcher;
import com.inmobi.media.core.config.models.AdConfig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class InetAddresses {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CharMatcher f37717a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CharMatcher f37718b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Inet4Address f37719c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Inet4Address f37720d = null;

    public static final class TeredoInfo {
    }

    static {
        f37717a = CharMatcher.k('.');
        f37718b = CharMatcher.k(':');
        f37719c = (Inet4Address) c("127.0.0.1");
        f37720d = (Inet4Address) c("0.0.0.0");
    }

    private static InetAddress a(byte[] r3) {
        return InetAddress.getByAddress(r3);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    private static String b(String r4) {
        int r3 = r4.lastIndexOf(58) + 1;
        String r5 = r4.substring(0, r3);
        byte[] r6 = h(r4.substring(r3));
        if (r6 != null) goto L7;
        return null;
    L7:
        return r5 + Integer.toHexString(((r6[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r6[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + ":" + Integer.toHexString((r6[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r6[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    }

    public static InetAddress c(String r3) {
        byte[] r4 = e(r3);
        if (r4 == null) goto L7;
        return a(r4);
    L7:
        throw d("'%s' is not an IP string literal.", new Object[]{r3});
    }

    private static IllegalArgumentException d(String r3, Object... r4) {
        return new IllegalArgumentException(String.format(Locale.ROOT, r3, r4));
    }

    private static byte[] e(String r9) {
        int r3 = 0;
        boolean r4 = false;
        boolean r5 = false;
    L4:
        if (r3 >= r9.length()) goto L20;
        char r6 = r9.charAt(r3);
        if (r6 != '.') goto L9;
        r4 = true;
    L19:
        r3 = r3 + 1;
        goto L4
    L9:
        if (r6 != ':') goto L14;
        if (r4 == true) goto L11;
        r5 = true;
        goto L19
    L11:
        return null;
    L14:
        if (r6 == '%') goto L21;
        if (Character.digit(r6, 16) != (-1)) goto L19;
        return null;
    L21:
        if (r5 == false) goto L30;
        if (r4 == false) goto L26;
        r9 = b(r9);
        if (r9 != null) goto L26;
        return null;
    L26:
        if (r3 == (-1)) goto L29;
        r9 = r9.substring(0, r3);
    L29:
        return i(r9);
    L30:
        if (r4 == false) goto L35;
        if (r3 == (-1)) goto L34;
        return null;
    L34:
        return h(r9);
    L35:
        return null;
    L20:
        r3 = -1;
        goto L21
    }

    private static short f(String r3, int r4, int r5) {
        int r6 = r5 - r4;
        if (r6 <= 0) goto L12;
        if (r6 > 4) goto L12;
        int r7 = 0;
    L7:
        if (r4 >= r5) goto L10;
        r7 = (r7 << 4) | Character.digit(r3.charAt(r4), 16);
        r4 = r4 + 1;
        goto L7
    L10:
        return (short) r7;
    L12:
        throw new NumberFormatException();
    }

    private static byte g(String r3, int r4, int r5) {
        int r6 = r5 - r4;
        if (r6 <= 0) goto L27;
        if (r6 > 3) goto L27;
        if (r6 > 1) goto L9;
    L13:
        int r7 = 0;
    L14:
        if (r4 >= r5) goto L21;
        int r8 = r7 * 10;
        int r9 = Character.digit(r3.charAt(r4), 10);
        if (r9 < 0) goto L19;
        r7 = r8 + r9;
        r4 = r4 + 1;
        goto L14
    L19:
        throw new NumberFormatException();
    L21:
        if (r7 > 255) goto L25;
        return (byte) r7;
    L25:
        throw new NumberFormatException();
    L9:
        if (r3.charAt(r4) != '0') goto L13;
        throw new NumberFormatException();
    L27:
        throw new NumberFormatException();
    }

    private static byte[] h(String r7) {
        if ((f37717a.g(r7) + 1) == 4) goto L5;
        return null;
    L5:
        byte[] r3 = new byte[4];
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= 4) goto L13;
        int r6 = r7.indexOf(46, r5);
        if (r6 != (-1)) goto L14;
        r6 = r7.length();
    L14:
        r3[r4] = g(r7, r5, r6);     // Catch: NumberFormatException -> L12
        r5 = r6 + 1;
        r4 = r4 + 1;
    L12:
        return null;
    L13:
        return r3;
    }

    private static byte[] i(String r11) {
        int r3 = f37718b.g(r11);
        if (r3 >= 2) goto L5;
    L59:
        return null;
    L5:
        if (r3 > 8) goto L59;
        int r4 = 1;
        int r5 = r3 + 1;
        int r6 = 8 - r5;
        int r7 = 0;
        boolean r8 = false;
    L9:
        if (r7 >= (r11.length() - 1)) goto L25;
        if (r11.charAt(r7) != ':') goto L23;
        if (r11.charAt(r7 + 1) != ':') goto L23;
        if (r8 == true) goto L15;
        int r9 = r6 + 1;
        if (r7 != 0) goto L20;
        r9 = r6 + 2;
    L20:
        if (r7 != (r11.length() - 2)) goto L22;
        r9 = r9 + 1;
    L22:
        r6 = r9;
        r8 = true;
        goto L23
    L15:
        return null;
    L23:
        r7 = r7 + 1;
        goto L9
    L25:
        if (r11.charAt(0) != ':') goto L30;
        if (r11.charAt(1) == ':') goto L30;
        return null;
    L30:
        if (r11.charAt(r11.length() - 1) == ':') goto L32;
    L34:
        if (r8 == false) goto L37;
        if (r6 > 0) goto L37;
        return null;
    L37:
        if (r8 == true) goto L40;
        if (r5 == 8) goto L40;
        return null;
    L40:
        ByteBuffer r10 = ByteBuffer.allocate(16);
        if (r11.charAt(0) == ':') goto L45;
        r4 = 0;
    L45:
        if (r4 >= r11.length()) goto L58;
        int r12 = r11.indexOf(58, r4);     // Catch: NumberFormatException -> L60
        if (r12 != (-1)) goto L51;
        r12 = r11.length();     // Catch: NumberFormatException -> L60
    L51:
        if (r11.charAt(r4) != ':') goto L55;
        int r13 = 0;
    L53:
        if (r13 >= r6) goto L56;
        r10.putShort(0);     // Catch: NumberFormatException -> L60
        r13 = r13 + 1;     // Catch: NumberFormatException -> L60
    L56:
        r4 = r12 + 1;
        goto L45
    L55:
        r10.putShort(f(r11, r4, r12));     // Catch: NumberFormatException -> L60
        goto L56
    L58:
        return r10.array();
    L32:
        if (r11.charAt(r11.length() - 2) == ':') goto L34;
        return null;
    }
}
