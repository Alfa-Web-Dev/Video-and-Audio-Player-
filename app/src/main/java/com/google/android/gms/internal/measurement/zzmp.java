package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmp {
    static final Charset zza = null;
    public static final byte[] zzb = null;

    static {
        Charset.forName("US-ASCII");
        zza = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] r3 = new byte[0];
        zzb = r3;
        ByteBuffer.wrap(r3);
        int r4 = zzlj.zza;
        new zzli(r3, 0, 0, false, null).zza(0);     // Catch: zzmr -> L5
        return;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    static Object zza(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("messageType");
    }

    public static int zzb(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    static int zzc(int r3, byte[] r4, int r5, int r6) {
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L5;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L3
    L5:
        return r3;
    }

    static boolean zzd(zznm r3) {
        if ((r3 instanceof zzkt) == true) goto L7;
        return false;
    L7:
        throw null;
    }
}
