package com.google.android.gms.internal.common;

import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {
    @Nullable
    public static Object zza(Class r3, String r4, zzi... r5) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        return zzc(r3, "isIsolated", null, false, r5);
    }

    @Nullable
    public static Object zzb(String r3, String r4, ClassLoader r5, zzi... r6) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, ClassNotFoundException {
        return zzc(r5.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", null, false, r6);
    }

    @Nullable
    private static Object zzc(Class r3, String r4, @Nullable Object r5, boolean r6, zzi... r7) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        int r8 = r7.length;
        Class<?>[] r9 = new Class[r8];
        Object[] r10 = new Object[r8];
        int r11 = 0;
    L4:
        if (r11 >= r7.length) goto L7;
        zzi r12 = r7[r11];
        r12.getClass();
        r9[r11] = r12.zzc();
        r10[r11] = r7[r11].zzd();
        r11 = r11 + 1;
        goto L4
    L7:
        return r3.getDeclaredMethod(r4, r9).invoke(null, r10);
    }
}
