package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzef implements Iterable, Serializable {
    private static final Comparator zza = null;
    public static final zzef zzb = null;
    private static final zzee zzd = null;
    private int zzc;

    static {
        zzb = new zzec(zzfa.zzd);
        int r3 = zzds.zza;
        zzd = new zzee(null);
        zza = new zzdx();
    }

    zzef() {
        this.zzc = 0;
    }

    static int zzi(int r3, int r4, int r5) {
        int r6 = r4 - r3;
        if ((((r3 | r4) | r6) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r6;
    }

    public static zzef zzk(byte[] r3, int r4, int r5) {
        zzi(r4, r4 + r5, r3.length);
        byte[] r6 = new byte[r5];
        System.arraycopy(r3, r4, r6, 0, r5);
        return new zzec(r6);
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
        return new zzdw(this);
    }

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        Integer r5 = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r6 = zzgx.zza(this);
    L7:
        return String.format(r3, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{r4, r5, r6});
    L5:
        r6 = zzgx.zza(zzf(0, 47)).concat("...");
        goto L7
    }

    public abstract byte zza(int r3);

    abstract byte zzb(int r3);

    public abstract int zzd();

    protected abstract int zze(int r3, int r4, int r5);

    public abstract zzef zzf(int r3, int r4);

    protected abstract String zzg(Charset r3);

    public abstract boolean zzh();

    protected final int zzj() {
        return this.zzc;
    }

    public final String zzl(Charset r3) {
        if (zzd() != 0) goto L7;
        return "";
    L7:
        return zzg(r3);
    }
}
