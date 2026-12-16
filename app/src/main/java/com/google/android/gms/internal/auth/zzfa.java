package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfa {
    static final Charset zza = null;
    static final Charset zzb = null;
    static final Charset zzc = null;
    public static final byte[] zzd = null;
    public static final ByteBuffer zze = null;
    public static final zzej zzf = null;

    static {
        zza = Charset.forName("US-ASCII");
        zzb = Charset.forName("UTF-8");
        zzc = Charset.forName("ISO-8859-1");
        byte[] r3 = new byte[0];
        zzd = r3;
        zze = ByteBuffer.wrap(r3);
        int r4 = zzej.zza;
        zzeh r5 = new zzeh(r3, 0, 0, false, null);
        r5.zza(0);     // Catch: zzfb -> L6
        zzf = r5;
        return;
    L6:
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

    static Object zzc(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("messageType");
    }

    public static String zzd(byte[] r3) {
        return new String(r3, zzb);
    }
}
