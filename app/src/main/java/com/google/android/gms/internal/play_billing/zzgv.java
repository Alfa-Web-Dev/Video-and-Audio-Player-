package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgv {
    public static final byte[] zza = null;

    static {
        byte[] r3 = new byte[0];
        zza = r3;
        ByteBuffer.wrap(r3);
        int r4 = zzft.zza;
        new zzfr(r3, 0, 0, false, null).zza(0);     // Catch: zzhb -> L5
        return;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static int zza(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    static int zzb(int r3, byte[] r4, int r5, int r6) {
        int r7 = r5;
    L4:
        if (r7 >= (r5 + r6)) goto L6;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L4
    L6:
        return r3;
    }
}
