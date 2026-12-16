package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets/audience_network/classes.dex
  classes4.dex
 */
/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Strings {
    public static String a(String r3) {
        return Platform.b(r3);
    }

    public static boolean b(String r3) {
        return Platform.f(r3);
    }

    public static String c(String r6, Object... r7) {
        String r8 = String.valueOf(r6);
        int r3 = 0;
        if (r7 != null) goto L5;
        r7 = new Object[]{"(Object[])null"};
    L9:
        StringBuilder r4 = new StringBuilder(r8.length() + (r7.length * 16));
        int r5 = 0;
    L11:
        if (r3 >= r7.length) goto L16;
        int r9 = r8.indexOf("%s", r5);
        if (r9 == (-1)) goto L16;
        r4.append(r8, r5, r9);
        r4.append(r7[r3]);
        r5 = r9 + 2;
        r3 = r3 + 1;
    L16:
        r4.append(r8, r5, r8.length());
        if (r3 >= r7.length) goto L24;
        r4.append(" [");
        int r10 = r3 + 1;
        r4.append(r7[r3]);
    L20:
        if (r10 >= r7.length) goto L22;
        r4.append(", ");
        r4.append(r7[r10]);
        r10 = r10 + 1;
        goto L20
    L22:
        r4.append(']');
    L24:
        return r4.toString();
    L5:
        int r11 = 0;
    L7:
        if (r11 >= r7.length) goto L9;
        r7[r11] = d(r7[r11]);
        r11 = r11 + 1;
        goto L7
    }

    private static String d(Object r5) {
        if (r5 != null) goto L10;
        return "null";
    L10:
        return r5.toString();
    L7:
        e = move-exception;
        String r6 = r5.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(r5));
        Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + r6, e);
        return "<" + r6 + " threw " + e.getClass().getName() + ">";
    }

    public static String e(String r3) {
        return Platform.e(r3);
    }
}
