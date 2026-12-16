package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class UriUtil {
    private static final int FRAGMENT = 3;
    private static final int INDEX_COUNT = 4;
    private static final int PATH = 1;
    private static final int QUERY = 2;
    private static final int SCHEME_COLON = 0;

    private UriUtil() {
    }

    private static int[] getUriIndices(String r9) {
        int[] r3 = new int[4];
        if (TextUtils.isEmpty(r9) == false) goto L6;
        r3[0] = -1;
        return r3;
    L6:
        int r4 = r9.length();
        int r5 = r9.indexOf(35);
        if (r5 == (-1)) goto L10;
        r4 = r5;
    L10:
        int r6 = r9.indexOf(63);
        if (r6 == (-1)) goto L13;
        if (r6 > r4) goto L13;
    L14:
        int r7 = r9.indexOf(47);
        if (r7 == (-1)) goto L17;
        if (r7 > r6) goto L17;
    L18:
        int r8 = r9.indexOf(58);
        if (r8 <= r7) goto L21;
        r8 = -1;
    L21:
        int r10 = r8 + 2;
        if (r10 < r6) goto L24;
    L31:
        int r11 = r8 + 1;
    L32:
        r3[0] = r8;
        r3[1] = r11;
        r3[2] = r6;
        r3[3] = r4;
        return r3;
    L24:
        if (r9.charAt(r8 + 1) != '/') goto L31;
        if (r9.charAt(r10) != '/') goto L31;
        r11 = r9.indexOf(47, r8 + 3);
        if (r11 == (-1)) goto L30;
        if (r11 <= r6) goto L32;
    L30:
        r11 = r6;
    L17:
        r7 = r6;
    L13:
        r6 = r4;
        goto L14
    }

    private static String removeDotSegments(StringBuilder r7, int r8, int r9) {
        if (r8 < r9) goto L6;
        return r7.toString();
    L6:
        if (r7.charAt(r8) != '/') goto L8;
        r8 = r8 + 1;
    L8:
        int r3 = r8;
        int r4 = r3;
    L9:
        if (r3 > r9) goto L36;
        if (r3 == r9) goto L11;
        if (r7.charAt(r3) == '/') goto L14;
        r3 = r3 + 1;
        goto L9
    L14:
        int r5 = r3 + 1;
    L15:
        int r6 = r4 + 1;
        if (r3 != r6) goto L21;
        if (r7.charAt(r4) != '.') goto L21;
        r7.delete(r4, r5);
        r9 = r9 - (r5 - r4);
    L33:
        r3 = r4;
    L21:
        if (r3 == (r4 + 2)) goto L23;
    L32:
        int r10 = r3 + 1;
    L31:
        r4 = r10;
        goto L33
    L23:
        if (r7.charAt(r4) != '.') goto L32;
        if (r7.charAt(r6) != '.') goto L32;
        r10 = r7.lastIndexOf("/", r4 - 2) + 1;
        if (r10 <= r8) goto L29;
        int r11 = r10;
    L30:
        r7.delete(r11, r5);
        r9 = r9 - (r5 - r11);
        goto L31
    L29:
        r11 = r8;
        goto L30
    L11:
        r5 = r3;
        goto L15
    L36:
        return r7.toString();
    }

    public static Uri removeQueryParameter(Uri r5, String r6) {
        Uri.Builder r3 = r5.buildUpon();
        r3.clearQuery();
        Iterator<String> r4 = r5.getQueryParameterNames().iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        String r7 = r4.next();
        if (r7.equals(r6) == true) goto L4;
        Iterator<String> r8 = r5.getQueryParameters(r7).iterator();
    L9:
        if (r8.hasNext() == false) goto L4;
        r3.appendQueryParameter(r7, r8.next());
        goto L9
    L12:
        return r3.build();
    }

    public static String resolve(String r10, String r11) {
        StringBuilder r3 = new StringBuilder();
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        if (r11 != null) goto L7;
        r11 = "";
    L7:
        int[] r4 = getUriIndices(r11);
        if (r4[0] == (-1)) goto L11;
        r3.append(r11);
        removeDotSegments(r3, r4[1], r4[2]);
        return r3.toString();
    L11:
        int[] r5 = getUriIndices(r10);
        if (r4[3] != 0) goto L16;
        r3.append(r10, 0, r5[3]);
        r3.append(r11);
        return r3.toString();
    L16:
        if (r4[2] != 0) goto L19;
        r3.append(r10, 0, r5[2]);
        r3.append(r11);
        return r3.toString();
    L19:
        int r7 = r4[1];
        if (r7 == 0) goto L24;
        int r6 = r5[0] + 1;
        r3.append(r10, 0, r6);
        r3.append(r11);
        return removeDotSegments(r3, r4[1] + r6, r6 + r4[2]);
    L24:
        if (r11.charAt(r7) != '/') goto L27;
        r3.append(r10, 0, r5[1]);
        r3.append(r11);
        int r12 = r5[1];
        return removeDotSegments(r3, r12, r4[2] + r12);
    L27:
        int r8 = r5[0] + 2;
        int r9 = r5[1];
        if (r8 < r9) goto L30;
    L33:
        int r13 = r10.lastIndexOf(47, r5[2] - 1);
        if (r13 != (-1)) goto L36;
        int r14 = r5[1];
    L37:
        r3.append(r10, 0, r14);
        r3.append(r11);
        return removeDotSegments(r3, r5[1], r14 + r4[2]);
    L36:
        r14 = r13 + 1;
        goto L37
    L30:
        if (r9 != r5[2]) goto L33;
        r3.append(r10, 0, r9);
        r3.append('/');
        r3.append(r11);
        int r15 = r5[1];
        return removeDotSegments(r3, r15, (r4[2] + r15) + 1);
    }

    public static Uri resolveToUri(String r3, String r4) {
        return Uri.parse(resolve(r3, r4));
    }
}
