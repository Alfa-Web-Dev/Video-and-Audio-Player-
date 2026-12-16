package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class ArrayUtils {
    private ArrayUtils() {
    }

    @NonNull
    @KeepForSdk
    public static <T> T[] concat(@NonNull T[]... r6) {
        if (r6.length == 0) goto L14;
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r3 >= r6.length) goto L8;
        r4 = r4 + r6[r3].length;
        r3 = r3 + 1;
        goto L6
    L8:
        T[] r5 = (T[]) Arrays.copyOf(r6[0], r4);
        int r7 = r6[0].length;
        int r8 = 1;
    L10:
        if (r8 >= r6.length) goto L12;
        T[] r9 = r6[r8];
        int r10 = r9.length;
        System.arraycopy(r9, 0, r5, r7, r10);
        r7 = r7 + r10;
        r8 = r8 + 1;
        goto L10
    L12:
        return r5;
    L14:
        return (T[]) ((Object[]) Array.newInstance(r6.getClass(), 0));
    }

    @NonNull
    @KeepForSdk
    public static byte[] concatByteArrays(@NonNull byte[]... r6) {
        if (r6.length == 0) goto L14;
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r3 >= r6.length) goto L8;
        r4 = r4 + r6[r3].length;
        r3 = r3 + 1;
        goto L6
    L8:
        byte[] r5 = Arrays.copyOf(r6[0], r4);
        int r7 = r6[0].length;
        int r8 = 1;
    L10:
        if (r8 >= r6.length) goto L12;
        byte[] r9 = r6[r8];
        int r10 = r9.length;
        System.arraycopy(r9, 0, r5, r7, r10);
        r7 = r7 + r10;
        r8 = r8 + 1;
        goto L10
    L12:
        return r5;
    L14:
        return new byte[0];
    }

    @KeepForSdk
    public static boolean contains(@Nullable int[] r3, int r4) {
        if (r3 == null) goto L12;
        int r5 = 0;
    L6:
        if (r5 >= r3.length) goto L12;
        if (r3[r5] == r4) goto L9;
        r5 = r5 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    @NonNull
    @KeepForSdk
    public static <T> ArrayList<T> newArrayList() {
        return new ArrayList();
    }

    @Nullable
    @KeepForSdk
    public static <T> T[] removeAll(@NonNull T[] r8, @NonNull T... r9) {
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r9 == null) goto L32;
        int r3 = r9.length;
        if (r3 == 0) goto L32;
        Class<?> r4 = r9.getClass();
        int r5 = r8.length;
        T[] r6 = (T[]) ((Object[]) Array.newInstance(r4.getComponentType(), r5));
        int r7 = 0;
        if (r3 != 1) goto L17;
        int r10 = 0;
        int r11 = 0;
    L12:
        if (r10 >= r5) goto L24;
        T r12 = r8[r10];
        if (Objects.equal(r9[0], r12) == true) goto L16;
        r6[r11] = r12;
        r11 = r11 + 1;
    L16:
        r10 = r10 + 1;
    L24:
        if (r6 != null) goto L27;
        return null;
    L27:
        if (r11 != r6.length) goto L30;
        return r6;
    L30:
        return (T[]) Arrays.copyOf(r6, r11);
    L17:
        int r13 = 0;
    L18:
        if (r7 >= r5) goto L23;
        T r14 = r8[r7];
        if (contains(r9, r14) == true) goto L22;
        r6[r13] = r14;
        r13 = r13 + 1;
    L22:
        r7 = r7 + 1;
        goto L18
    L23:
        r11 = r13;
    L32:
        return (T[]) Arrays.copyOf(r8, r8.length);
    }

    @NonNull
    @KeepForSdk
    public static <T> ArrayList<T> toArrayList(@NonNull T[] r4) {
        int r3 = r4.length;
        ArrayList<T> r5 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5.add(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }

    @NonNull
    @KeepForSdk
    public static int[] toPrimitiveArray(@Nullable Collection<Integer> r4) {
        int r3 = 0;
        if (r4 == null) goto L13;
        if (r4.isEmpty() == true) goto L13;
        int[] r5 = new int[r4.size()];
        Iterator<Integer> r6 = r4.iterator();
    L9:
        if (r6.hasNext() == false) goto L11;
        r5[r3] = r6.next().intValue();
        r3 = r3 + 1;
        goto L9
    L11:
        return r5;
    L13:
        return new int[0];
    }

    @Nullable
    @KeepForSdk
    public static Integer[] toWrapperArray(@Nullable int[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r3 = r4.length;
        Integer[] r5 = new Integer[r3];
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L8;
        r5[r6] = Integer.valueOf(r4[r6]);
        r6 = r6 + 1;
        goto L6
    L8:
        return r5;
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r4, @NonNull double[] r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L7;
        if (r6 == 0) goto L6;
        r4.append(",");
    L6:
        r4.append(r5[r6]);
        r6 = r6 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeStringArray(@NonNull StringBuilder r4, @NonNull String[] r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L7;
        if (r6 == 0) goto L6;
        r4.append(",");
    L6:
        r4.append("\"");
        r4.append(r5[r6]);
        r4.append("\"");
        r6 = r6 + 1;
        goto L3
    }

    @KeepForSdk
    public static <T> boolean contains(@NonNull T[] r4, @Nullable T r5) {
        if (r4 == null) goto L5;
        int r3 = r4.length;
    L6:
        int r6 = 0;
    L7:
        if (r6 >= r3) goto L14;
        if (Objects.equal(r4[r6], r5) == true) goto L10;
        r6 = r6 + 1;
        goto L7
    L10:
        if (r6 < 0) goto L14;
        return true;
    L14:
        return false;
    L5:
        r3 = 0;
        goto L6
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r3, @NonNull float[] r4) {
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L7;
        if (r6 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r6]);
        r6 = r6 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r3, @NonNull int[] r4) {
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L7;
        if (r6 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r6]);
        r6 = r6 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r4, @NonNull long[] r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L7;
        if (r6 == 0) goto L6;
        r4.append(",");
    L6:
        r4.append(r5[r6]);
        r6 = r6 + 1;
        goto L3
    }

    @KeepForSdk
    public static <T> void writeArray(@NonNull StringBuilder r3, @NonNull T[] r4) {
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L7;
        if (r6 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r6]);
        r6 = r6 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r3, @NonNull boolean[] r4) {
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L7;
        if (r6 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r6]);
        r6 = r6 + 1;
        goto L3
    }
}
