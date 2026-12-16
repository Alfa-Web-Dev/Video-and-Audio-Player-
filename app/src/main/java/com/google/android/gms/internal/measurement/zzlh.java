package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzlh implements Iterable, Serializable {
    public static final zzlh zzb = null;
    private int zza;

    static {
        zzb = new zzlg(zzmp.zzb);
        int r3 = zzkv.zza;
    }

    zzlh() {
        this.zza = 0;
    }

    public static zzlh zzh(byte[] r3, int r4, int r5) {
        zzj(r4, r4 + r5, r3.length);
        byte[] r6 = new byte[r5];
        System.arraycopy(r3, r4, r6, 0, r5);
        return new zzlg(r6);
    }

    static int zzj(int r3, int r4, int r5) {
        int r6 = r4 - r3;
        if ((((r3 | r4) | r6) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L10;
        if (r4 >= r3) goto L8;
        int r7 = String.valueOf(r3).length();
        StringBuilder r8 = new StringBuilder((r7 + 44) + String.valueOf(r4).length());
        r8.append("Beginning index larger than ending index: ");
        r8.append(r3);
        r8.append(", ");
        r8.append(r4);
        throw new IndexOutOfBoundsException(r8.toString());
    L8:
        int r9 = String.valueOf(r4).length();
        StringBuilder r10 = new StringBuilder((r9 + 15) + String.valueOf(r5).length());
        r10.append("End index: ");
        r10.append(r4);
        r10.append(" >= ");
        r10.append(r5);
        throw new IndexOutOfBoundsException(r10.toString());
    L10:
        StringBuilder r11 = new StringBuilder(String.valueOf(r3).length() + 21);
        r11.append("Beginning index: ");
        r11.append(r3);
        r11.append(" < 0");
        throw new IndexOutOfBoundsException(r11.toString());
    L12:
        return r6;
    }

    public abstract boolean equals(Object r3);

    public final int hashCode() {
        int r3 = this.zza;
        if (r3 != 0) goto L8;
        int r4 = zzc();
        r3 = zzg(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.zza = r3;
    L8:
        return r3;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzla(this);
    }

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        Integer r5 = Integer.valueOf(zzc());
        if (zzc() > 50) goto L5;
        String r6 = zzog.zza(this);
    L7:
        return String.format(r3, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{r4, r5, r6});
    L5:
        r6 = zzog.zza(zze(0, 47)).concat("...");
        goto L7
    }

    public abstract byte zza(int r3);

    abstract byte zzb(int r3);

    public abstract int zzc();

    public abstract zzlh zze(int r3, int r4);

    abstract void zzf(zzkz r3) throws IOException;

    protected abstract int zzg(int r3, int r4, int r5);

    protected final int zzi() {
        return this.zza;
    }
}
