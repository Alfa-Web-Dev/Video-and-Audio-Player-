package androidx.core.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ObjectsCompat {
    private ObjectsCompat() {
    }

    public static boolean equals(@Nullable Object r3, @Nullable Object r4) {
        return Objects.equals(r3, r4);
    }

    public static int hash(@Nullable Object... r3) {
        return Objects.hash(r3);
    }

    public static int hashCode(@Nullable Object r3) {
        if (r3 != null) goto L4;
        return 0;
    L4:
        return r3.hashCode();
    }

    @NonNull
    public static <T> T requireNonNull(@Nullable T r3) {
        r3.getClass();
        return r3;
    }

    @Nullable
    public static String toString(@Nullable Object r3, @Nullable String r4) {
        if (r3 != null) goto L4;
        return r4;
    L4:
        return r3.toString();
    }

    @NonNull
    public static <T> T requireNonNull(@Nullable T r3, @NonNull String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }
}
