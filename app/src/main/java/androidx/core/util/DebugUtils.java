package androidx.core.util;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class DebugUtils {
    private DebugUtils() {
    }

    public static void buildShortClassTag(Object r3, StringBuilder r4) {
        if (r3 != null) goto L5;
        r4.append("null");
        return;
    L5:
        String r5 = r3.getClass().getSimpleName();
        if (r5.length() > 0) goto L10;
        r5 = r3.getClass().getName();
        int r6 = r5.lastIndexOf(46);
        if (r6 <= 0) goto L10;
        r5 = r5.substring(r6 + 1);
    L10:
        r4.append(r5);
        r4.append('{');
        r4.append(Integer.toHexString(System.identityHashCode(r3)));
    }
}
