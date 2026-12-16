package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Assertions {
    private Assertions() {
    }

    public static void checkArgument(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static int checkIndex(int r3, int r4, int r5) {
        if (r3 < r4) goto L6;
        if (r3 >= r5) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException();
    }

    public static void checkMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not in applications main thread");
    }

    public static String checkNotEmpty(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException();
    }

    public static <T> T checkNotNull(@Nullable T r3) {
        r3.getClass();
        return r3;
    }

    public static void checkState(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    public static void checkArgument(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    public static <T> T checkNotNull(@Nullable T r3, Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(String.valueOf(r4));
    }

    public static void checkState(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }

    public static String checkNotEmpty(@Nullable String r3, Object r4) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.valueOf(r4));
    }
}
