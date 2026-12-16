package com.google.android.gms.internal.fido;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzau extends zzaq implements Set {

    @CheckForNull
    private transient zzat zza;

    zzau() {
    }

    static int zzf(int r5) {
        int r6 = Math.max(r5, 2);
        if (r6 >= 751619276) goto L10;
        int r3 = Integer.highestOneBit(r6 - 1);
    L5:
        r3 = r3 + r3;
        if ((((double) r3) * 0.7d) < r6) goto L5;
        return r3;
    L10:
        if (r6 >= 1073741824) goto L13;
        return 1073741824;
    L13:
        throw new IllegalArgumentException("collection too large");
    }

    public static zzau zzi(Object r3, Object r4) {
        return zzk(2, new Object[]{r3, r4});
    }

    private static zzau zzk(int r13, Object... r14) {
        if (r13 == 0) goto L34;
        if (r13 == 1) goto L31;
        int r3 = zzf(r13);
        Object[] r6 = new Object[r3];
        int r7 = r3 - 1;
        int r4 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r4 >= r13) goto L19;
        Object r9 = r14[r4];
        if (r9 == null) goto L18;
        int r10 = r9.hashCode();
        int r11 = zzap.zza(r10);
    L10:
        int r12 = r11 & r7;
        Object r15 = r6[r12];
        if (r15 == null) goto L12;
        if (r15.equals(r9) == true) goto L16;
        r11 = r11 + 1;
    L16:
        r4 = r4 + 1;
        goto L6
    L12:
        r14[r8] = r9;
        r6[r12] = r9;
        r5 = r5 + r10;
        r8 = r8 + 1;
        goto L16
    L18:
        throw new NullPointerException("at index " + r4);
    L19:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L24;
        Object r16 = r14[0];
        r16.getClass();
        return new zzay(r16);
    L24:
        if (zzf(r8) < (r3 / 2)) goto L30;
        if (r8 > 0) goto L28;
        r14 = Arrays.copyOf(r14, r8);
    L28:
        return new zzax(r14, r5, r6, r7, r8);
    L30:
        return zzk(r8, r14);
    L31:
        Object r17 = r14[0];
        r17.getClass();
        return new zzay(r17);
    L34:
        return zzax.zza;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzau) == true) goto L8;
    L15:
        if (r5 != this) goto L18;
        return true;
    L18:
        if ((r5 instanceof Set) == false) goto L26;
        Set r6 = (Set) r5;
        if (size() != r6.size()) goto L26;
        if (containsAll(r6) == true) goto L25;
        return false;
    L25:
        return true;
    L26:
        return false;
    L8:
        if (zzj() == false) goto L15;
        if (((zzau) r5).zzj() == false) goto L15;
        if (hashCode() == r5.hashCode()) goto L15;
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator r3 = iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L10;
        Object r5 = r3.next();
        if (r5 == null) goto L8;
        int r6 = r5.hashCode();
    L9:
        r4 = r4 + r6;
        goto L4
    L8:
        r6 = 0;
        goto L9
    L10:
        return r4;
    }

    @Override // com.google.android.gms.internal.fido.zzaq, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    public abstract zzaz zzd();

    public final zzat zzg() {
        zzat r3 = this.zza;
        if (r3 != null) goto L6;
        zzat r4 = zzh();
        this.zza = r4;
        return r4;
    L6:
        return r3;
    }

    zzat zzh() {
        Object[] r3 = toArray();
        int r4 = zzat.zzd;
        return zzat.zzg(r3, r3.length);
    }

    boolean zzj() {
        return false;
    }
}
