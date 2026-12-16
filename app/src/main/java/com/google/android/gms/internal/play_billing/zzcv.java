package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzcv<V> extends zzdq implements zzdk<V> {
    static final Object zza = null;
    static final zzdj zzb = null;
    static final boolean zzc = false;
    private static final zza zzd = null;
    volatile zzcu.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    abstract class zza {
        /* synthetic */ zza(zzcz r3) {
        }

        abstract zzcu.zzd zza(zzcv r3, zzcu.zzd r4);

        abstract zze zzb(zzcv r3, zze r4);

        abstract void zzc(zze r3, zze r4);

        abstract void zzd(zze r3, Thread r4);

        abstract boolean zze(zzcv r3, zzcu.zzd r4, zzcu.zzd r5);

        abstract boolean zzf(zzcv r3, Object r4, Object r5);

        abstract boolean zzg(zzcv r3, zze r4, zze r5);
    }

    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = null;
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = null;
        private static final AtomicReferenceFieldUpdater<? super zzcv<?>, zze> zzc = null;
        private static final AtomicReferenceFieldUpdater<? super zzcv<?>, zzcu.zzd> zzd = null;
        private static final AtomicReferenceFieldUpdater<? super zzcv<?>, Object> zze = null;

        static {
            zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "thread");
            zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "next");
            zzc = AtomicReferenceFieldUpdater.newUpdater(zzcv.class, zze.class, "waitersField");
            zzd = AtomicReferenceFieldUpdater.newUpdater(zzcv.class, zzcu.zzd.class, "listenersField");
            zze = AtomicReferenceFieldUpdater.newUpdater(zzcv.class, Object.class, "valueField");
        }

        private zzb() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final zzcu.zzd zza(zzcv r3, zzcu.zzd r4) {
            return zzd.getAndSet(r3, r4);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final zze zzb(zzcv r3, zze r4) {
            return zzc.getAndSet(r3, r4);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final void zzc(zze r3, zze r4) {
            zzb.lazySet(r3, r4);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final void zzd(zze r3, Thread r4) {
            zza.lazySet(r3, r4);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zze(zzcv r3, zzcu.zzd r4, zzcu.zzd r5) {
            return zzcw.zza(zzd, r3, r4, r5);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zzf(zzcv r3, Object r4, Object r5) {
            return zzcw.zza(zze, r3, r4, r5);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zzg(zzcv r3, zze r4, zze r5) {
            return zzcw.zza(zzc, r3, r4, r5);
        }

        /* synthetic */ zzb(zzcz r3) {
            super(null);
        }
    }

    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final zzcu.zzd zza(zzcv r3, zzcu.zzd r4) {
            monitor-enter(r3);
            zzcu.zzd r5 = r3.listenersField;     // Catch: Throwable -> L6
            if (r5 == r4) goto L8;
            r3.listenersField = r4;     // Catch: Throwable -> L6
        L8:
            monitor-exit(r3);     // Catch: Throwable -> L6
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final zze zzb(zzcv r3, zze r4) {
            monitor-enter(r3);
            zze r5 = r3.waitersField;     // Catch: Throwable -> L6
            if (r5 == r4) goto L8;
            r3.waitersField = r4;     // Catch: Throwable -> L6
        L8:
            monitor-exit(r3);     // Catch: Throwable -> L6
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final void zzc(zze r3, zze r4) {
            r3.next = r4;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final void zzd(zze r3, Thread r4) {
            r3.thread = r4;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zze(zzcv r3, zzcu.zzd r4, zzcu.zzd r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (r3.listenersField != r4) goto L11;
            r3.listenersField = r5;     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zzf(zzcv r3, Object r4, Object r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (r3.valueField != r4) goto L11;
            r3.valueField = r5;     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zzg(zzcv r3, zze r4, zze r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (r3.waitersField != r4) goto L11;
            r3.waitersField = r5;     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        /* synthetic */ zzc(zzcz r3) {
            super(null);
        }
    }

    final class zzd extends zza {
        static final Unsafe zza = null;
        static final long zzb = 0;
        static final long zzc = 0;
        static final long zzd = 0;
        static final long zze = 0;
        static final long zzf = 0;

        static {
            Unsafe r3 = Unsafe.getUnsafe();     // Catch: SecurityException -> L5
        L22:
            zzc = r3.objectFieldOffset(zzcv.class.getDeclaredField("waitersField"));     // Catch: NoSuchFieldException -> L11
            zzb = r3.objectFieldOffset(zzcv.class.getDeclaredField("listenersField"));     // Catch: NoSuchFieldException -> L11
            zzd = r3.objectFieldOffset(zzcv.class.getDeclaredField("valueField"));     // Catch: NoSuchFieldException -> L11
            zze = r3.objectFieldOffset(zze.class.getDeclaredField("thread"));     // Catch: NoSuchFieldException -> L11
            zzf = r3.objectFieldOffset(zze.class.getDeclaredField("next"));     // Catch: NoSuchFieldException -> L11
            zza = r3;     // Catch: NoSuchFieldException -> L11
            return;
        L11:
            e = move-exception;
            throw new RuntimeException(e);
        L5:
            PrivilegedExceptionAction r4 = new zzcy();     // Catch: Exception -> L14
            r3 = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", new Class[]{PrivilegedExceptionAction.class}).invoke(null, new Object[]{r4});     // Catch: Exception -> L8
        L8:
            r3 = zzh();     // Catch: Exception -> L14
            Unsafe r5 = r3;     // Catch: Exception -> L14
        L14:
            e = move-exception;
            throw new RuntimeException("Could not initialize intrinsics", e);
        }

        private zzd() {
            throw null;
        }

        static /* synthetic */ Unsafe zzh() throws Exception {
            Field[] r3 = Unsafe.class.getDeclaredFields();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L10;
            Field r6 = r3[r5];
            r6.setAccessible(true);
            Object r7 = r6.get(null);
            if (Unsafe.class.isInstance(r7) == true) goto L7;
            r5 = r5 + 1;
            goto L3
        L7:
            return (Unsafe) Unsafe.class.cast(r7);
        L10:
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final zzcu.zzd zza(zzcv r3, zzcu.zzd r4) {
        L2:
            zzcu.zzd r5 = r3.listenersField;
            if (r4 == r5) goto L7;
            if (zze(r3, r5, r4) == false) goto L2;
        L7:
            return r5;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final zze zzb(zzcv r3, zze r4) {
        L2:
            zze r5 = r3.waitersField;
            if (r4 == r5) goto L7;
            if (zzg(r3, r5, r4) == false) goto L2;
        L7:
            return r5;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final void zzc(zze r4, zze r5) {
            zza.putObject(r4, zzf, r5);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final void zzd(zze r4, Thread r5) {
            zza.putObject(r4, zze, r5);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zze(zzcv r7, zzcu.zzd r8, zzcu.zzd r9) {
            return zzcx.zza(zza, r7, zzb, r8, r9);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zzf(zzcv r7, Object r8, Object r9) {
            return zzcx.zza(zza, r7, zzd, r8, r9);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcv.zza
        final boolean zzg(zzcv r7, zze r8, zze r9) {
            return zzcx.zza(zza, r7, zzc, r8, r9);
        }

        /* synthetic */ zzd(zzcz r3) {
            super(null);
        }
    }

    final class zze {
        static final zze zza = null;
        volatile zze next;
        volatile Thread thread;

        static {
            zza = new zze(false);
        }

        zze(boolean r3) {
        }

        zze() {
            zzcv.zzn(this, Thread.currentThread());
        }
    }

    static {
        zza = new Object();
        zzb = new zzdj(zzcu.class);
        boolean r3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));     // Catch: SecurityException -> L5
    L6:
        zzc = r3;
        String r4 = System.getProperty("java.runtime.name", "");
        zzcz r5 = null;
        if (r4 != null) goto L9;
    L34:
        zza r6 = new zzd(r5);     // Catch: Error -> L16 Throwable -> L18
    L12:
        Throwable r7 = null;
        Throwable r12 = null;
    L26:
        zzd = r6;
        if (r7 == null) goto L38;
        zzdj r8 = zzb;
        Logger r9 = r8.zza();
        Level r10 = Level.SEVERE;
        r9.logp(r10, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", r12);
        r8.zza().logp(r10, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", r7);
        return;
    L38:
        return;
    L18:
        e = move-exception;
        r6 = new zzb(r5);     // Catch: Error -> L22 Throwable -> L24
        r7 = null;
        r12 = e;
    L24:
        e = move-exception;
        r7 = e;
        r12 = e;
        r6 = new zzc(r5);
        goto L26
    L9:
        if (r4.contains("Android") == true) goto L34;
        r6 = new zzb(r5);     // Catch: NoClassDefFoundError -> L13
    L13:
        r6 = new zzc(r5);
    L5:
        r3 = false;
        goto L6
    }

    zzcv() {
    }

    private final void zza(zze r5) {
        r5.thread = null;
    L3:
        zze r6 = this.waitersField;
        if (r6 == zze.zza) goto L18;
        zze r3 = null;
    L6:
        if (r6 == null) goto L27;
        zze r4 = r6.next;
        if (r6.thread == null) goto L10;
        r3 = r6;
    L17:
        r6 = r4;
        goto L6
    L10:
        if (r3 == null) goto L15;
        r3.next = r4;
        if (r3.thread != null) goto L17;
    L15:
        if (zzd.zzg(this, r6, r4) == true) goto L17;
    L27:
        return;
    }

    static /* synthetic */ void zzn(zze r3, Thread r4) {
        zzd.zzd(r3, r4);
    }

    static boolean zzq(zzcv r3, Object r4, Object r5) {
        return zzd.zzf(r3, r4, r5);
    }

    final zzcu.zzd zzk(zzcu.zzd r3) {
        return zzd.zza(this, r3);
    }

    final Object zzl() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r3 = this.valueField;
        if (r3 == null) goto L7;
        boolean r4 = true;
    L9:
        if ((r4 & zzcu.zzh(r3)) == true) goto L11;
        zze r5 = this.waitersField;
        if (r5 == zze.zza) goto L31;
        zze r6 = new zze();
    L15:
        zza r7 = zzd;
        r7.zzc(r6, r5);
        if (r7.zzg(this, r5, r6) == true) goto L17;
        r5 = this.waitersField;
        if (r5 != zze.zza) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r8 = this.valueField;
        if (r8 == null) goto L22;
        boolean r9 = true;
    L24:
        if ((r9 & zzcu.zzh(r8)) == false) goto L17;
        return zzcu.zzc(r8);
    L22:
        r9 = false;
        goto L24
    L27:
        zza(r6);
        throw new InterruptedException();
    L31:
        Object r10 = this.valueField;
        Objects.requireNonNull(r10);
        return zzcu.zzc(r10);
    L11:
        return zzcu.zzc(r3);
    L7:
        r4 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    final Object zzm(long r19, TimeUnit r21) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r21.toNanos(r19);
        if (Thread.interrupted() == true) goto L80;
        Object r6 = this.valueField;
        boolean r8 = true;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & zzcu.zzh(r6)) == false) goto L13;
        return zzcu.zzc(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        zze r7 = this.waitersField;
        if (r7 == zze.zza) goto L40;
        zze r15 = new zze();
    L21:
        zza r10 = zzd;
        r10.zzc(r15, r7);
        if (r10.zzg(this, r7, r15) == true) goto L23;
        r7 = this.waitersField;
        if (r7 != zze.zza) goto L21;
    L23:
        LockSupport.parkNanos(this, Math.min(r4, 2147483647999999999L));
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.valueField;
        if (r5 == null) goto L28;
        boolean r12 = true;
    L30:
        if ((r12 & zzcu.zzh(r5)) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        zza(r15);
        goto L43
    L32:
        return zzcu.zzc(r5);
    L28:
        r12 = false;
        goto L30
    L36:
        zza(r15);
        throw new InterruptedException();
    L40:
        Object r3 = this.valueField;
        Objects.requireNonNull(r3);
        return zzcu.zzc(r3);
    L43:
        if (r4 <= 0) goto L57;
        Object r13 = this.valueField;
        if (r13 == null) goto L47;
        boolean r14 = true;
    L49:
        if ((r14 & zzcu.zzh(r13)) == true) goto L51;
        if (Thread.interrupted() == true) goto L56;
        r4 = r11 - System.nanoTime();
        goto L43
    L56:
        throw new InterruptedException();
    L51:
        return zzcu.zzc(r13);
    L47:
        r14 = false;
        goto L49
    L57:
        String r16 = toString();
        String r17 = r21.toString();
        Locale r18 = Locale.ROOT;
        String r20 = r17.toLowerCase(r18);
        String r22 = "Waited " + r19 + " " + r21.toString().toLowerCase(r18);
        if ((r4 + 1000) >= 0) goto L74;
        String r23 = r22.concat(" (plus ");
        long r24 = -r4;
        long r110 = r21.convert(r24, TimeUnit.NANOSECONDS);
        long r25 = r24 - r21.toNanos(r110);
        if (r110 != 0) goto L62;
    L65:
        if (r110 <= 0) goto L70;
        String r26 = r23 + r110 + " " + r20;
        if (r8 == false) goto L69;
        r26 = r26.concat(",");
    L69:
        r23 = r26.concat(" ");
    L70:
        if (r8 == false) goto L72;
        r23 = r23 + r25 + " nanoseconds ";
    L72:
        r22 = r23.concat("delay)");
        goto L74
    L62:
        if (r25 > 1000) goto L65;
        r8 = false;
    L74:
        if (isDone() == false) goto L78;
        throw new TimeoutException(r22.concat(" but future completed as timeout expired"));
    L78:
        throw new TimeoutException(r22 + " for " + r16);
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L80:
        throw new InterruptedException();
    }

    final void zzo() {
        zze r3 = zze.zza;
        zze r4 = zzd.zzb(this, r3);
    L3:
        if (r4 == null) goto L8;
        Thread r5 = r4.thread;
        if (r5 == null) goto L7;
        r4.thread = null;
        LockSupport.unpark(r5);
    L7:
        r4 = r4.next;
        goto L3
    }

    final boolean zzp(zzcu.zzd r3, zzcu.zzd r4) {
        return zzd.zze(this, r3, r4);
    }
}
