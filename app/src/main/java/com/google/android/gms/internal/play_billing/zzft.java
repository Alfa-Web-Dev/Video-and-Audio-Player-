package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public class zzft {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static {
    }

    /* synthetic */ zzft(zzfs r3) {
    }

    public static int zzb(int r3) {
        int r4 = r3 & 1;
        return (r3 >>> 1) ^ (-r4);
    }

    public static long zzc(long r3) {
        long r4 = 1 & r3;
        return (r3 >>> 1) ^ (-r4);
    }
}
