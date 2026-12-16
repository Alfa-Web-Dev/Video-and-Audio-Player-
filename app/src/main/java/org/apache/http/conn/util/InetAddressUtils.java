package org.apache.http.conn.util;

import java.util.regex.Pattern;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class InetAddressUtils {
    private static final Pattern IPV4_PATTERN = null;
    private static final Pattern IPV6_HEX_COMPRESSED_PATTERN = null;
    private static final Pattern IPV6_STD_PATTERN = null;

    static {
        IPV4_PATTERN = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
        IPV6_STD_PATTERN = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
        IPV6_HEX_COMPRESSED_PATTERN = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");
    }

    private InetAddressUtils() {
    }

    public static boolean isIPv4Address(String r3) {
        return IPV4_PATTERN.matcher(r3).matches();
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

    public static boolean isIPv6HexCompressedAddress(String r3) {
        return IPV6_HEX_COMPRESSED_PATTERN.matcher(r3).matches();
    }

    public static boolean isIPv6StdAddress(String r3) {
        return IPV6_STD_PATTERN.matcher(r3).matches();
    }
}
