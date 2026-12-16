package cz.msebera.android.httpclient.conn.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class InetAddressUtils {
    private static final char COLON_CHAR = ':';
    private static final String IPV4_BASIC_PATTERN_STRING = "(([1-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){1}(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){2}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])";
    private static final Pattern IPV4_MAPPED_IPV6_PATTERN = null;
    private static final Pattern IPV4_PATTERN = null;
    private static final Pattern IPV6_HEX_COMPRESSED_PATTERN = null;
    private static final Pattern IPV6_STD_PATTERN = null;
    private static final int MAX_COLON_COUNT = 7;

    static {
        IPV4_PATTERN = Pattern.compile("^(([1-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){1}(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){2}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");
        IPV4_MAPPED_IPV6_PATTERN = Pattern.compile("^::[fF]{4}:(([1-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){1}(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){2}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");
        IPV6_STD_PATTERN = Pattern.compile("^[0-9a-fA-F]{1,4}(:[0-9a-fA-F]{1,4}){7}$");
        IPV6_HEX_COMPRESSED_PATTERN = Pattern.compile("^(([0-9A-Fa-f]{1,4}(:[0-9A-Fa-f]{1,4}){0,5})?)::(([0-9A-Fa-f]{1,4}(:[0-9A-Fa-f]{1,4}){0,5})?)$");
    }

    private InetAddressUtils() {
    }

    public static boolean isIPv4Address(String r3) {
        return IPV4_PATTERN.matcher(r3).matches();
    }

    public static boolean isIPv4MappedIPv64Address(String r3) {
        return IPV4_MAPPED_IPV6_PATTERN.matcher(r3).matches();
    }

    public static boolean isIPv6Address(String r3) {
        if (isIPv6StdAddress(r3) == false) goto L5;
        return true;
    L5:
        if (isIPv6HexCompressedAddress(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean isIPv6HexCompressedAddress(String r5) {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= r5.length()) goto L10;
        if (r5.charAt(r3) != ':') goto L8;
        r4 = r4 + 1;
    L8:
        r3 = r3 + 1;
        goto L4
    L10:
        if (r4 <= 7) goto L12;
    L15:
        return false;
    L12:
        if (IPV6_HEX_COMPRESSED_PATTERN.matcher(r5).matches() == false) goto L15;
        return true;
    }

    public static boolean isIPv6StdAddress(String r3) {
        return IPV6_STD_PATTERN.matcher(r3).matches();
    }
}
