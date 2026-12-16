package com.google.android.gms.internal.play_billing;

import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class zzo implements zzdk {
    static final boolean zza = false;
    static final zzd zzb = null;
    public static final /* synthetic */ int zzf = 0;
    private static final Logger zzg = null;
    private static final Object zzh = null;

    @Nullable
    volatile Object zzc;

    @Nullable
    volatile zzh zzd;

    @Nullable
    volatile zzm zze;

    static {
        zza = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        zzg = Logger.getLogger(zzo.class.getName());
        zzd r4 = new zzj(AtomicReferenceFieldUpdater.newUpdater(zzm.class, Thread.class, "zzb"), AtomicReferenceFieldUpdater.newUpdater(zzm.class, zzm.class, "zzc"), AtomicReferenceFieldUpdater.newUpdater(zzo.class, zzm.class, "zze"), AtomicReferenceFieldUpdater.newUpdater(zzo.class, zzh.class, "zzd"), AtomicReferenceFieldUpdater.newUpdater(zzo.class, Object.class, "zzc"));     // Catch: Throwable -> L6
        th = null;
    L5:
        Throwable r10 = th;
        zzb = r4;
        if (r10 == null) goto L11;
        zzg.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", r10);
    L11:
        zzh = new Object();
        return;
    L6:
        th = th;
        r4 = new zzl();
        goto L5
    }

    protected zzo() {
    }

    static void zzc(zzo r4) {
    L2:
        zzm r3 = r4.zze;
        zzd r5 = zzb;
        if (r5.zze(r4, r3, zzm.zza) == false) goto L2;
    L5:
        if (r3 == null) goto L6;
        Thread r6 = r3.zzb;
        if (r6 == null) goto L20;
        r3.zzb = null;
        LockSupport.unpark(r6);
    L20:
        r3 = r3.zzc;
    L6:
        zzh r7 = r4.zzd;
        if (r5.zzc(r4, r7, zzh.zza) == false) goto L6;
        zzh r8 = null;
    L9:
        if (r7 == null) goto L11;
        zzh r9 = r7.zzd;
        r7.zzd = r8;
        r8 = r7;
        r7 = r9;
    L11:
        if (r8 == null) goto L16;
        Runnable r10 = r8.zzb;
        zzh r11 = r8.zzd;
        if ((r10 instanceof zzk) == true) goto L15;
        zzf(r10, r8.zzc);
        r8 = r11;
        goto L11
    L15:
        throw null;
    }

    private final void zze(StringBuilder r4) {
        boolean r3 = false;
    L27:
        V r5 = get();     // Catch: Throwable -> L16 InterruptedException -> L26
    L4:
        if (r3 == false) goto L10;
        Thread.currentThread().interrupt();     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
    L10:
        r4.append("SUCCESS, result=[");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
        if (r5 != this) goto L13;
        String r6 = "this future";
    L14:
        r4.append(r6);     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
        r4.append("]");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
        return;
    L13:
        r6 = String.valueOf(r5);     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
    L26:
        r3 = true;
    L16:
        th = move-exception;
        if (r3 == false) goto L19;
        Thread.currentThread().interrupt();     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
    L19:
        throw th;     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L22
    L22:
        r4.append("CANCELLED");
        return;
    L6:
        e = move-exception;
        r4.append("UNKNOWN, cause=[");
        r4.append(e.getClass());
        r4.append(" thrown from get()]");
        return;
    L8:
        e = move-exception;
        r4.append("FAILURE, cause=[");
        r4.append(e.getCause());
        r4.append("]");
    }

    private static void zzf(Runnable r6, Executor r7) {
        r7.execute(r6);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        zzg.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(r6) + " with executor " + String.valueOf(r7), e);
    }

    private final void zzg(zzm r5) {
        r5.zzb = null;
    L3:
        zzm r6 = this.zze;
        if (r6 == zzm.zza) goto L18;
        zzm r3 = null;
    L6:
        if (r6 == null) goto L27;
        zzm r4 = r6.zzc;
        if (r6.zzb == null) goto L10;
        r3 = r6;
    L17:
        r6 = r4;
        goto L6
    L10:
        if (r3 == null) goto L15;
        r3.zzc = r4;
        if (r3.zzb != null) goto L17;
    L15:
        if (zzb.zze(this, r6, r4) == true) goto L17;
    L27:
        return;
    }

    private static final Object zzh(Object r3) throws ExecutionException {
        if ((r3 instanceof zze) == false) goto L5;
        Throwable r4 = ((zze) r3).zzc;
        CancellationException r5 = new CancellationException("Task was cancelled.");
        r5.initCause(r4);
        throw r5;
    L5:
        if ((r3 instanceof zzg) == true) goto L11;
        if (r3 != zzh) goto L14;
        return null;
    L14:
        return r3;
    L11:
        throw new ExecutionException(((zzg) r3).zza);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r7) {
        Object r3 = this.zzc;
        boolean r4 = r3 instanceof zzk;
        if (r3 != null) goto L5;
        boolean r5 = true;
    L7:
        if ((r4 | r5) == true) goto L9;
    L23:
        return false;
    L9:
        if (zza == false) goto L11;
        zze r6 = new zze(r7, new CancellationException("Future.cancel() was called."));
    L15:
        if (zzb.zzd(this, r3, r6) == true) goto L16;
        r3 = this.zzc;
        if ((r3 instanceof zzk) == true) goto L15;
    L16:
        zzc(this);
        if ((r3 instanceof zzk) == true) goto L20;
        return true;
    L20:
        throw null;
    L11:
        if (r7 == false) goto L13;
        r6 = zze.zza;
        goto L15
    L13:
        r6 = zze.zzb;
        goto L15
    L5:
        r5 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r3 = this.zzc;
        if (r3 == null) goto L7;
        boolean r4 = true;
    L9:
        if ((r4 & (!(r3 instanceof zzk))) == true) goto L11;
        zzm r5 = this.zze;
        zzm r6 = zzm.zza;
        if (r5 == r6) goto L32;
        zzm r7 = new zzm();
    L15:
        zzd r8 = zzb;
        r8.zza(r7, r5);
        if (r8.zze(this, r5, r7) == true) goto L17;
        r5 = this.zze;
        if (r5 != r6) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r9 = this.zzc;
        if (r9 == null) goto L22;
        boolean r10 = true;
    L24:
        if ((r10 & (!(r9 instanceof zzk))) == false) goto L17;
        return zzh(r9);
    L22:
        r10 = false;
        goto L24
    L27:
        zzg(r7);
        throw new InterruptedException();
    L32:
        return zzh(this.zzc);
    L11:
        return zzh(r3);
    L7:
        r4 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zzc instanceof zze;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object r3 = this.zzc;
        boolean r4 = r3 instanceof zzk;
        if (r3 == null) goto L5;
        boolean r5 = true;
    L7:
        return r5 & (!r4);
    L5:
        r5 = false;
        goto L7
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(super.toString());
        r3.append("[status=");
        if ((this.zzc instanceof zze) == false) goto L6;
        r3.append("CANCELLED");
    L20:
        r3.append("]");
        return r3.toString();
    L6:
        if (isDone() == false) goto L22;
        zze(r3);
        goto L20
    L22:
        String r4 = zza();     // Catch: RuntimeException -> L10
    L12:
        if (r4 == null) goto L17;
        if (r4.isEmpty() == true) goto L17;
        r3.append("PENDING, info=[");
        r3.append(r4);
        r3.append("]");
    L17:
        if (isDone() == false) goto L19;
        zze(r3);
        goto L20
    L19:
        r3.append("PENDING");
    L10:
        e = move-exception;
        r4 = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected String zza() {
        if ((this.zzc instanceof zzk) == false) goto L7;
        return "setFuture=[null]";
    L7:
        if ((this instanceof ScheduledFuture) == true) goto L9;
        return null;
    L9:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.zzdk
    public final void zzb(Runnable r5, Executor r6) {
        r6.getClass();
        zzh r3 = this.zzd;
        zzh r4 = zzh.zza;
        if (r3 == r4) goto L10;
        zzh r7 = new zzh(r5, r6);
    L5:
        r7.zzd = r3;
        if (zzb.zzc(this, r3, r7) == true) goto L7;
        r3 = this.zzd;
        if (r3 != r4) goto L5;
    L7:
        return;
    L10:
        zzf(r5, r6);
    }

    protected boolean zzd(@Nullable Object r3) {
        if (r3 != null) goto L5;
        r3 = zzh;
    L5:
        if (zzb.zzd(this, null, r3) == false) goto L8;
        zzc(this);
        return true;
    L8:
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r20, TimeUnit r22) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r22.toNanos(r20);
        if (Thread.interrupted() == true) goto L81;
        Object r6 = this.zzc;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof zzk))) == false) goto L13;
        return zzh(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L42;
        zzm r7 = this.zze;
        zzm r15 = zzm.zza;
        if (r7 == r15) goto L41;
        zzm r8 = new zzm();
        boolean r16 = true;
    L21:
        zzd r10 = zzb;
        r10.zza(r8, r7);
        if (r10.zze(this, r7, r8) == true) goto L23;
        r7 = this.zze;
        if (r7 != r15) goto L21;
    L23:
        LockSupport.parkNanos(this, r4);
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.zzc;
        if (r5 == null) goto L28;
        boolean r12 = true;
    L30:
        if ((r12 & (!(r5 instanceof zzk))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        zzg(r8);
    L44:
        if (r4 <= 0) goto L58;
        Object r13 = this.zzc;
        if (r13 == null) goto L48;
        boolean r14 = r16;
    L50:
        if ((r14 & (!(r13 instanceof zzk))) == true) goto L52;
        if (Thread.interrupted() == true) goto L57;
        r4 = r11 - System.nanoTime();
        goto L44
    L57:
        throw new InterruptedException();
    L52:
        return zzh(r13);
    L48:
        r14 = false;
        goto L50
    L58:
        String r17 = toString();
        String r18 = r22.toString();
        Locale r19 = Locale.ROOT;
        String r21 = r18.toLowerCase(r19);
        String r3 = "Waited " + r20 + " " + r22.toString().toLowerCase(r19);
        if ((r4 + 1000) >= 0) goto L75;
        String r23 = r3.concat(" (plus ");
        long r24 = -r4;
        long r110 = r22.convert(r24, TimeUnit.NANOSECONDS);
        long r25 = r24 - r22.toNanos(r110);
        if (r110 != 0) goto L63;
    L66:
        if (r110 <= 0) goto L71;
        String r26 = r23 + r110 + " " + r21;
        if (r16 == false) goto L70;
        r26 = r26.concat(",");
    L70:
        r23 = r26.concat(" ");
    L71:
        if (r16 == false) goto L73;
        r23 = r23 + r25 + " nanoseconds ";
    L73:
        r3 = r23.concat("delay)");
        goto L75
    L63:
        if (r25 > 1000) goto L66;
        r16 = false;
    L75:
        if (isDone() == false) goto L79;
        throw new TimeoutException(r3.concat(" but future completed as timeout expired"));
    L79:
        throw new TimeoutException(r3 + " for " + r17);
    L32:
        return zzh(r5);
    L28:
        r12 = false;
        goto L30
    L36:
        zzg(r8);
        throw new InterruptedException();
    L41:
        return zzh(this.zzc);
    L42:
        r16 = true;
        goto L44
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L81:
        throw new InterruptedException();
    }
}
