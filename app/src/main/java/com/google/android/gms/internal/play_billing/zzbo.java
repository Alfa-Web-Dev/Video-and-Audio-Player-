package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo {
    public static String zza(String r3) {
        if (zzbk.zza(r3) == false) goto L6;
        return null;
    L6:
        return r3;
    }

    public static String zzb(String r7, Object... r8) {
        StringBuilder r3 = new StringBuilder(r7.length() + (r8.length * 16));
        int r4 = 0;
        int r5 = 0;
    L3:
        int r6 = r8.length;
        if (r4 >= r6) goto L9;
        int r9 = r7.indexOf("%s", r5);
        if (r9 == (-1)) goto L9;
        r3.append(r7, r5, r9);
        r3.append(zze(r8[r4]));
        r5 = r9 + 2;
        r4 = r4 + 1;
    L9:
        r3.append(r7, r5, r7.length());
        if (r4 >= r6) goto L17;
        String r10 = " [";
    L13:
        if (r4 >= r8.length) goto L15;
        r3.append(r10);
        r3.append(zze(r8[r4]));
        r4 = r4 + 1;
        r10 = ", ";
        goto L13
    L15:
        r3.append(']');
    L17:
        return r3.toString();
    }

    public static String zzc(String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3;
    }

    public static boolean zzd(String r3) {
        return zzbk.zza(r3);
    }

    private static String zze(Object r6) {
        if (r6 != null) goto L10;
        return "null";
    L10:
        return r6.toString();
    L7:
        e = move-exception;
        String r7 = r6.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(r6));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r7), e);
        return "<" + r7 + " threw " + e.getClass().getName() + ">";
    }
}
