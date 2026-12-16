package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzrm implements Iterable, Serializable {
    private static final Comparator zza = null;
    public static final zzrm zzb = null;
    private static final zzrl zzd = null;
    private int zzc;

    static {
        zzb = new zzrj(zzsq.zzd);
        int r3 = zzrb.zza;
        zzd = new zzrl(null);
        zza = new zzre();
    }

    zzrm() {
        this.zzc = 0;
    }

    static int zzj(int r3, int r4, int r5) {
        if (((r5 - r4) | r4) < 0) goto L6;
        return r4;
    L6:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    }

    public abstract boolean equals(Object r3);

    public final int hashCode() {
        int r3 = this.zzc;
        if (r3 != 0) goto L8;
        int r4 = zzd();
        r3 = zze(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.zzc = r3;
    L8:
        return r3;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzrd(this);
    }

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        Integer r5 = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r6 = zzup.zza(this);
    L7:
        return String.format(r3, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{r4, r5, r6});
    L5:
        r6 = zzup.zza(zzf(0, 47)).concat("...");
        goto L7
    }

    public abstract byte zza(int r3);

    abstract byte zzb(int r3);

    public abstract int zzd();

    protected abstract int zze(int r3, int r4, int r5);

    public abstract zzrm zzf(int r3, int r4);

    protected abstract String zzg(Charset r3);

    abstract void zzh(zzrc r3) throws IOException;

    public abstract boolean zzi();

    protected final int zzk() {
        return this.zzc;
    }

    public final String zzl(Charset r3) {
        if (zzd() != 0) goto L7;
        return "";
    L7:
        return zzg(r3);
    }
}
