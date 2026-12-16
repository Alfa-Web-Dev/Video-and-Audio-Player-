package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfp implements Iterable, Serializable {
    public static final zzfp zza = null;
    private int zzb;

    static {
        zza = new zzfn(zzgv.zza);
        int r3 = zzfc.zza;
    }

    zzfp() {
        this.zzb = 0;
    }

    static int zzj(int r3, int r4, int r5) {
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

    public static zzfp zzk(byte[] r3, int r4, int r5) {
        int r6 = r4 + r5;
        zzj(r4, r6, r3.length);     // Catch: zzhb -> L5
        byte[] r7 = new byte[r5];     // Catch: zzhb -> L5
        System.arraycopy(r3, r4, r7, 0, r5);     // Catch: zzhb -> L5
        return new zzfn(r7);
    L5:
        e = move-exception;
        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
    }

    static /* bridge */ /* synthetic */ boolean zzl(byte[] r3, int r4, byte[] r5, int r6, int r7) {
        int r8 = r4 + r7;
        zzj(r4, r8, r3.length);
        zzj(r6, r7 + r6, r5.length);
    L3:
        if (r4 >= r8) goto L9;
        if (r3[r4] != r5[r6]) goto L6;
        r4 = r4 + 1;
        r6 = r6 + 1;
        goto L3
    L6:
        return false;
    L9:
        return true;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzfp) == true) goto L8;
        return false;
    L8:
        zzfp r6 = (zzfp) r5;
        int r3 = zzd();
        if (r3 == r6.zzd()) goto L11;
        return false;
    L11:
        if (r3 == 0) goto L19;
        int r4 = this.zzb;
        int r7 = r6.zzb;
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
        int r3 = this.zzb;
        if (r3 != 0) goto L8;
        int r4 = zzd();
        r3 = zzc(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.zzb = r3;
    L8:
        return r3;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzfh(this);
    }

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        Integer r5 = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r6 = zzio.zza(zzm());
    L7:
        return String.format(r3, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{r4, r5, r6});
    L5:
        r6 = zzio.zza(zze(0, 47).zzm()).concat("...");
        goto L7
    }

    abstract byte zza(int r3);

    protected abstract int zzc(int r3, int r4, int r5);

    public abstract int zzd();

    public abstract zzfp zze(int r3, int r4);

    protected abstract void zzf(byte[] r3, int r4, int r5, int r6);

    abstract void zzg(zzfg r3) throws IOException;

    protected abstract boolean zzh(zzfp r3);

    public final byte[] zzm() {
        int r3 = zzd();
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        zzf(r4, 0, 0, r3);
        return r4;
    L5:
        return zzgv.zza;
    }
}
