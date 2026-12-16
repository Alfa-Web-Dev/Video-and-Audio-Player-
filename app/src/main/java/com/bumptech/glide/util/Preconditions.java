package com.bumptech.glide.util;

import android.text.TextUtils;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class Preconditions {
    public static void a(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4);
    }

    public static String b(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Must not be null or empty");
    }

    public static Collection c(Collection r3) {
        if (r3.isEmpty() == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Must not be empty.");
    }

    public static Object d(Object r3) {
        return e(r3, "Argument must not be null");
    }

    public static Object e(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }
}
