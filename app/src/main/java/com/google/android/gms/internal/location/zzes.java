package com.google.android.gms.internal.location;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzes {
    public static String zza(@CheckForNull String r10, @CheckForNull Object... r11) {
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
        String r8 = r6.getClass().getName();
        String r9 = Integer.toHexString(System.identityHashCode(r6));
        StringBuilder r12 = new StringBuilder((r8.length() + 1) + String.valueOf(r9).length());
        r12.append(r8);
        r12.append("@");
        r12.append(r9);
        String r13 = r12.toString();
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r13), e);
        String r14 = e.getClass().getName();
        StringBuilder r15 = new StringBuilder(((r13.length() + 8) + r14.length()) + 1);
        r15.append("<");
        r15.append(r13);
        r15.append(" threw ");
        r15.append(r14);
        r15.append(">");
        r7 = r15.toString();
        goto L12
    L13:
        StringBuilder r16 = new StringBuilder(r10.length() + (r5 * 16));
        int r17 = 0;
    L14:
        int r18 = r11.length;
        if (r3 >= r18) goto L20;
        int r19 = r10.indexOf("%s", r17);
        if (r19 == (-1)) goto L20;
        r16.append(r10, r17, r19);
        r16.append(r11[r3]);
        r3 = r3 + 1;
        r17 = r19 + 2;
    L20:
        r16.append(r10, r17, r10.length());
        if (r3 >= r18) goto L28;
        r16.append(" [");
        int r110 = r3 + 1;
        r16.append(r11[r3]);
    L24:
        if (r110 >= r11.length) goto L26;
        r16.append(", ");
        r16.append(r11[r110]);
        r110 = r110 + 1;
        goto L24
    L26:
        r16.append(']');
    L28:
        return r16.toString();
    }
}
