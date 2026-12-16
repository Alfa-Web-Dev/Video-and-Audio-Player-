package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzgl;
import com.google.android.gms.internal.play_billing.zzgp;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgp<MessageType extends zzgp<MessageType, BuilderType>, BuilderType extends zzgl<MessageType, BuilderType>> extends zzfa<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzir zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzgp() {
        this.zzd = -1;
        this.zzc = zzir.zzc();
    }

    protected static void zzB(Class r3, zzgp r4) {
        r4.zzA();
        zzb.put(r3, r4);
    }

    static /* bridge */ /* synthetic */ boolean zzE(zzgp r3, boolean r4) {
        return zzc(r3, false);
    }

    private final int zza(zzib r3) {
        return zzhy.zza().zzb(getClass()).zza(this);
    }

    private static zzgp zzb(zzgp r6, byte[] r7, int r8, int r9, zzgc r10) throws zzhb {
        if (r9 != 0) goto L4;
        return r6;
    L4:
        zzgp r3 = r6.zzs();
        zzib r4 = zzhy.zza().zzb(r3.getClass());     // Catch: IndexOutOfBoundsException -> L7 IOException -> L9 zzip -> L16 zzhb -> L19
        r4.zzh(r3, r7, 0, r9, new zzfd(r10));     // Catch: IndexOutOfBoundsException -> L7 IOException -> L9 zzip -> L16 zzhb -> L19
        r4.zzf(r3);     // Catch: IndexOutOfBoundsException -> L7 IOException -> L9 zzip -> L16 zzhb -> L19
        return r3;
    L19:
        e = move-exception;
        throw e;
    L16:
        e = move-exception;
        throw e.zza();
    L9:
        e = move-exception;
        if ((e.getCause() instanceof zzhb) == false) goto L15;
        throw ((zzhb) e.getCause());
    L15:
        throw new zzhb(e);
    L8:
        throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private static final boolean zzc(zzgp r4, boolean r5) {
        byte r3 = ((Byte) r4.zzd(1, null, null)).byteValue();
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 != 0) goto L8;
        return false;
    L8:
        boolean r6 = zzhy.zza().zzb(r4.getClass()).zzk(r4);
        if (r5 == false) goto L14;
        if (true == r6) goto L12;
        zzgp r7 = null;
    L13:
        r4.zzd(2, r7, null);
        goto L14
    L12:
        r7 = r4;
    L14:
        return r6;
    }

    static zzgp zzr(Class r4) {
        Map r3 = zzb;
        zzgp r5 = (zzgp) r3.get(r4);
        if (r5 == null) goto L17;
    L9:
        if (r5 != null) goto L16;
        zzgp r6 = (zzgp) ((zzgp) zzix.zze(r4)).zzd(6, null, null);
        if (r6 == null) goto L15;
        r3.put(r4, r6);
        return r6;
    L15:
        throw new IllegalStateException();
    L16:
        return r5;
    L17:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = (zzgp) r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzgp zzt(zzgp r3, byte[] r4) throws zzhb {
        int r5 = r4.length;
        int r6 = zzgc.zzb;
        int r7 = zzfc.zza;
        zzgp r8 = zzb(r3, r4, 0, r5, zzgc.zza);
        if (r8 != null) goto L5;
    L9:
        return r8;
    L5:
        if (zzc(r8, true) == true) goto L9;
        throw new zzip(r8).zza();
    }

    protected static zzgt zzu() {
        return zzgq.zzf();
    }

    protected static zzgu zzv() {
        return zzhz.zze();
    }

    static Object zzx(Method r3, Object r4, Object... r5) {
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

    protected static Object zzy(zzhr r3, String r4, Object[] r5) {
        return new zzia(r3, r4, r5);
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
        return zzhy.zza().zzb(r3).zzj(this, (zzgp) r4);
    }

    public final int hashCode() {
        if (zzF() == true) goto L9;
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
        return zzht.zza(this, super.toString());
    }

    final void zzA() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzC(int r3) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final void zzD(zzfx r3) throws IOException {
        zzhy.zza().zzb(getClass()).zzi(this, zzfy.zza(r3));
    }

    final boolean zzF() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract Object zzd(int r3, Object r4, Object r5);

    @Override // com.google.android.gms.internal.play_billing.zzfa
    final int zzi(zzib r4) {
        if (zzF() == false) goto L9;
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

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final /* synthetic */ zzhr zzl() {
        return (zzgp) zzd(6, null, null);
    }

    final int zzm() {
        return zzhy.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final int zzn() {
        if (zzF() == false) goto L9;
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

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final boolean zzo() {
        return zzc(this, true);
    }

    protected final zzgl zzp() {
        return (zzgl) zzd(5, null, null);
    }

    public final zzgl zzq() {
        zzgl r3 = (zzgl) zzd(5, null, null);
        r3.zzh(this);
        return r3;
    }

    final zzgp zzs() {
        return (zzgp) zzd(4, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhr
    public final /* synthetic */ zzhq zzw() {
        return (zzgl) zzd(5, null, null);
    }

    protected final void zzz() {
        zzhy.zza().zzb(getClass()).zzf(this);
        zzA();
    }
}
