package com.google.android.gms.internal.measurement;

import com.facebook.appevents.integrity.IntegrityManager;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzop {
    static final long zza = 0;
    static final boolean zzb = false;
    private static final Unsafe zzc = null;
    private static final Class zzd = null;
    private static final boolean zze = false;
    private static final zzoo zzf = null;
    private static final boolean zzg = false;
    private static final boolean zzh = false;

    static {
        Unsafe r3 = zzq();
        zzc = r3;
        int r4 = zzkv.zza;
        zzd = Memory.class;
        Class r5 = Long.TYPE;
        boolean r6 = zzr(r5);
        zze = r6;
        Class r7 = Integer.TYPE;
        boolean r8 = zzr(r7);
        zzoo r9 = null;
        if (r3 == null) goto L9;
        if (r6 == false) goto L7;
        r9 = new zzon(r3);
        goto L9
    L7:
        if (r8 == false) goto L9;
        r9 = new zzom(r3);
    L9:
        zzf = r9;
        boolean r10 = true;
        if (r9 != null) goto L38;
    L11:
        boolean r11 = false;
    L19:
        zzg = r11;
        zzoo r12 = zzf;
        if (r12 != null) goto L40;
    L21:
        boolean r13 = false;
    L27:
        zzh = r13;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field r14 = zzB();
        if (r14 == null) goto L33;
        zzoo r15 = zzf;
        if (r15 == null) goto L33;
        r15.zza.objectFieldOffset(r14);
    L33:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L36;
        r10 = false;
    L36:
        zzb = r10;
        return;
    L40:
        Class<?> r16 = r12.zza.getClass();     // Catch: Throwable -> L25
        r16.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L25
        r16.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L25
        r16.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L25
        r16.getMethod("getInt", new Class[]{Object.class, r5});     // Catch: Throwable -> L25
        r16.getMethod("putInt", new Class[]{Object.class, r5, r7});     // Catch: Throwable -> L25
        r16.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L25
        r16.getMethod("putLong", new Class[]{Object.class, r5, r5});     // Catch: Throwable -> L25
        r16.getMethod("getObject", new Class[]{Object.class, r5});     // Catch: Throwable -> L25
        r16.getMethod("putObject", new Class[]{Object.class, r5, Object.class});     // Catch: Throwable -> L25
        r13 = true;
    L25:
        th = move-exception;
        zzy(th);
        goto L21
    L38:
        Class<?> r17 = r9.zza.getClass();     // Catch: Throwable -> L17
        r17.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r17.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L17
        if (zzB() == null) goto L11;
        r11 = true;
    L17:
        th = move-exception;
        zzy(th);
        goto L11
    }

    private zzop() {
    }

    private static int zzA(Class r3) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayIndexScale(r3);
    }

    private static Field zzB() {
        int r3 = zzkv.zza;
        Field r4 = zzC(Buffer.class, "effectiveDirectAddress");
        if (r4 != null) goto L11;
        Field r5 = zzC(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r5 != null) goto L7;
    L9:
        return null;
    L7:
        if (r5.getType() != Long.TYPE) goto L9;
        return r5;
    L11:
        return r4;
    }

    private static Field zzC(Class r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }

    private static void zzD(Object r5, long r6, byte r8) {
        Unsafe r3 = zzf.zza;
        long r4 = (-4) & r6;
        int r7 = r3.getInt(r5, r4);
        int r9 = ((~((int) r6)) & 3) << 3;
        int r10 = r7 & (~(255 << r9));
        r3.putInt(r5, r4, ((255 & r8) << r9) | r10);
    }

    private static void zzE(Object r5, long r6, byte r8) {
        Unsafe r3 = zzf.zza;
        long r4 = (-4) & r6;
        int r7 = (((int) r6) & 3) << 3;
        int r9 = r3.getInt(r5, r4) & (~(255 << r7));
        r3.putInt(r5, r4, ((255 & r8) << r7) | r9);
    }

    static boolean zza() {
        return zzh;
    }

    static boolean zzb() {
        return zzg;
    }

    static Object zzc(Class r3) {
        return zzc.allocateInstance(r3);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static int zzd(Object r3, long r4) {
        return zzf.zza.getInt(r3, r4);
    }

    static void zze(Object r3, long r4, int r5) {
        zzf.zza.putInt(r3, r4, r5);
    }

    static long zzf(Object r3, long r4) {
        return zzf.zza.getLong(r3, r4);
    }

    static void zzg(Object r7, long r8, long r10) {
        zzf.zza.putLong(r7, r8, r10);
    }

    static boolean zzh(Object r3, long r4) {
        return zzf.zzb(r3, r4);
    }

    static void zzi(Object r3, long r4, boolean r5) {
        zzf.zzc(r3, r4, r5);
    }

    static float zzj(Object r3, long r4) {
        return zzf.zzd(r3, r4);
    }

    static void zzk(Object r3, long r4, float r5) {
        zzf.zze(r3, r4, r5);
    }

    static double zzl(Object r3, long r4) {
        return zzf.zzf(r3, r4);
    }

    static void zzm(Object r6, long r7, double r9) {
        zzf.zzg(r6, r7, r9);
    }

    static Object zzn(Object r3, long r4) {
        return zzf.zza.getObject(r3, r4);
    }

    static void zzo(Object r3, long r4, Object r5) {
        zzf.zza.putObject(r3, r4, r5);
    }

    static void zzp(byte[] r3, long r4, byte r6) {
        zzf.zza(r3, zza + r4, r6);
    }

    static Unsafe zzq() {
        return (Unsafe) AccessController.doPrivileged(new zzol());
    L4:
        return null;
    }

    static boolean zzr(Class r6) {
        int r3 = zzkv.zza;
        Class r4 = zzd;     // Catch: Throwable -> L6
        Class r5 = Boolean.TYPE;     // Catch: Throwable -> L6
        r4.getMethod("peekLong", new Class[]{r6, r5});     // Catch: Throwable -> L6
        r4.getMethod("pokeLong", new Class[]{r6, Long.TYPE, r5});     // Catch: Throwable -> L6
        Class r7 = Integer.TYPE;     // Catch: Throwable -> L6
        r4.getMethod("pokeInt", new Class[]{r6, r7, r5});     // Catch: Throwable -> L6
        r4.getMethod("peekInt", new Class[]{r6, r5});     // Catch: Throwable -> L6
        r4.getMethod("pokeByte", new Class[]{r6, Byte.TYPE});     // Catch: Throwable -> L6
        r4.getMethod("peekByte", new Class[]{r6});     // Catch: Throwable -> L6
        r4.getMethod("pokeByteArray", new Class[]{r6, byte[].class, r7, r7});     // Catch: Throwable -> L6
        r4.getMethod("peekByteArray", new Class[]{r6, byte[].class, r7, r7});     // Catch: Throwable -> L6
        return true;
    L6:
        return false;
    }

    static /* synthetic */ void zzs(Object r3, long r4, byte r5) {
        zzD(r3, r4, r5);
    }

    static /* synthetic */ void zzt(Object r3, long r4, byte r5) {
        zzE(r3, r4, r5);
    }

    static /* synthetic */ boolean zzu(Object r3, long r4) {
        if (((byte) ((zzf.zza.getInt(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean zzv(Object r3, long r4) {
        if (((byte) ((zzf.zza.getInt(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ void zzw(Object r3, long r4, boolean r5) {
        zzD(r3, r4, r5 ? 1 : 0);
    }

    static /* synthetic */ void zzx(Object r3, long r4, boolean r5) {
        zzE(r3, r4, r5 ? 1 : 0);
    }

    static /* synthetic */ void zzy(Throwable r4) {
        Logger.getLogger(zzop.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
    }

    private static int zzz(Class r3) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayBaseOffset(r3);
    }
}
