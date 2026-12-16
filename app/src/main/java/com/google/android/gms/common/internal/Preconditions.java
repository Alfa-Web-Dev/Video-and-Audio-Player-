package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class Preconditions {
    private Preconditions() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static void checkArgument(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    @KeepForSdk
    public static double checkArgumentInRange(double r3, double r4, double r5, @NonNull String r7) {
        if (r3 < r4) goto L10;
        if (r3 > r5) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too high)", new Object[]{r7, Double.valueOf(r4), Double.valueOf(r5)}));
    L10:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too low)", new Object[]{r7, Double.valueOf(r4), Double.valueOf(r5)}));
    }

    @IntRange(from = 0)
    @KeepForSdk
    public static int checkArgumentNonnegative(int r3) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException("Given value is negative");
    }

    @KeepForSdk
    public static void checkHandlerThread(@NonNull Handler r4) {
        Looper r3 = Looper.myLooper();
        if (r3 == r4.getLooper()) goto L9;
        if (r3 == null) goto L6;
        String r5 = r3.getThread().getName();
    L7:
        String r6 = r4.getLooper().getThread().getName();
        int r7 = String.valueOf(r6).length();
        StringBuilder r8 = new StringBuilder(((r7 + 35) + String.valueOf(r5).length()) + 1);
        r8.append("Must be called on ");
        r8.append(r6);
        r8.append(" thread, but got ");
        r8.append(r5);
        r8.append(".");
        throw new IllegalStateException(r8.toString());
    L6:
        r5 = "null current looper";
        goto L7
    }

    @KeepForSdk
    public static void checkMainThread() {
        checkMainThread("Must be called on the main application thread");
    }

    @NonNull
    @KeepForSdk
    public static String checkNotEmpty(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Given String is empty or null");
    }

    @KeepForSdk
    public static void checkNotGoogleApiHandlerThread() {
        checkNotGoogleApiHandlerThread("Must not be called on GoogleApiHandler thread.");
    }

    @KeepForSdk
    public static void checkNotMainThread() {
        checkNotMainThread("Must not be called on the main application thread");
    }

    @NonNull
    @KeepForSdk
    public static <T> T checkNotNull(@Nullable T r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("null reference");
    }

    @KeepForSdk
    public static int checkNotZero(int r3) {
        if (r3 == 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException("Given Integer is zero");
    }

    @KeepForSdk
    public static void checkState(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    static String zza(String r7, Object... r8) {
        StringBuilder r3 = new StringBuilder(r7.length() + 48);
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= 3) goto L9;
        int r6 = r7.indexOf("%s", r5);
        if (r6 == (-1)) goto L9;
        r3.append(r7.substring(r5, r6));
        r3.append(r8[r4]);
        r5 = r6 + 2;
        r4 = r4 + 1;
    L9:
        r3.append(r7.substring(r5));
        if (r4 >= 3) goto L16;
        r3.append(" [");
        int r9 = r4 + 1;
        r3.append(r8[r4]);
    L12:
        if (r9 >= 3) goto L14;
        r3.append(", ");
        r3.append(r8[r9]);
        r9 = r9 + 1;
        goto L12
    L14:
        r3.append("]");
    L16:
        return r3.toString();
    }

    @KeepForSdk
    public static void checkArgument(boolean r3, @NonNull Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @IntRange(from = 0)
    @KeepForSdk
    public static int checkArgumentNonnegative(int r3, @NonNull String r4) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4);
    }

    @KeepForSdk
    public static void checkMainThread(@NonNull String r3) {
        if (com.google.android.gms.common.util.zze.zza() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException(r3);
    }

    @KeepForSdk
    public static void checkNotGoogleApiHandlerThread(@NonNull String r3) {
        Looper r4 = Looper.myLooper();
        if (r4 != null) goto L5;
        return;
    L5:
        if (java.util.Objects.equals(r4.getThread().getName(), "GoogleApiHandler") == true) goto L8;
        return;
    L8:
        throw new IllegalStateException(r3);
    }

    @KeepForSdk
    public static void checkNotMainThread(@NonNull String r3) {
        if (com.google.android.gms.common.util.zze.zza() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException(r3);
    }

    @NonNull
    @KeepForSdk
    public static <T> T checkNotNull(@NonNull T r3, @NonNull Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(String.valueOf(r4));
    }

    @KeepForSdk
    public static int checkNotZero(int r3, @NonNull Object r4) {
        if (r3 == 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @KeepForSdk
    public static void checkState(boolean r3, @NonNull Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }

    @KeepForSdk
    public static void checkArgument(boolean r3, @NonNull String r4, @NonNull Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r4, r5));
    }

    @KeepForSdk
    public static long checkArgumentNonnegative(long r3) {
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Given value is negative");
    }

    @NonNull
    @KeepForSdk
    public static String checkNotEmpty(@Nullable String r3, @NonNull Object r4) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @KeepForSdk
    public static long checkNotZero(long r3) {
        if (r3 == 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Given Long is zero");
    }

    @KeepForSdk
    public static void checkState(boolean r3, @NonNull String r4, @NonNull Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.format(r4, r5));
    }

    @KeepForSdk
    public static float checkArgumentInRange(float r3, float r4, float r5, @NonNull String r6) {
        if (r3 < r4) goto L10;
        if (r3 > r5) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too high)", new Object[]{r6, Float.valueOf(r4), Float.valueOf(r5)}));
    L10:
        throw new IllegalArgumentException(zza("%s is out of range of [%f, %f] (too low)", new Object[]{r6, Float.valueOf(r4), Float.valueOf(r5)}));
    }

    @KeepForSdk
    public static long checkArgumentNonnegative(long r3, @NonNull String r4) {
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(r4);
    }

    @KeepForSdk
    public static long checkNotZero(long r3, @NonNull Object r4) {
        if (r3 == 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @KeepForSdk
    public static int checkArgumentInRange(int r3, int r4, int r5, @NonNull String r6) {
        if (r3 < r4) goto L8;
        if (r3 > r5) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too high)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)}));
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too low)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    @KeepForSdk
    public static void checkHandlerThread(@NonNull Handler r3, @NonNull String r4) {
        if (Looper.myLooper() != r3.getLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException(r4);
    }

    @KeepForSdk
    public static long checkArgumentInRange(long r3, long r4, long r5, @NonNull String r7) {
        if (r3 < r4) goto L10;
        if (r3 > r5) goto L8;
        return r3;
    L8:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too high)", new Object[]{r7, Long.valueOf(r4), Long.valueOf(r5)}));
    L10:
        throw new IllegalArgumentException(zza("%s is out of range of [%d, %d] (too low)", new Object[]{r7, Long.valueOf(r4), Long.valueOf(r5)}));
    }
}
