package com.facebook.ads.redexgen.X;

import com.google.common.base.ElementTypesAreNonnullByDefault;
import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1335Wu {
    public static int A00(char c3) {
        return (char) ((c3 | TokenParser.SP) - 97);
    }

    public static String A01(String string) {
        int r4 = string.length();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L15;
        if (A02(string.charAt(r3)) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        char[] chars = string.toCharArray();
    L7:
        if (r3 >= r4) goto L14;
        char r5 = chars[r3];
        if (A02(r5) == false) goto L11;
        int length = r5 ^ TokenParser.SP;
        chars[r3] = (char) length;
    L11:
        r3 = r3 + 1;
        goto L7
    L14:
        return String.valueOf(chars);
    L15:
        return string;
    }

    public static boolean A02(char c3) {
        if (c3 >= 'A') goto L5;
    L8:
        return false;
    L5:
        if (c3 > 'Z') goto L8;
        return true;
    }

    public static boolean A03(CharSequence s3, CharSequence s4) {
        int r6 = s3.length();
        if (s3 != s4) goto L5;
        return true;
    L5:
        int length = s4.length();
        if (r6 == length) goto L8;
        return false;
    L8:
        int r3 = 0;
    L9:
        if (r3 >= r6) goto L19;
        char r4 = s3.charAt(r3);
        char r5 = s4.charAt(r3);
        if (r4 == r5) goto L12;
        int r7 = A00(r4);
        if (r7 >= 26) goto L18;
        int length2 = A00(r5);
        if (r7 == length2) goto L12;
    L18:
        return false;
    L12:
        r3 = r3 + 1;
        goto L9
    L19:
        return true;
    }
}
