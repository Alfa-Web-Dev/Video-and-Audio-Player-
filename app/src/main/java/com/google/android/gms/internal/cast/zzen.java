package com.google.android.gms.internal.cast;

import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes3.dex */
public final class zzen {
    public static String zza(String r4) {
        int r3 = r4.length();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L15;
        if (zzb(r4.charAt(r5)) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        char[] r6 = r4.toCharArray();
    L7:
        if (r5 >= r3) goto L13;
        char r7 = r6[r5];
        if (zzb(r7) == false) goto L11;
        r6[r5] = (char) (r7 ^ TokenParser.SP);
    L11:
        r5 = r5 + 1;
        goto L7
    L13:
        return String.valueOf(r6);
    L15:
        return r4;
    }

    public static boolean zzb(char r3) {
        if (r3 >= 'a') goto L5;
        return false;
    L5:
        if (r3 > 'z') goto L10;
        return true;
    L10:
        return false;
    }
}
