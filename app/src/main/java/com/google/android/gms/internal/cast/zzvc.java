package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzvc {
    zzvc() {
    }

    abstract int zza(int r3, byte[] r4, int r5, int r6);

    final boolean zzb(byte[] r3, int r4, int r5) {
        if (zza(0, r3, 0, r5) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
