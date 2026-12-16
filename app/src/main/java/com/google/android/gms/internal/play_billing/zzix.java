package com.google.android.gms.internal.play_billing;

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
final class zzix {
    static final boolean zza = false;
    private static final Unsafe zzb = null;
    private static final Class zzc = null;
    private static final boolean zzd = false;
    private static final zziw zze = null;
    private static final boolean zzf = false;

    static {
        Unsafe r3 = zzg();
        zzb = r3;
        int r4 = zzfc.zza;
        zzc = Memory.class;
        Class r5 = Long.TYPE;
        boolean r6 = zzs(r5);
        zzd = r6;
        Class r7 = Integer.TYPE;
        boolean r8 = zzs(r7);
        zziw r9 = null;
        if (r3 == null) goto L9;
        if (r6 == false) goto L7;
        r9 = new zziv(r3);
        goto L9
    L7:
        if (r8 == false) goto L9;
        r9 = new zziu(r3);
    L9:
        zze = r9;
        if (r9 != null) goto L35;
    L16:
        zziw r10 = zze;
        boolean r11 = true;
        if (r10 != null) goto L37;
    L18:
        boolean r12 = false;
    L24:
        zzf = r12;
        zzu(byte[].class);
        zzu(boolean[].class);
        zzv(boolean[].class);
        zzu(int[].class);
        zzv(int[].class);
        zzu(long[].class);
        zzv(long[].class);
        zzu(float[].class);
        zzv(float[].class);
        zzu(double[].class);
        zzv(double[].class);
        zzu(Object[].class);
        zzv(Object[].class);
        Field r13 = zzw();
        if (r13 == null) goto L30;
        zziw r14 = zze;
        if (r14 == null) goto L30;
        r14.zza.objectFieldOffset(r13);
    L30:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L33;
        r11 = false;
    L33:
        zza = r11;
        return;
    L37:
        Class<?> r15 = r10.zza.getClass();     // Catch: Throwable -> L22
        r15.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L22
        r15.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L22
        r15.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L22
        r15.getMethod("getInt", new Class[]{Object.class, r5});     // Catch: Throwable -> L22
        r15.getMethod("putInt", new Class[]{Object.class, r5, r7});     // Catch: Throwable -> L22
        r15.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L22
        r15.getMethod("putLong", new Class[]{Object.class, r5, r5});     // Catch: Throwable -> L22
        r15.getMethod("getObject", new Class[]{Object.class, r5});     // Catch: Throwable -> L22
        r15.getMethod("putObject", new Class[]{Object.class, r5, Object.class});     // Catch: Throwable -> L22
        r12 = true;
    L22:
        th = move-exception;
        zzh(th);
        goto L18
    L35:
        Class<?> r16 = r9.zza.getClass();     // Catch: Throwable -> L14
        r16.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L14
        r16.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L14
        zzw();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        zzh(th);
        goto L16
    }

    private zzix() {
    }

    static double zza(Object r3, long r4) {
        return zze.zza(r3, r4);
    }

    static float zzb(Object r3, long r4) {
        return zze.zzb(r3, r4);
    }

    static int zzc(Object r3, long r4) {
        return zze.zza.getInt(r3, r4);
    }

    static long zzd(Object r3, long r4) {
        return zze.zza.getLong(r3, r4);
    }

    static Object zze(Class r3) {
        return zzb.allocateInstance(r3);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static Object zzf(Object r3, long r4) {
        return zze.zza.getObject(r3, r4);
    }

    static Unsafe zzg() {
        Unsafe r3 = (Unsafe) AccessController.doPrivileged(new zzit());     // Catch: Throwable -> L5
    L6:
        if (r3 != null) goto L12;
        return null;
    L12:
        r3.arrayBaseOffset(byte[].class);     // Catch: Exception -> L10
        return r3;
    L10:
        Logger.getLogger(zzix.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
        return null;
    L5:
        r3 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable r4) {
        Logger.getLogger(zzix.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
    }

    static /* synthetic */ void zzi(Object r4, long r5, boolean r7) {
        Unsafe r3 = zze.zza;
        long r6 = (-4) & r5;
        int r8 = r3.getInt(r4, r6);
        int r9 = ((~((int) r5)) & 3) << 3;
        int r10 = (~(255 << r9)) & r8;
        r3.putInt(r4, r6, ((r7 ? 1 : 0) << r9) | r10);
    }

    static /* synthetic */ void zzj(Object r4, long r5, boolean r7) {
        Unsafe r3 = zze.zza;
        long r6 = (-4) & r5;
        int r8 = r3.getInt(r4, r6);
        int r9 = (((int) r5) & 3) << 3;
        int r10 = (~(255 << r9)) & r8;
        r3.putInt(r4, r6, ((r7 ? 1 : 0) << r9) | r10);
    }

    static void zzk(Object r3, long r4, boolean r5) {
        zze.zzc(r3, r4, r5);
    }

    static void zzl(Object r6, long r7, double r9) {
        zze.zzd(r6, r7, r9);
    }

    static void zzm(Object r3, long r4, float r5) {
        zze.zze(r3, r4, r5);
    }

    static void zzn(Object r3, long r4, int r5) {
        zze.zza.putInt(r3, r4, r5);
    }

    static void zzo(Object r7, long r8, long r10) {
        zze.zza.putLong(r7, r8, r10);
    }

    static void zzp(Object r3, long r4, Object r5) {
        zze.zza.putObject(r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ boolean zzq(Object r3, long r4) {
        if (((byte) ((zze.zza.getInt(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zzr(Object r3, long r4) {
        if (((byte) ((zze.zza.getInt(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean zzs(Class r6) {
        int r3 = zzfc.zza;
        Class r4 = zzc;     // Catch: Throwable -> L6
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

    static boolean zzt(Object r3, long r4) {
        return zze.zzf(r3, r4);
    }

    private static int zzu(Class r3) {
        if (zzf == true) goto L5;
        return -1;
    L5:
        return zze.zza.arrayBaseOffset(r3);
    }

    private static int zzv(Class r3) {
        if (zzf == true) goto L5;
        return -1;
    L5:
        return zze.zza.arrayIndexScale(r3);
    }

    private static Field zzw() {
        int r3 = zzfc.zza;
        Field r4 = zzx(Buffer.class, "effectiveDirectAddress");
        if (r4 != null) goto L11;
        Field r5 = zzx(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r5 != null) goto L7;
    L9:
        return null;
    L7:
        if (r5.getType() != Long.TYPE) goto L9;
        return r5;
    L11:
        return r4;
    }

    private static Field zzx(Class r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }
}
