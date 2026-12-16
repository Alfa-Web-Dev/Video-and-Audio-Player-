package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzmf;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzmf<MessageType extends zzmf<MessageType, BuilderType>, BuilderType extends zzmb<MessageType, BuilderType>> extends zzks<MessageType, BuilderType> {
    private static final Map zzd = null;
    private int zzb;
    protected zzoj zzc;

    static {
        zzd = new ConcurrentHashMap();
    }

    public zzmf() {
        this.zzb = -1;
        this.zzc = zzoj.zza();
    }

    private final int zzc(zznx r3) {
        return zznu.zza().zzb(getClass()).zze(this);
    }

    static zzmf zzco(Class r4) {
        Map r3 = zzd;
        zzmf r5 = (zzmf) r3.get(r4);
        if (r5 == null) goto L17;
    L9:
        if (r5 != null) goto L16;
        zzmf r6 = (zzmf) ((zzmf) zzop.zzc(r4)).zzl(6, null, null);
        if (r6 == null) goto L15;
        r3.put(r4, r6);
        return r6;
    L15:
        throw new IllegalStateException();
    L16:
        return r5;
    L17:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = (zzmf) r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static void zzcp(Class r3, zzmf r4) {
        r4.zzcg();
        zzd.put(r3, r4);
    }

    protected static Object zzcq(zznm r3, String r4, Object[] r5) {
        return new zznw(r3, r4, r5);
    }

    static Object zzcr(Method r3, Object r4, Object... r5) {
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

    protected static zzmm zzcs() {
        return zzmg.zzd();
    }

    protected static zzmn zzct() {
        return zzna.zze();
    }

    protected static zzmn zzcu(zzmn r3) {
        int r4 = r3.size();
        return r3.zzd(r4 + r4);
    }

    protected static zzmo zzcv() {
        return zznv.zzd();
    }

    protected static zzmo zzcw(zzmo r3) {
        int r4 = r3.size();
        return r3.zzg(r4 + r4);
    }

    static /* synthetic */ boolean zzcx(zzmf r3, boolean r4) {
        return zzd(r3, false);
    }

    private static final boolean zzd(zzmf r4, boolean r5) {
        byte r3 = ((Byte) r4.zzl(1, null, null)).byteValue();
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 != 0) goto L8;
        return false;
    L8:
        boolean r6 = zznu.zza().zzb(r4.getClass()).zzk(r4);
        if (r5 == false) goto L14;
        if (true == r6) goto L12;
        zzmf r7 = null;
    L13:
        r4.zzl(2, r7, null);
        goto L14
    L12:
        r7 = r4;
    L14:
        return r6;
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
        return zznu.zza().zzb(r3).zzb(this, (zzmf) r4);
    }

    public final int hashCode() {
        if (zzcf() == true) goto L9;
        int r3 = this.zza;
        if (r3 != 0) goto L10;
        int r4 = zzci();
        this.zza = r4;
        return r4;
    L10:
        return r3;
    L9:
        return zzci();
    }

    public final String toString() {
        return zzno.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zznm
    public final void zzcB(zzlm r3) throws IOException {
        zznu.zza().zzb(getClass()).zzf(this, zzln.zza(r3));
    }

    @Override // com.google.android.gms.internal.measurement.zznm
    public final /* synthetic */ zznl zzcC() {
        return (zzmb) zzl(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zznn
    public final boolean zzcD() {
        return zzd(this, true);
    }

    @Override // com.google.android.gms.internal.measurement.zznn
    public final /* synthetic */ zznm zzcE() {
        return (zzmf) zzl(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzks
    final int zzcd(zznx r5) {
        if (zzcf() == false) goto L9;
        int r6 = r5.zze(this);
        if (r6 < 0) goto L7;
        return r6;
    L7:
        StringBuilder r3 = new StringBuilder(String.valueOf(r6).length() + 42);
        r3.append("serialized size must be non-negative, was ");
        r3.append(r6);
        throw new IllegalStateException(r3.toString());
    L9:
        int r4 = this.zzb & Integer.MAX_VALUE;
        if (r4 != Integer.MAX_VALUE) goto L17;
        int r7 = r5.zze(this);
        if (r7 < 0) goto L15;
        this.zzb = (this.zzb & Integer.MIN_VALUE) | r7;
        return r7;
    L15:
        StringBuilder r8 = new StringBuilder(String.valueOf(r7).length() + 42);
        r8.append("serialized size must be non-negative, was ");
        r8.append(r7);
        throw new IllegalStateException(r8.toString());
    L17:
        return r4;
    }

    final boolean zzcf() {
        if ((this.zzb & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    final void zzcg() {
        this.zzb &= Integer.MAX_VALUE;
    }

    final zzmf zzch() {
        return (zzmf) zzl(4, null, null);
    }

    final int zzci() {
        return zznu.zza().zzb(getClass()).zzc(this);
    }

    protected final void zzcj() {
        zznu.zza().zzb(getClass()).zzj(this);
        zzcg();
    }

    protected final zzmb zzck() {
        return (zzmb) zzl(5, null, null);
    }

    public final zzmb zzcl() {
        zzmb r3 = (zzmb) zzl(5, null, null);
        r3.zzbd(this);
        return r3;
    }

    final void zzcm(int r3) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zznm
    public final int zzcn() {
        if (zzcf() == false) goto L9;
        int r3 = zzc(null);
        if (r3 < 0) goto L7;
        return r3;
    L7:
        StringBuilder r4 = new StringBuilder(String.valueOf(r3).length() + 42);
        r4.append("serialized size must be non-negative, was ");
        r4.append(r3);
        throw new IllegalStateException(r4.toString());
    L9:
        int r5 = this.zzb & Integer.MAX_VALUE;
        if (r5 == Integer.MAX_VALUE) goto L12;
        return r5;
    L12:
        int r6 = zzc(null);
        if (r6 < 0) goto L16;
        this.zzb = (this.zzb & Integer.MIN_VALUE) | r6;
        return r6;
    L16:
        StringBuilder r7 = new StringBuilder(String.valueOf(r6).length() + 42);
        r7.append("serialized size must be non-negative, was ");
        r7.append(r6);
        throw new IllegalStateException(r7.toString());
    }

    protected abstract Object zzl(int r3, Object r4, Object r5);
}
