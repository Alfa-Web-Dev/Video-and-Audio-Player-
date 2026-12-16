package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcu<V> extends zzcv<V> {

    final class zza {
        static final zza zza = null;
        static final zza zzb = null;
        final boolean zzc;
        final Throwable zzd;

        static {
            if (zzcv.zzc == false) goto L6;
            zzb = null;
            zza = null;
            return;
        L6:
            zzb = new zza(false, null);
            zza = new zza(true, null);
        }

        zza(boolean r3, Throwable r4) {
            this.zzc = r3;
            this.zzd = r4;
        }
    }

    final class zzb<V> implements Runnable {
        final zzcu<V> zza;
        final zzdk<? extends V> zzb;

        zzb(zzcu r3, zzdk r4) {
            this.zza = r3;
            this.zzb = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.zza.valueField != this) goto L10;
            zzdk<? extends V> r3 = this.zzb;
            if (zzcv.zzq(this.zza, this, zzcu.zza(r3)) == false) goto L9;
            zzcu.zzf(this.zza, false);
            return;
        L9:
            return;
        }
    }

    final class zzc {
        static final zzc zza = null;
        final Throwable zzb;

        static {
            final String r3 = "Failure occurred while trying to finish a future.";
            zza = new zzc(new AnonymousClass1(r3));
        }

        zzc(Throwable r3) {
            r3.getClass();
            this.zzb = r3;
        }
    }

    final class zzd {
        static final zzd zza = null;
        zzd next;
        final Runnable zzb;
        final Executor zzc;

        static {
            zza = new zzd();
        }

        zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        zzd(Runnable r3, Executor r4) {
            this.zzb = r3;
            this.zzc = r4;
        }
    }

    interface zze<V> extends zzdk<V> {
    }

    protected zzcu() {
    }

    static /* bridge */ /* synthetic */ Object zza(zzdk r3) {
        return zzr(r3);
    }

    static Object zzc(Object r3) throws ExecutionException {
        if ((r3 instanceof zza) == false) goto L5;
        CancellationException r4 = new CancellationException("Task was cancelled.");
        r4.initCause(((zza) r3).zzd);
        throw r4;
    L5:
        if ((r3 instanceof zzc) == true) goto L11;
        if (r3 != zzcv.zza) goto L14;
        return null;
    L14:
        return r3;
    L11:
        throw new ExecutionException(((zzc) r3).zzb);
    }

    static /* bridge */ /* synthetic */ void zzf(zzcu r3, boolean r4) {
        zzu(r3, false);
    }

    static boolean zzh(Object r3) {
        if ((r3 instanceof zzb) == true) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Object zzr(zzdk r7) {
        if ((r7 instanceof zze) == false) goto L15;
        Object r8 = ((zzcu) r7).valueField;
        if ((r8 instanceof zza) == false) goto L12;
        zza r3 = (zza) r8;
        if (r3.zzc == false) goto L12;
        Throwable r9 = r3.zzd;
        if (r9 == null) goto L11;
        r8 = new zza(false, r9);
        goto L12
    L11:
        r8 = zza.zzb;
    L12:
        Objects.requireNonNull(r8);
        return r8;
    L15:
        if ((r7 instanceof zzdq) == false) goto L21;
        Throwable r4 = ((zzdq) r7).zze();
        if (r4 == null) goto L21;
        return new zzc(r4);
    L21:
        boolean r5 = r7.isCancelled();
        if (((!zzcv.zzc) & r5) == false) goto L50;
        zza r10 = zza.zzb;
        Objects.requireNonNull(r10);
        return r10;
    L50:
        Object r6 = zzs(r7);     // Catch: CancellationException -> L29 ExecutionException -> L31 Throwable -> L37
        if (r5 == true) goto L28;
        if (r6 == null) goto L35;
        return r6;
    L35:
        return zzcv.zza;
    L28:
        return new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(r7)));
    L37:
        e = move-exception;
        return new zzc(e);
    L29:
        e = move-exception;
        if (r5 == true) goto L44;
        return new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(r7)), e));
    L44:
        return new zza(false, e);
    L31:
        e = move-exception;
        if (r5 == false) goto L49;
        return new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(r7)), e));
    L49:
        return new zzc(e.getCause());
    }

    private static Object zzs(Future r3) throws ExecutionException {
        boolean r4 = false;
    L13:
        Object r5 = r3.get();     // Catch: Throwable -> L7 InterruptedException -> L12
    L4:
        if (r4 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r5;
    L12:
        r4 = true;
    L7:
        th = move-exception;
        if (r4 == false) goto L11;
        Thread.currentThread().interrupt();
    L11:
        throw th;
    }

    private final void zzt(StringBuilder r4) {
        Object r3 = zzs(this);     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
        r4.append("SUCCESS, result=[");     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
        if (r3 != null) goto L10;
        r4.append("null");     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
    L13:
        r4.append("]");     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
        return;
    L10:
        if (r3 != this) goto L12;
        r4.append("this future");     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
        goto L13
    L12:
        r4.append(r3.getClass().getName());     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
        r4.append("@");     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
        r4.append(Integer.toHexString(System.identityHashCode(r3)));     // Catch: Exception -> L6 ExecutionException -> L8 CancellationException -> L17
    L17:
        r4.append("CANCELLED");
        return;
    L8:
        e = move-exception;
        r4.append("FAILURE, cause=[");
        r4.append(e.getCause());
        r4.append("]");
        return;
    L6:
        e = move-exception;
        r4.append("UNKNOWN, cause=[");
        r4.append(e.getClass());
        r4.append(" thrown from get()]");
    }

    private static void zzu(zzcu r3, boolean r4) {
        zzd r5 = null;
    L3:
        r3.zzo();
        r3.zzg();
        zzd r6 = r5;
        zzd r7 = r3.zzk(zzd.zza);
        zzd r8 = r6;
    L4:
        if (r7 == null) goto L6;
        zzd r9 = r7.next;
        r7.next = r8;
        r8 = r7;
        r7 = r9;
    L6:
        if (r8 == null) goto L16;
        Runnable r10 = r8.zzb;
        zzd r11 = r8.next;
        Objects.requireNonNull(r10);
        Runnable r12 = r10;
        if ((r12 instanceof zzb) == false) goto L14;
        zzb r13 = (zzb) r12;
        r3 = r13.zza;
        if (r3.valueField != r13) goto L15;
        if (zzcv.zzq(r3, r13, zzr(r13.zzb)) == false) goto L15;
        r5 = r11;
    L15:
        r8 = r11;
        goto L6
    L14:
        Executor r14 = r8.zzc;
        Objects.requireNonNull(r14);
        zzv(r12, r14);
        goto L15
    }

    private static void zzv(Runnable r6, Executor r7) {
        r7.execute(r6);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        zzcv.zzb.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(r6) + " with executor " + String.valueOf(r7), e);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r8) {
        Object r3 = this.valueField;
        boolean r4 = r3 instanceof zzb;
        if (r3 != null) goto L5;
        boolean r5 = true;
    L7:
        if ((r4 | r5) == true) goto L9;
        return false;
    L9:
        if (zzcv.zzc == false) goto L11;
        zza r6 = new zza(r8, new CancellationException("Future.cancel() was called."));
    L15:
        zzcu<V> r7 = this;
        boolean r9 = false;
    L17:
        if (zzcv.zzq(r7, r3, r6) == true) goto L18;
        r3 = r7.valueField;
        if (zzh(r3) == false) goto L17;
        return r9;
    L18:
        zzu(r7, r8);
        if ((r3 instanceof zzb) == false) goto L31;
        zzdk<? extends V> r10 = ((zzb) r3).zzb;
        if ((r10 instanceof zze) == false) goto L30;
        r7 = (zzcu) r10;
        r3 = r7.valueField;
        if (r3 != null) goto L25;
        boolean r11 = true;
    L27:
        if ((r11 | (r3 instanceof zzb)) == false) goto L29;
        r9 = true;
        goto L17
    L29:
        return true;
    L25:
        r11 = false;
        goto L27
    L30:
        r10.cancel(r8);
    L31:
        return true;
    L11:
        if (r8 == false) goto L13;
        r6 = zza.zza;
    L14:
        Objects.requireNonNull(r6);
        goto L15
    L13:
        r6 = zza.zzb;
        goto L14
    L5:
        r5 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        return zzl();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.valueField instanceof zza;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object r3 = this.valueField;
        boolean r4 = zzh(r3);
        if (r3 == null) goto L5;
        boolean r5 = true;
    L7:
        return r5 & r4;
    L5:
        r5 = false;
        goto L7
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.") == false) goto L5;
        r3.append(getClass().getSimpleName());
    L6:
        r3.append('@');
        r3.append(Integer.toHexString(System.identityHashCode(this)));
        r3.append("[status=");
        if ((this.valueField instanceof zza) == false) goto L10;
        r3.append("CANCELLED");
    L32:
        r3.append("]");
        return r3.toString();
    L10:
        if (isDone() == false) goto L12;
        zzt(r3);
        goto L32
    L12:
        int r4 = r3.length();
        r3.append("PENDING");
        Object r5 = this.valueField;
        if ((r5 instanceof zzb) == false) goto L34;
        r3.append(", setFuture=[");
        zzdk<? extends V> r6 = ((zzb) r5).zzb;
        if (r6 != this) goto L19;
        r3.append("this future");     // Catch: Throwable -> L17
    L36:
    L22:
        r3.append("]");
    L30:
        if (isDone() == false) goto L32;
        r3.delete(r4, r3.length());
        zzt(r3);
        goto L32
    L19:
        r3.append(r6);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        zzdl.zza(th);
        r3.append("Exception thrown from implementation: ");
        r3.append(th.getClass());
        goto L22
    L34:
        String r7 = zzbo.zza(zzd());     // Catch: Throwable -> L25
    L27:
        if (r7 == null) goto L30;
        r3.append(", info=[");
        r3.append(r7);
        r3.append("]");
    L25:
        th = move-exception;
        zzdl.zza(th);
        r7 = "Exception thrown from implementation: ".concat(String.valueOf(th.getClass()));
        goto L27
    L5:
        r3.append(getClass().getName());
        goto L6
    }

    @Override // com.google.android.gms.internal.play_billing.zzdk
    public final void zzb(Runnable r4, Executor r5) {
        zzbl.zzc(r5, "Executor was null.");
        if (isDone() == true) goto L13;
        zzd r3 = this.listenersField;
        if (r3 == zzd.zza) goto L13;
        zzd r6 = new zzd(r4, r5);
    L7:
        r6.next = r3;
        if (zzp(r3, r6) == true) goto L12;
        r3 = this.listenersField;
        if (r3 != zzd.zza) goto L7;
    L12:
        return;
    L13:
        zzv(r4, r5);
    }

    protected String zzd() {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdq
    protected final Throwable zze() {
        if ((this instanceof zze) == false) goto L8;
        Object r3 = this.valueField;
        if ((r3 instanceof zzc) == true) goto L7;
        return null;
    L7:
        return ((zzc) r3).zzb;
    L8:
        return null;
    }

    protected void zzg() {
    }

    protected final boolean zzi(Throwable r3) {
        if (zzcv.zzq(this, null, new zzc(r3)) == false) goto L6;
        zzu(this, false);
        return true;
    L6:
        return false;
    }

    protected final boolean zzj(zzdk r5) {
        Object r3 = this.valueField;
        if (r3 != null) goto L23;
        if (r5.isDone() == true) goto L7;
        zzb r4 = new zzb(this, r5);
        if (zzcv.zzq(this, null, r4) == true) goto L28;
        r3 = this.valueField;
        goto L23
    L28:
        r5.zzb(r4, zzda.zza);     // Catch: Throwable -> L15
    L20:
        return true;
    L15:
        th = move-exception;
        zzc r6 = new zzc(th);     // Catch: Throwable -> L18
    L19:
        zzcv.zzq(this, r4, r6);
    L18:
        r6 = zzc.zza;
        goto L19
    L7:
        if (zzcv.zzq(this, null, zzr(r5)) == false) goto L10;
        zzu(this, false);
        return true;
    L10:
        return false;
    L23:
        if ((r3 instanceof zza) == false) goto L25;
        r5.cancel(((zza) r3).zzc);
    L25:
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r3, TimeUnit r4) throws InterruptedException, TimeoutException, ExecutionException {
        return zzm(r3, r4);
    }
}
