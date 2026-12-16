package androidx.webkit;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class URLUtilCompat {
    private static final Pattern DISPOSITION_PATTERN = null;

    static {
        DISPOSITION_PATTERN = Pattern.compile("\\s*(\\S+?) # Group 1: parameter name\n\\s*=\\s* # Match equals sign\n(?: # non-capturing group of options\n   '( (?: [^'\\\\] | \\\\. )* )' # Group 2: single-quoted\n | \"( (?: [^\"\\\\] | \\\\. )*  )\" # Group 3: double-quoted\n | ( [^'\"][^;\\s]* ) # Group 4: un-quoted parameter\n)\\s*;? # Optional end semicolon", 4);
    }

    private URLUtilCompat() {
    }

    private static String encodePlusCharacters(String r5, String r6) {
        Charset r7 = Charset.forName(r6);
        StringBuilder r3 = new StringBuilder();
        byte[] r8 = r7.encode("+").array();
        int r4 = r8.length;
        int r9 = 0;
    L3:
        if (r9 >= r4) goto L6;
        r3.append(String.format("%02x", new Object[]{Byte.valueOf(r8[r9])}));
        r9 = r9 + 1;
        goto L3
    L6:
        return r5.replaceAll("\\+", r3.toString());
    }

    private static boolean extensionDifferentFromMimeType(String r4, String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        int r3 = r4.lastIndexOf(46);
        String r6 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r4.substring(r3 + 1));
        if (r6 != null) goto L8;
    L10:
        return false;
    L8:
        if (r6.equalsIgnoreCase(r5) == true) goto L10;
        return true;
    }

    public static String getFilenameFromContentDisposition(String r7) {
        String[] r8 = r7.trim().split(";", 2);
        String r3 = null;
        if (r8.length >= 2) goto L6;
        return null;
    L6:
        if ("inline".equalsIgnoreCase(r8[0].trim()) == false) goto L8;
        return null;
    L8:
        Matcher r9 = DISPOSITION_PATTERN.matcher(r8[1]);
        String r4 = null;
    L10:
        if (r9.find() == false) goto L27;
        String r5 = r9.group(1);
        if (r9.group(2) == null) goto L15;
        String r6 = removeSlashEscapes(r9.group(2));
    L18:
        if (r5 == null) goto L10;
        if (r6 == null) goto L10;
        if ("filename*".equalsIgnoreCase(r5) == true) goto L23;
        if ("filename".equalsIgnoreCase(r5) == false) goto L10;
        r4 = r6;
        goto L10
    L23:
        r3 = parseExtValueString(r6);
        goto L10
    L15:
        if (r9.group(3) == null) goto L17;
        r6 = removeSlashEscapes(r9.group(3));
        goto L18
    L17:
        r6 = r9.group(4);
        goto L18
    L27:
        if (r3 == null) goto L29;
        return r3;
    L29:
        return r4;
    }

    public static String guessFileName(String r3, String r4, String r5) {
        if (r4 == null) goto L7;
        String r6 = getFilenameFromContentDisposition(r4);
        if (r6 == null) goto L7;
        return replacePathSeparators(r6);
    L7:
        Uri r7 = Uri.parse(r3);
        if (r7 == null) goto L12;
        String r8 = r7.getLastPathSegment();
        if (r8 == null) goto L12;
        String r9 = replacePathSeparators(r8);
    L14:
        if (r9.indexOf(46) < 0) goto L20;
        if (extensionDifferentFromMimeType(r9, r5) == true) goto L20;
        return r9;
    L20:
        return r9 + suggestExtensionFromMimeType(r5);
    L12:
        r9 = "downloadfile";
        goto L14
    }

    private static String parseExtValueString(String r3) {
        String[] r4 = r3.split("'", 3);
        if (r4.length >= 3) goto L5;
        return null;
    L5:
        String r5 = r4[0];
        return URLDecoder.decode(encodePlusCharacters(r4[2], r5), r5);
    L8:
        return null;
    }

    private static String removeSlashEscapes(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.replaceAll("\\\\(.)", "$1");
    }

    private static String replacePathSeparators(String r3) {
        return r3.replaceAll("/", "_");
    }

    private static String suggestExtensionFromMimeType(String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        String r4 = r3.trim().toLowerCase(Locale.ROOT);
        if (r4.equals("application/octet-stream") == false) goto L8;
        return "";
    L8:
        String r5 = MimeTypeMap.getSingleton().getExtensionFromMimeType(r4);
        if (r5 != null) goto L11;
        return "";
    L11:
        return "." + r5;
    }
}
