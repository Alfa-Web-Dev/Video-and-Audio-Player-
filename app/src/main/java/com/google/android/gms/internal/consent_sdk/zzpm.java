package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzpm implements Iterable, Serializable {
    public static final zzpm zzb = null;
    private int zza;

    static {
        zzb = new zzpk(zzqs.zzb);
        int r3 = zzpc.zza;
    }

    zzpm() {
        this.zza = 0;
    }

    static int zzi(int r3, int r4, int r5) {
        if (((r5 - 47) | 47) < 0) goto L6;
        return 47;
    L6:
        throw new IndexOutOfBoundsException("End index: 47 >= " + r5);
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzpm) == true) goto L8;
        return false;
    L8:
        zzpm r6 = (zzpm) r5;
        int r3 = zzd();
        if (r3 == r6.zzd()) goto L11;
        return false;
    L11:
        if (r3 == 0) goto L19;
        int r4 = this.zza;
        int r7 = r6.zza;
        if (r4 == 0) goto L18;
        if (r7 == 0) goto L18;
        if (r4 == r7) goto L18;
        return false;
    L18:
        return zzh(r6);
    L19:
        return true;
    }

    public final int hashCode() {
        int r3 = this.zza;
        if (r3 != 0) goto L8;
        int r4 = zzd();
        r3 = zze(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.zza = r3;
    L8:
        return r3;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzpf(this);
    }

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        Integer r5 = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r6 = zzsk.zza(this);
    L7:
        return String.format(r3, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{r4, r5, r6});
    L5:
        r6 = zzsk.zza(zzf(0, 47)).concat("...");
        goto L7
    }

    public abstract byte zza(int r3);

    abstract byte zzb(int r3);

    public abstract int zzd();

    protected abstract int zze(int r3, int r4, int r5);

    public abstract zzpm zzf(int r3, int r4);

    abstract void zzg(zzpe r3) throws IOException;

    protected abstract boolean zzh(zzpm r3);
}
