package com.google.android.gms.internal.cast;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzew {
    @CheckForNull
    public static String zza(@CheckForNull String r3) {
        int r4 = zzet.zza;
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return r3;
    L10:
        return null;
    }

    public static String zzb(@CheckForNull String r10, @CheckForNull Object... r11) {
        int r3 = 0;
        int r4 = 0;
    L3:
        int r5 = r11.length;
        if (r4 >= r5) goto L13;
        Object r6 = r11[r4];
        if (r6 != null) goto L29;
        String r7 = "null";
    L12:
        r11[r4] = r7;
        r4 = r4 + 1;
        goto L3
    L29:
        r7 = r6.toString();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r8 = r6.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(r6));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r8), e);
        r7 = "<" + r8 + " threw " + e.getClass().getName() + ">";
        goto L12
    L13:
        StringBuilder r9 = new StringBuilder(r10.length() + (r5 * 16));
        int r12 = 0;
    L14:
        int r13 = r11.length;
        if (r3 >= r13) goto L20;
        int r14 = r10.indexOf("%s", r12);
        if (r14 == (-1)) goto L20;
        r9.append(r10, r12, r14);
        r9.append(r11[r3]);
        r3 = r3 + 1;
        r12 = r14 + 2;
    L20:
        r9.append(r10, r12, r10.length());
        if (r3 >= r13) goto L28;
        r9.append(" [");
        int r15 = r3 + 1;
        r9.append(r11[r3]);
    L24:
        if (r15 >= r11.length) goto L26;
        r9.append(", ");
        r9.append(r11[r15]);
        r15 = r15 + 1;
        goto L24
    L26:
        r9.append(']');
    L28:
        return r9.toString();
    }
}
