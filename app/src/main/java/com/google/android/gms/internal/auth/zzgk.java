package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzgk {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb = null;
    private static final zzgz zzc = null;
    private static final zzgz zzd = null;

    static {
        zzgz r3 = null;
        Class<?> r4 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L5
    L6:
        zzb = r4;
        Class<?> r5 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L9
    L10:
        if (r5 != null) goto L17;
    L14:
        zzc = r3;
        zzd = new zzhb();
        return;
    L17:
        r3 = (zzgz) r5.getConstructor(null).newInstance(null);     // Catch: Throwable -> L16
    L9:
        r5 = null;
    L5:
        r4 = null;
        goto L6
    }

    public static zzgz zza() {
        return zzc;
    }

    public static zzgz zzb() {
        return zzd;
    }

    static Object zzc(Object r3, int r4, int r5, Object r6, zzgz r7) {
        if (r6 != null) goto L4;
        r6 = r7.zza(r3);
    L4:
        r7.zzd(r6, r4, r5);
        return r6;
    }

    static void zzd(zzgz r3, Object r4, Object r5) {
        r3.zzf(r4, r3.zzc(r3.zzb(r4), r3.zzb(r5)));
    }

    public static void zze(Class r3) {
        if (zzev.class.isAssignableFrom(r3) == true) goto L11;
        Class r4 = zzb;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.isAssignableFrom(r3) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    static boolean zzf(Object r3, Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
    L9:
        return false;
    L7:
        if (r3.equals(r4) == false) goto L9;
        return true;
    }
}
