package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzhn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhl zzb = null;

    static {
        if (zzhj.zzu() == true) goto L5;
    L7:
        zzb = new zzhm();
        return;
    L5:
        if (zzhj.zzv() == false) goto L7;
        int r3 = zzds.zza;
        goto L7
    }

    static /* bridge */ /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        int r9 = r8 - r7;
        byte r3 = r6[r7 - 1];
        if (r9 != 0) goto L5;
        if (r3 <= (-12)) goto L27;
        return -1;
    L27:
        return r3;
    L5:
        if (r9 != 1) goto L7;
        byte r10 = r6[r7];
        if (r3 > (-12)) goto L24;
        if (r10 <= (-65)) goto L23;
        return -1;
    L23:
        return (r10 << 8) ^ r3;
    L24:
        return -1;
    L7:
        if (r9 != 2) goto L17;
        byte r11 = r6[r7];
        byte r12 = r6[r7 + 1];
        if (r3 > (-12)) goto L15;
        if (r11 > (-65)) goto L15;
        if (r12 <= (-65)) goto L14;
        return -1;
    L14:
        return (r12 << 16) ^ ((r11 << 8) ^ r3);
    L15:
        return -1;
    L17:
        throw new AssertionError();
    }

    static boolean zzb(byte[] r3) {
        return zzb.zzb(r3, 0, r3.length);
    }

    static boolean zzc(byte[] r3, int r4, int r5) {
        return zzb.zzb(r3, r4, r5);
    }
}
