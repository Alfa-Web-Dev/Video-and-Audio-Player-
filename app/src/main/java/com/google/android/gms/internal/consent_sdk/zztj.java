package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zztj {
    public static Object zza(Object r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void zzb(Object r3, Class r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4.getCanonicalName()).concat(" must be set"));
    }
}
