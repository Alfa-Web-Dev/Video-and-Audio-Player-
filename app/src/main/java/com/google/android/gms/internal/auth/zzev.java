package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzet;
import com.google.android.gms.internal.auth.zzev;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzev<MessageType extends zzev<MessageType, BuilderType>, BuilderType extends zzet<MessageType, BuilderType>> extends zzdq<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzha zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzev() {
        this.zzd = -1;
        this.zzc = zzha.zza();
    }

    static zzev zzb(Class r4) {
        Map r3 = zzb;
        zzev r5 = (zzev) r3.get(r4);
        if (r5 == null) goto L17;
    L9:
        if (r5 != null) goto L16;
        zzev r6 = (zzev) ((zzev) zzhj.zze(r4)).zzn(6, null, null);
        if (r6 == null) goto L15;
        r3.put(r4, r6);
        return r6;
    L15:
        throw new IllegalStateException();
    L16:
        return r5;
    L17:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = (zzev) r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzev zzd(zzev r3, byte[] r4) throws zzfb {
        zzev r5 = zzo(r3, r4, 0, r4.length, zzel.zza);
        if (r5 == null) goto L17;
        byte r6 = ((Byte) r5.zzn(1, null, null)).byteValue();
        if (r6 == 1) goto L17;
        if (r6 == 0) goto L15;
        boolean r7 = zzgf.zza().zzb(r5.getClass()).zzi(r5);
        if (true == r7) goto L11;
        zzev r8 = null;
    L12:
        r5.zzn(2, r8, null);
        if (r7 == false) goto L15;
    L11:
        r8 = r5;
    L15:
        zzfb r9 = new zzgy(r5).zza();
        r9.zze(r5);
        throw r9;
    L17:
        return r5;
    }

    protected static zzez zzf() {
        return zzgg.zze();
    }

    static Object zzg(Method r3, Object r4, Object... r5) {
        return r3.invoke(r4, r5);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r6 = e.getCause();
        if ((r6 instanceof RuntimeException) == true) goto L14;
        if ((r6 instanceof Error) == false) goto L12;
        throw ((Error) r6);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r6);
    L14:
        throw ((RuntimeException) r6);
    }

    protected static Object zzh(zzfx r3, String r4, Object[] r5) {
        return new zzgh(r3, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", r5);
    }

    protected static void zzk(Class r3, zzev r4) {
        r4.zzj();
        zzb.put(r3, r4);
    }

    private static zzev zzo(zzev r6, byte[] r7, int r8, int r9, zzel r10) throws zzfb {
        zzev r3 = r6.zzc();
        zzgi r4 = zzgf.zza().zzb(r3.getClass());     // Catch: IOException -> L5 zzgy -> L7 zzfb -> L9 IndexOutOfBoundsException -> L11
        r4.zzg(r3, r7, 0, r9, new zzdt(r10));     // Catch: IOException -> L5 zzgy -> L7 zzfb -> L9 IndexOutOfBoundsException -> L11
        r4.zze(r3);     // Catch: IOException -> L5 zzgy -> L7 zzfb -> L9 IndexOutOfBoundsException -> L11
        return r3;
    L9:
        e = move-exception;
        e.zze(r3);
        throw e;
    L7:
        e = move-exception;
        zzfb r11 = e.zza();
        r11.zze(r3);
        throw r11;
    L5:
        e = move-exception;
        if ((e.getCause() instanceof zzfb) == true) goto L16;
        zzfb r12 = new zzfb(e);
        r12.zze(r3);
        throw r12;
    L16:
        throw ((zzfb) e.getCause());
    L11:
        zzfb r13 = zzfb.zzf();
        r13.zze(r3);
        throw r13;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L11;
        return false;
    L11:
        Class<?> r3 = getClass();
        return zzgf.zza().zzb(r3).zzh(this, (zzev) r4);
    }

    public final int hashCode() {
        if (zzm() == true) goto L9;
        int r3 = this.zza;
        if (r3 != 0) goto L10;
        int r4 = zza();
        this.zza = r4;
        return r4;
    L10:
        return r3;
    L9:
        return zza();
    }

    public final String toString() {
        return zzfz.zza(this, super.toString());
    }

    final int zza() {
        return zzgf.zza().zzb(getClass()).zza(this);
    }

    final zzev zzc() {
        return (zzev) zzn(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzfy
    public final /* synthetic */ zzfx zze() {
        return (zzev) zzn(6, null, null);
    }

    protected final void zzi() {
        zzgf.zza().zzb(getClass()).zze(this);
        zzj();
    }

    final void zzj() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzl(int r3) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean zzm() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract Object zzn(int r3, Object r4, Object r5);
}
