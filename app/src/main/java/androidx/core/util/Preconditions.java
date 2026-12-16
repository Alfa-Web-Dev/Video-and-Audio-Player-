package androidx.core.util;

import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class Preconditions {
    private Preconditions() {
    }

    public static void checkArgument(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static float checkArgumentFinite(float r3, @NonNull String r4) {
        if (Float.isNaN(r3) == true) goto L10;
        if (Float.isInfinite(r3) == true) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(r4 + " must not be infinite");
    L10:
        throw new IllegalArgumentException(r4 + " must not be NaN");
    }

    public static int checkArgumentInRange(int r3, int r4, int r5, @NonNull String r6) {
        if (r3 < r4) goto L8;
        if (r3 > r5) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)}));
    L8:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    @IntRange(from = 0)
    public static int checkArgumentNonnegative(int r3, @Nullable String r4) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4);
    }

    public static int checkFlagsArgument(int r3, int r4) {
        if ((r3 & r4) != r3) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(r3) + ", but only 0x" + Integer.toHexString(r4) + " are allowed");
    }

    @NonNull
    public static <T> T checkNotNull(@Nullable T r3) {
        r3.getClass();
        return r3;
    }

    public static void checkState(boolean r3, @Nullable String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4);
    }

    @NonNull
    public static <T extends CharSequence> T checkStringNotEmpty(@Nullable T r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException();
    }

    public static void checkArgument(boolean r3, @NonNull Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @IntRange(from = 0)
    public static int checkArgumentNonnegative(int r3) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException();
    }

    @NonNull
    public static <T> T checkNotNull(@Nullable T r3, @NonNull Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(String.valueOf(r4));
    }

    public static void checkState(boolean r3) {
        checkState(r3, null);
    }

    public static void checkArgument(boolean r3, @NonNull String r4, @NonNull Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r4, r5));
    }

    @NonNull
    public static <T extends CharSequence> T checkStringNotEmpty(@Nullable T r3, @NonNull Object r4) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @NonNull
    public static <T extends CharSequence> T checkStringNotEmpty(@Nullable T r3, @NonNull String r4, @NonNull Object... r5) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.format(r4, r5));
    }

    public static long checkArgumentInRange(long r3, long r4, long r5, @NonNull String r7) {
        if (r3 < r4) goto L10;
        if (r3 > r5) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", new Object[]{r7, Long.valueOf(r4), Long.valueOf(r5)}));
    L10:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", new Object[]{r7, Long.valueOf(r4), Long.valueOf(r5)}));
    }

    public static float checkArgumentInRange(float r3, float r4, float r5, @NonNull String r6) {
        if (r3 < r4) goto L10;
        if (r3 > r5) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", new Object[]{r6, Float.valueOf(r4), Float.valueOf(r5)}));
    L10:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", new Object[]{r6, Float.valueOf(r4), Float.valueOf(r5)}));
    }

    public static double checkArgumentInRange(double r3, double r4, double r5, @NonNull String r7) {
        if (r3 < r4) goto L10;
        if (r3 > r5) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", new Object[]{r7, Double.valueOf(r4), Double.valueOf(r5)}));
    L10:
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", new Object[]{r7, Double.valueOf(r4), Double.valueOf(r5)}));
    }
}
