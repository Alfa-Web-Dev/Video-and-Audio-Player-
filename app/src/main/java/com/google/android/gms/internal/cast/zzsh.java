package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.zzse;
import com.google.android.gms.internal.cast.zzsh;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzsh<MessageType extends zzsh<MessageType, BuilderType>, BuilderType extends zzse<MessageType, BuilderType>> extends zzqz<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzus zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzsh() {
        this.zzd = -1;
        this.zzc = zzus.zzc();
    }

    protected static zzsp zzA(zzsp r3) {
        int r4 = r3.size();
        if (r4 != 0) goto L5;
        int r5 = 10;
    L7:
        return r3.zzg(r5);
    L5:
        r5 = r4 + r4;
        goto L7
    }

    static Object zzC(Method r3, Object r4, Object... r5) {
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

    protected static Object zzD(zztp r3, String r4, Object[] r5) {
        return new zztz(r3, r4, r5);
    }

    protected static void zzG(Class r3, zzsh r4) {
        r4.zzF();
        zzb.put(r3, r4);
    }

    private final int zza(zzua r3) {
        if (r3 != null) goto L6;
        Class<?> r4 = getClass();
        return zztx.zza().zzb(r4).zza(this);
    L6:
        return r3.zza(this);
    }

    static zzsh zzv(Class r4) {
        Map r3 = zzb;
        zzsh r5 = (zzsh) r3.get(r4);
        if (r5 == null) goto L17;
    L9:
        if (r5 != null) goto L16;
        zzsh r6 = (zzsh) ((zzsh) zzvb.zze(r4)).zzb(6, null, null);
        if (r6 == null) goto L15;
        r3.put(r4, r6);
        return r6;
    L15:
        throw new IllegalStateException();
    L16:
        return r5;
    L17:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = (zzsh) r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzsm zzx() {
        return zzsi.zze();
    }

    protected static zzso zzy() {
        return zzte.zze();
    }

    protected static zzsp zzz() {
        return zzty.zzd();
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
        return zztx.zza().zzb(r3).zzg(this, (zzsh) r4);
    }

    public final int hashCode() {
        if (zzJ() == true) goto L9;
        int r3 = this.zza;
        if (r3 != 0) goto L10;
        int r4 = zzr();
        this.zza = r4;
        return r4;
    L10:
        return r3;
    L9:
        return zzr();
    }

    public final String toString() {
        return zztr.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.cast.zztp
    public final /* synthetic */ zzto zzB() {
        return (zzse) zzb(5, null, null);
    }

    protected final void zzE() {
        zztx.zza().zzb(getClass()).zzd(this);
        zzF();
    }

    final void zzF() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzH(int r3) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.cast.zztp
    public final void zzI(zzru r3) throws IOException {
        zztx.zza().zzb(getClass()).zzf(this, zzrv.zza(r3));
    }

    final boolean zzJ() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract Object zzb(int r3, Object r4, Object r5);

    @Override // com.google.android.gms.internal.cast.zzqz
    final int zzp(zzua r4) {
        if (zzJ() == false) goto L9;
        int r5 = zza(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L9:
        int r3 = this.zzd & Integer.MAX_VALUE;
        if (r3 == Integer.MAX_VALUE) goto L12;
        return r3;
    L12:
        int r6 = zza(r4);
        if (r6 < 0) goto L17;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r6;
        return r6;
    L17:
        throw new IllegalStateException("serialized size must be non-negative, was " + r6);
    }

    final int zzr() {
        return zztx.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.cast.zztq
    public final /* synthetic */ zztp zzs() {
        return (zzsh) zzb(6, null, null);
    }

    @Override // com.google.android.gms.internal.cast.zztp
    public final int zzt() {
        if (zzJ() == false) goto L9;
        int r3 = zza(null);
        if (r3 < 0) goto L8;
        return r3;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r3);
    L9:
        int r4 = this.zzd & Integer.MAX_VALUE;
        if (r4 == Integer.MAX_VALUE) goto L12;
        return r4;
    L12:
        int r5 = zza(null);
        if (r5 < 0) goto L17;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r5;
        return r5;
    L17:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    }

    protected final zzse zzu() {
        return (zzse) zzb(5, null, null);
    }

    final zzsh zzw() {
        return (zzsh) zzb(4, null, null);
    }
}
