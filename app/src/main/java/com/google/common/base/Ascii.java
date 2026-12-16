package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Ascii {
    public static boolean a(CharSequence r7, CharSequence r8) {
        int r3 = r7.length();
        if (r7 != r8) goto L6;
        return true;
    L6:
        if (r3 == r8.length()) goto L8;
        return false;
    L8:
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L19;
        char r5 = r7.charAt(r4);
        char r6 = r8.charAt(r4);
        if (r5 == r6) goto L17;
        int r9 = b(r5);
        if (r9 >= 26) goto L18;
        if (r9 == b(r6)) goto L17;
    L18:
        return false;
    L17:
        r4 = r4 + 1;
        goto L9
    L19:
        return true;
    }

    private static int b(char r3) {
        return (char) ((r3 | TokenParser.SP) - 97);
    }

    public static boolean c(char r3) {
        if (r3 >= 'a') goto L5;
        return false;
    L5:
        if (r3 > 'z') goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean d(char r3) {
        if (r3 >= 'A') goto L5;
        return false;
    L5:
        if (r3 > 'Z') goto L10;
        return true;
    L10:
        return false;
    }

    public static char e(char r3) {
        if (d(r3) == true) goto L5;
        return r3;
    L5:
        return (char) (r3 ^ TokenParser.SP);
    }

    public static String f(String r4) {
        int r3 = r4.length();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L15;
        if (d(r4.charAt(r5)) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        char[] r6 = r4.toCharArray();
    L7:
        if (r5 >= r3) goto L13;
        char r7 = r6[r5];
        if (d(r7) == false) goto L11;
        r6[r5] = (char) (r7 ^ TokenParser.SP);
    L11:
        r5 = r5 + 1;
        goto L7
    L13:
        return String.valueOf(r6);
    L15:
        return r4;
    }

    public static char g(char r3) {
        if (c(r3) == true) goto L5;
        return r3;
    L5:
        return (char) (r3 ^ TokenParser.SP);
    }

    public static String h(String r4) {
        int r3 = r4.length();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L15;
        if (c(r4.charAt(r5)) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        char[] r6 = r4.toCharArray();
    L7:
        if (r5 >= r3) goto L13;
        char r7 = r6[r5];
        if (c(r7) == false) goto L11;
        r6[r5] = (char) (r7 ^ TokenParser.SP);
    L11:
        r5 = r5 + 1;
        goto L7
    L13:
        return String.valueOf(r6);
    L15:
        return r4;
    }

    public static String i(CharSequence r5, int r6, String r7) {
        Preconditions.t(r5);
        int r3 = r6 - r7.length();
        if (r3 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.h(r4, "maxLength (%s) must be >= length of the truncation indicator (%s)", r6, r7.length());
        int r8 = r5.length();
        CharSequence r9 = r5;
        if (r8 > r6) goto L11;
        String r10 = r5.toString();
        int r11 = r10.length();
        r9 = r10;
        if (r11 > r6) goto L11;
        return r10;
    L11:
        StringBuilder r12 = new StringBuilder(r6);
        r12.append(r9, 0, r3);
        r12.append(r7);
        return r12.toString();
    L5:
        r4 = false;
        goto L6
    }
}
