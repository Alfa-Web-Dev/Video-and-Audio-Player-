package com.google.android.gms.internal.consent_sdk;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqs {
    static final Charset zza = null;
    public static final byte[] zzb = null;

    static {
        zza = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] r3 = new byte[0];
        zzb = r3;
        ByteBuffer.wrap(r3);
        int r4 = zzpp.zza;
        new zzpn(r3, 0, 0, false, null).zza(0);     // Catch: zzqu -> L5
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
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L5;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L3
    L5:
        return r3;
    }
}
