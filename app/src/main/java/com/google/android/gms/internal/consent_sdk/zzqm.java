package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzqj;
import com.google.android.gms.internal.consent_sdk.zzqm;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzqm<MessageType extends zzqm<MessageType, BuilderType>, BuilderType extends zzqj<MessageType, BuilderType>> extends zzpa<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzsq zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzqm() {
        this.zzd = -1;
        this.zzc = zzsq.zzc();
    }

    static /* bridge */ /* synthetic */ boolean zzC(zzqm r3, boolean r4) {
        return zzc(r3, false);
    }

    private final int zza(zzsa r3) {
        return zzrx.zza().zzb(getClass()).zza(this);
    }

    private static final boolean zzc(zzqm r4, boolean r5) {
        byte r3 = ((Byte) r4.zzb(1, null, null)).byteValue();
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 != 0) goto L8;
        return false;
    L8:
        boolean r6 = zzrx.zza().zzb(r4.getClass()).zzh(r4);
        if (r5 == false) goto L14;
        if (true == r6) goto L12;
        zzqm r7 = null;
    L13:
        r4.zzb(2, r7, null);
        goto L14
    L12:
        r7 = r4;
    L14:
        return r6;
    }

    static zzqm zzq(Class r4) {
        Map r3 = zzb;
        zzqm r5 = (zzqm) r3.get(r4);
        if (r5 == null) goto L17;
    L9:
        if (r5 != null) goto L16;
        zzqm r6 = (zzqm) ((zzqm) zzsw.zze(r4)).zzb(6, null, null);
        if (r6 == null) goto L15;
        r3.put(r4, r6);
        return r6;
    L15:
        throw new IllegalStateException();
    L16:
        return r5;
    L17:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = (zzqm) r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzqq zzs() {
        return zzqn.zzf();
    }

    protected static zzqr zzt() {
        return zzry.zze();
    }

    static Object zzv(Method r3, Object r4, Object... r5) {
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

    protected static Object zzw(zzrq r3, String r4, Object[] r5) {
        return new zzrz(r3, r4, r5);
    }

    protected static void zzz(Class r3, zzqm r4) {
        r4.zzy();
        zzb.put(r3, r4);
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
        return zzrx.zza().zzb(r3).zzg(this, (zzqm) r4);
    }

    public final int hashCode() {
        if (zzD() == true) goto L9;
        int r3 = this.zza;
        if (r3 != 0) goto L10;
        int r4 = zzm();
        this.zza = r4;
        return r4;
    L10:
        return r3;
    L9:
        return zzm();
    }

    public final String toString() {
        return zzrs.zza(this, super.toString());
    }

    final void zzA(int r3) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final void zzB(zzpv r3) throws IOException {
        zzrx.zza().zzb(getClass()).zzf(this, zzpw.zza(r3));
    }

    final boolean zzD() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract Object zzb(int r3, Object r4, Object r5);

    @Override // com.google.android.gms.internal.consent_sdk.zzpa
    final int zzj(zzsa r4) {
        if (zzD() == false) goto L9;
        int r5 = r4.zza(this);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L9:
        int r3 = this.zzd & Integer.MAX_VALUE;
        if (r3 != Integer.MAX_VALUE) goto L17;
        int r6 = r4.zza(this);
        if (r6 < 0) goto L16;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r6;
        return r6;
    L16:
        throw new IllegalStateException("serialized size must be non-negative, was " + r6);
    L17:
        return r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final /* synthetic */ zzrq zzl() {
        return (zzqm) zzb(6, null, null);
    }

    final int zzm() {
        return zzrx.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final int zzn() {
        if (zzD() == false) goto L9;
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

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final boolean zzo() {
        return zzc(this, true);
    }

    protected final zzqj zzp() {
        return (zzqj) zzb(5, null, null);
    }

    final zzqm zzr() {
        return (zzqm) zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final /* synthetic */ zzrp zzu() {
        return (zzqj) zzb(5, null, null);
    }

    protected final void zzx() {
        zzrx.zza().zzb(getClass()).zzd(this);
        zzy();
    }

    final void zzy() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
