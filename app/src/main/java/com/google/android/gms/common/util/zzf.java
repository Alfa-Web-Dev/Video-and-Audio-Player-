package com.google.android.gms.common.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class zzf {
    private static final Pattern zza = null;

    static {
        zza = Pattern.compile("\\\\u[0-9a-fA-F]{4}");
    }

    public static String zza(String r7) {
        if (TextUtils.isEmpty(r7) == true) goto L36;
        Matcher r3 = zza.matcher(r7);
        StringBuilder r4 = null;
        int r5 = 0;
    L6:
        if (r3.find() == false) goto L22;
        if (r4 != null) goto L9;
        r4 = new StringBuilder();
    L9:
        int r6 = r3.start();
        int r8 = r6;
    L11:
        if (r8 < 0) goto L16;
        if (r7.charAt(r8) != '\\') goto L16;
        r8 = r8 - 1;
    L16:
        if (((r6 - r8) % 2) == 0) goto L6;
        int r9 = Integer.parseInt(r3.group().substring(2), 16);
        r4.append(r7, r5, r3.start());
        if (r9 != 92) goto L20;
        r4.append("\\\\");
    L21:
        r5 = r3.end();
        goto L6
    L20:
        r4.append(Character.toChars(r9));
        goto L21
    L22:
        if (r4 != null) goto L25;
        return r7;
    L25:
        if (r5 >= r3.regionEnd()) goto L28;
        r4.append(r7, r5, r3.regionEnd());
    L28:
        return r4.toString();
    L36:
        return r7;
    }
}
