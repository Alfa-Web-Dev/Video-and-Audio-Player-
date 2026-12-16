package cz.msebera.android.httpclient.util;

/* JADX INFO: loaded from: classes6.dex */
public final class TextUtils {
    public TextUtils() {
    }

    public static boolean containsBlanks(CharSequence r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r3.length()) goto L13;
        if (Character.isWhitespace(r3.charAt(r4)) == true) goto L10;
        r4 = r4 + 1;
        goto L7
    L10:
        return true;
    L13:
        return false;
    }

    public static boolean isBlank(CharSequence r4) {
        if (r4 != null) goto L5;
        return true;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r4.length()) goto L12;
        if (Character.isWhitespace(r4.charAt(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static boolean isEmpty(CharSequence r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.length() != 0) goto L8;
        return true;
    L8:
        return false;
    }
}
