package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean isEmpty(@Nullable Collection<?> r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf() {
        return Collections.EMPTY_LIST;
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K r3, @NonNull V r4, @NonNull K r5, @NonNull V r6, @NonNull K r7, @NonNull V r8) {
        Map r9 = zzb(3, false);
        r9.put(r3, r4);
        r9.put(r5, r6);
        r9.put(r7, r8);
        return Collections.unmodifiableMap(r9);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOfKeyValueArrays(@NonNull K[] r4, @NonNull V[] r5) {
        int r3 = r4.length;
        int r6 = r5.length;
        if (r3 != r6) goto L17;
        if (r3 == 0) goto L16;
        int r7 = 0;
        if (r3 == 1) goto L14;
        Map r8 = zzb(r3, false);
    L9:
        if (r7 >= r4.length) goto L12;
        r8.put(r4[r7], r5[r7]);
        r7 = r7 + 1;
        goto L9
    L12:
        return Collections.unmodifiableMap(r8);
    L14:
        return Collections.singletonMap(r4[0], r5[0]);
    L16:
        return Collections.EMPTY_MAP;
    L17:
        int r9 = String.valueOf(r3).length();
        StringBuilder r10 = new StringBuilder((r9 + 44) + String.valueOf(r6).length());
        r10.append("Key and values array lengths not equal: ");
        r10.append(r3);
        r10.append(" != ");
        r10.append(r6);
        throw new IllegalArgumentException(r10.toString());
    }

    @NonNull
    @KeepForSdk
    public static <T> Set<T> mutableSetOfWithSize(int r3) {
        if (r3 != 0) goto L6;
        return new ArraySet();
    L6:
        return zza(r3, true);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T r3, @NonNull T r4, @NonNull T r5) {
        Set r6 = zza(3, false);
        r6.add(r3);
        r6.add(r4);
        r6.add(r5);
        return Collections.unmodifiableSet(r6);
    }

    private static Set zza(int r3, boolean r4) {
        if (true == r4) goto L5;
        int r5 = 256;
    L6:
        if (r3 <= r5) goto L8;
        if (true == r4) goto L11;
        float r6 = 1.0f;
    L13:
        return new HashSet(r3, r6);
    L11:
        r6 = 0.75f;
        goto L13
    L8:
        return new ArraySet(r3);
    L5:
        r5 = 128;
        goto L6
    }

    private static Map zzb(int r3, boolean r4) {
        if (r3 > 256) goto L7;
        return new ArrayMap(r3);
    L7:
        return new HashMap(r3, 1.0f);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@NonNull T r3) {
        return Collections.singletonList(r3);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@NonNull T... r3) {
        int r4 = r3.length;
        if (r4 == 0) goto L11;
        if (r4 == 1) goto L9;
        return Collections.unmodifiableList(Arrays.asList(r3));
    L9:
        return Collections.singletonList(r3[0]);
    L11:
        return Collections.EMPTY_LIST;
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K r3, @NonNull V r4, @NonNull K r5, @NonNull V r6, @NonNull K r7, @NonNull V r8, @NonNull K r9, @NonNull V r10, @NonNull K r11, @NonNull V r12, @NonNull K r13, @NonNull V r14) {
        Map r15 = zzb(6, false);
        r15.put(r3, r4);
        r15.put(r5, r6);
        r15.put(r7, r8);
        r15.put(r9, r10);
        r15.put(r11, r12);
        r15.put(r13, r14);
        return Collections.unmodifiableMap(r15);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T... r6) {
        int r3 = r6.length;
        if (r3 == 0) goto L23;
        if (r3 == 1) goto L21;
        if (r3 != 2) goto L9;
        T r4 = r6[0];
        T r7 = r6[1];
        Set r5 = zza(2, false);
        r5.add(r4);
        r5.add(r7);
        return Collections.unmodifiableSet(r5);
    L9:
        if (r3 == 3) goto L17;
        if (r3 == 4) goto L14;
        Set r8 = zza(r3, false);
        Collections.addAll(r8, r6);
        return Collections.unmodifiableSet(r8);
    L14:
        T r9 = r6[0];
        T r10 = r6[1];
        T r11 = r6[2];
        T r12 = r6[3];
        Set r13 = zza(4, false);
        r13.add(r9);
        r13.add(r10);
        r13.add(r11);
        r13.add(r12);
        return Collections.unmodifiableSet(r13);
    L17:
        return setOf(r6[0], r6[1], r6[2]);
    L21:
        return Collections.singleton(r6[0]);
    L23:
        return Collections.EMPTY_SET;
    }
}
