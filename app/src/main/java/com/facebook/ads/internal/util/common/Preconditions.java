package com.facebook.ads.internal.util.common;

import android.os.Looper;
import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class Preconditions {
    public Preconditions() {
    }

    public static void checkIsOnMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new RuntimeException("Must be called from the UiThread");
    }

    public static void checkIsTrue(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4);
    }

    public static <T> T checkNotNull(T r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4);
    }
}
