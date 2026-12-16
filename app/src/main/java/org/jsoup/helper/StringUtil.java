package org.jsoup.helper;

import cz.msebera.android.httpclient.message.TokenParser;
import java.net.URL;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class StringUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f98982a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f98983b = null;

    static {
        f98982a = new String[]{"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};
        f98983b = new AnonymousClass1();
    }

    public static void a(StringBuilder r8, String r9, boolean r10) {
        int r3 = r9.length();
        int r4 = 0;
        boolean r5 = false;
        boolean r6 = false;
    L3:
        if (r4 >= r3) goto L15;
        int r7 = r9.codePointAt(r4);
        if (b(r7) == false) goto L12;
        if (r10 == false) goto L8;
        if (r5 == true) goto L8;
    L14:
        r4 = r4 + Character.charCount(r7);
    L8:
        if (r6 == true) goto L14;
        r8.append(TokenParser.SP);
        r6 = true;
        goto L14
    L12:
        if (d(r7) == true) goto L14;
        r8.appendCodePoint(r7);
        r6 = false;
        r5 = true;
        goto L14
    }

    public static boolean b(int r3) {
        if (r3 != 32) goto L5;
        return true;
    L5:
        if (r3 != 9) goto L7;
        return true;
    L7:
        if (r3 != 10) goto L9;
        return true;
    L9:
        if (r3 != 12) goto L11;
        return true;
    L11:
        if (r3 != 13) goto L13;
        return true;
    L13:
        if (r3 == 160) goto L23;
        return false;
    L23:
        return true;
    }

    public static boolean c(String r5) {
        if (r5 != null) goto L5;
    L13:
        return true;
    L5:
        if (r5.length() == 0) goto L13;
        int r3 = r5.length();
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L13;
        if (e(r5.codePointAt(r4)) == false) goto L11;
        r4 = r4 + 1;
        goto L8
    L11:
        return false;
    }

    public static boolean d(int r3) {
        if (Character.getType(r3) == 16) goto L5;
        return false;
    L5:
        if (r3 != 8203) goto L7;
        return true;
    L7:
        if (r3 != 8204) goto L9;
        return true;
    L9:
        if (r3 != 8205) goto L11;
        return true;
    L11:
        if (r3 != 173) goto L19;
        return true;
    L19:
        return false;
    }

    public static boolean e(int r3) {
        if (r3 != 32) goto L5;
        return true;
    L5:
        if (r3 != 9) goto L7;
        return true;
    L7:
        if (r3 != 10) goto L9;
        return true;
    L9:
        if (r3 != 12) goto L11;
        return true;
    L11:
        if (r3 == 13) goto L20;
        return false;
    L20:
        return true;
    }

    public static String f(Collection r3, String r4) {
        return g(r3.iterator(), r4);
    }

    public static String g(Iterator r3, String r4) {
        if (r3.hasNext() == true) goto L6;
        return "";
    L6:
        String r5 = r3.next().toString();
        if (r3.hasNext() == true) goto L9;
        return r5;
    L9:
        StringBuilder r6 = new StringBuilder(64);
        r6.append(r5);
    L11:
        if (r3.hasNext() == false) goto L14;
        r6.append(r4);
        r6.append(r3.next());
        goto L11
    L14:
        return r6.toString();
    }

    public static String h(int r3) {
        if (r3 < 0) goto L13;
        String[] r4 = f98982a;
        if (r3 < r4.length) goto L6;
        char[] r5 = new char[r3];
        int r6 = 0;
    L8:
        if (r6 >= r3) goto L11;
        r5[r6] = TokenParser.SP;
        r6 = r6 + 1;
        goto L8
    L11:
        return String.valueOf(r5);
    L6:
        return r4[r3];
    L13:
        throw new IllegalArgumentException("width must be > 0");
    }

    public static String i(String r3, String r4) {
        goto L6
    L4:
        return j(new URL(r3), r4).toExternalForm();
    L7:
        return "";
    L6:
        return new URL(r4).toExternalForm();
    }

    public static URL j(URL r6, String r7) {
        if (r7.startsWith("?") == false) goto L6;
        r7 = r6.getPath() + r7;
    L6:
        if (r7.indexOf(46) != 0) goto L11;
        if (r6.getFile().indexOf(47) == 0) goto L11;
        r6 = new URL(r6.getProtocol(), r6.getHost(), r6.getPort(), "/" + r6.getFile());
    L11:
        return new URL(r6, r7);
    }

    public static StringBuilder k() {
        ThreadLocal r3 = f98983b;
        StringBuilder r4 = (StringBuilder) r3.get();
        if (r4.length() <= 8192) goto L6;
        StringBuilder r5 = new StringBuilder(8192);
        r3.set(r5);
        return r5;
    L6:
        r4.delete(0, r4.length());
        return r4;
    }
}
