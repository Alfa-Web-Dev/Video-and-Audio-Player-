package com.google.android.gms.internal.cast;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfl extends zzfd implements Set {

    @CheckForNull
    private transient zzfh zza;

    zzfl() {
    }

    static int zzh(int r5) {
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

    public static zzfl zzj(Collection r3) {
        Object[] r4 = r3.toArray();
        return zzm(r4.length, r4);
    }

    public static zzfl zzk() {
        return zzfu.zza;
    }

    private static zzfl zzm(int r13, Object... r14) {
        if (r13 == 0) goto L31;
        if (r13 == 1) goto L28;
        int r3 = zzh(r13);
        Object[] r6 = new Object[r3];
        int r7 = r3 - 1;
        int r4 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r4 >= r13) goto L15;
        Object r9 = r14[r4];
        zzfn.zza(r9, r4);
        int r10 = r9.hashCode();
        int r11 = zzfa.zza(r10);
    L8:
        int r12 = r11 & r7;
        Object r15 = r6[r12];
        if (r15 == null) goto L10;
        if (r15.equals(r9) == true) goto L14;
        r11 = r11 + 1;
    L14:
        r4 = r4 + 1;
        goto L6
    L10:
        r14[r8] = r9;
        r6[r12] = r9;
        r5 = r5 + r10;
        r8 = r8 + 1;
        goto L14
    L15:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L20;
        Object r16 = r14[0];
        r16.getClass();
        return new zzfw(r16);
    L20:
        if (zzh(r8) < (r3 / 2)) goto L22;
        int r17 = r14.length;
        if (r8 >= ((r17 >> 1) + (r17 >> 2))) goto L27;
        r14 = Arrays.copyOf(r14, r8);
    L27:
        return new zzfu(r14, r5, r6, r7, r8);
    L22:
        return zzm(r8, r14);
    L28:
        Object r18 = r14[0];
        r18.getClass();
        return new zzfw(r18);
    L31:
        return zzfu.zza;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzfl) == true) goto L8;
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
        if (zzl() == false) goto L15;
        if (((zzfl) r5).zzl() == false) goto L15;
        if (hashCode() == r5.hashCode()) goto L15;
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzfv.zza(this);
    }

    @Override // com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zze();
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    public zzfh zzd() {
        zzfh r3 = this.zza;
        if (r3 != null) goto L6;
        zzfh r4 = zzi();
        this.zza = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    public abstract zzfx zze();

    zzfh zzi() {
        Object[] r3 = toArray();
        int r4 = zzfh.zzd;
        return zzfh.zzi(r3, r3.length);
    }

    boolean zzl() {
        return false;
    }
}
