package com.google.android.gms.internal.common;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzx {
    public static String zza(String r7, Object... r8) {
        StringBuilder r3 = new StringBuilder(r7.length() + (r8.length * 16));
        int r4 = 0;
        int r5 = 0;
    L3:
        int r6 = r8.length;
        if (r4 >= r6) goto L9;
        int r9 = r7.indexOf("%s", r5);
        if (r9 == (-1)) goto L9;
        r3.append(r7, r5, r9);
        r3.append(zzb(r8[r4]));
        r5 = r9 + 2;
        r4 = r4 + 1;
    L9:
        r3.append(r7, r5, r7.length());
        if (r4 >= r6) goto L17;
        String r10 = " [";
    L13:
        if (r4 >= r8.length) goto L15;
        r3.append(r10);
        r3.append(zzb(r8[r4]));
        r4 = r4 + 1;
        r10 = ", ";
        goto L13
    L15:
        r3.append(']');
    L17:
        return r3.toString();
    }

    private static String zzb(Object r6) {
        if (r6 != null) goto L10;
        return "null";
    L10:
        return r6.toString();
    L7:
        e = move-exception;
        String r3 = r6.getClass().getName();
        String r7 = Integer.toHexString(System.identityHashCode(r6));
        int r4 = r3.length();
        StringBuilder r5 = new StringBuilder((r4 + 1) + String.valueOf(r7).length());
        r5.append(r3);
        r5.append("@");
        r5.append(r7);
        String r8 = r5.toString();
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r8), e);
        String r9 = e.getClass().getName();
        StringBuilder r10 = new StringBuilder(((r8.length() + 8) + r9.length()) + 1);
        r10.append("<");
        r10.append(r8);
        r10.append(" threw ");
        r10.append(r9);
        r10.append(">");
        return r10.toString();
    }
}
