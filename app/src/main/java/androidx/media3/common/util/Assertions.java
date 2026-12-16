package androidx.media3.common.util;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.InlineMe;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Assertions {
    private Assertions() {
    }

    @InlineMe
    @Deprecated
    @Pure
    public static void checkArgument(boolean r3) {
        Preconditions.d(r3);
    }

    @Deprecated
    @Pure
    public static int checkIndex(int r3, int r4, int r5) {
        if (r3 < r4) goto L6;
        if (r3 >= r5) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException();
    }

    @InlineMe
    @Deprecated
    @Pure
    public static void checkMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.A(r3, "Not in application's main thread");
        return;
    L5:
        r3 = false;
        goto L6
    }

    @EnsuresNonNull
    @Deprecated
    @Pure
    public static String checkNotEmpty(@Nullable String r3) {
        Preconditions.d(!TextUtils.isEmpty(r3));
        return r3;
    }

    @EnsuresNonNull
    @Deprecated
    @InlineMe
    @Pure
    public static <T> T checkNotNull(@Nullable T r3) {
        return (T) Preconditions.t(r3);
    }

    @InlineMe
    @Deprecated
    @Pure
    public static void checkState(boolean r3) {
        Preconditions.z(r3);
    }

    @EnsuresNonNull
    @Deprecated
    @InlineMe
    @Pure
    public static <T> T checkStateNotNull(@Nullable T r3) {
        return (T) Preconditions.t(r3);
    }

    @InlineMe
    @Deprecated
    @Pure
    public static void checkArgument(boolean r3, Object r4) {
        Preconditions.e(r3, r4);
    }

    @EnsuresNonNull
    @Deprecated
    @Pure
    public static String checkNotEmpty(@Nullable String r3, Object r4) {
        Preconditions.e(!TextUtils.isEmpty(r3), r4);
        return r3;
    }

    @EnsuresNonNull
    @Deprecated
    @InlineMe
    @Pure
    public static <T> T checkNotNull(@Nullable T r3, Object r4) {
        return (T) Preconditions.u(r3, r4);
    }

    @InlineMe
    @Deprecated
    @Pure
    public static void checkState(boolean r3, Object r4) {
        Preconditions.A(r3, r4);
    }

    @EnsuresNonNull
    @Deprecated
    @InlineMe
    @Pure
    public static <T> T checkStateNotNull(@Nullable T r3, Object r4) {
        return (T) Preconditions.u(r3, r4);
    }
}
