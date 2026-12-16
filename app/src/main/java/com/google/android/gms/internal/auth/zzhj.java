package com.google.android.gms.internal.auth;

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
final class zzhj {
    static final boolean zza = false;
    private static final Unsafe zzb = null;
    private static final Class zzc = null;
    private static final boolean zzd = false;
    private static final zzhi zze = null;
    private static final boolean zzf = false;
    private static final boolean zzg = false;

    static {
        Unsafe r3 = zzg();
        zzb = r3;
        int r4 = zzds.zza;
        zzc = Memory.class;
        Class r5 = Long.TYPE;
        boolean r6 = zzs(r5);
        zzd = r6;
        Class r7 = Integer.TYPE;
        boolean r8 = zzs(r7);
        zzhi r9 = null;
        if (r3 == null) goto L9;
        if (r6 == false) goto L7;
        r9 = new zzhh(r3);
        goto L9
    L7:
        if (r8 == false) goto L9;
        r9 = new zzhg(r3);
    L9:
        zze = r9;
        boolean r10 = true;
        if (r9 != null) goto L38;
    L11:
        boolean r11 = false;
    L19:
        zzf = r11;
        zzhi r12 = zze;
        if (r12 != null) goto L40;
    L21:
        boolean r13 = false;
    L27:
        zzg = r13;
        zzw(byte[].class);
        zzw(boolean[].class);
        zzx(boolean[].class);
        zzw(int[].class);
        zzx(int[].class);
        zzw(long[].class);
        zzx(long[].class);
        zzw(float[].class);
        zzx(float[].class);
        zzw(double[].class);
        zzx(double[].class);
        zzw(Object[].class);
        zzx(Object[].class);
        Field r14 = zzy();
        if (r14 == null) goto L33;
        zzhi r15 = zze;
        if (r15 == null) goto L33;
        r15.zza.objectFieldOffset(r14);
    L33:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L36;
        r10 = false;
    L36:
        zza = r10;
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
        zzh(th);
        goto L21
    L38:
        Class<?> r17 = r9.zza.getClass();     // Catch: Throwable -> L17
        r17.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r17.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L17
        if (zzy() == null) goto L11;
        r11 = true;
    L17:
        th = move-exception;
        zzh(th);
        goto L11
    }

    private zzhj() {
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
        return (Unsafe) AccessController.doPrivileged(new zzhf());
    L4:
        return null;
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable r4) {
        Logger.getLogger(zzhj.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
    }

    static /* synthetic */ void zzi(Object r4, long r5, boolean r7) {
        zzhi r3 = zze;
        long r6 = (-4) & r5;
        int r8 = r3.zza.getInt(r4, r6);
        int r9 = ((~((int) r5)) & 3) << 3;
        int r10 = (~(255 << r9)) & r8;
        r3.zza.putInt(r4, r6, ((r7 ? 1 : 0) << r9) | r10);
    }

    static /* synthetic */ void zzj(Object r4, long r5, boolean r7) {
        zzhi r3 = zze;
        long r6 = (-4) & r5;
        int r8 = r3.zza.getInt(r4, r6);
        int r9 = (((int) r5) & 3) << 3;
        int r10 = (~(255 << r9)) & r8;
        r3.zza.putInt(r4, r6, ((r7 ? 1 : 0) << r9) | r10);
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
        int r3 = zzds.zza;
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

    static boolean zzu() {
        return zzg;
    }

    static boolean zzv() {
        return zzf;
    }

    private static int zzw(Class r3) {
        if (zzg == true) goto L5;
        return -1;
    L5:
        return zze.zza.arrayBaseOffset(r3);
    }

    private static int zzx(Class r3) {
        if (zzg == true) goto L5;
        return -1;
    L5:
        return zze.zza.arrayIndexScale(r3);
    }

    private static Field zzy() {
        int r3 = zzds.zza;
        Field r4 = zzz(Buffer.class, "effectiveDirectAddress");
        if (r4 != null) goto L11;
        Field r5 = zzz(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r5 != null) goto L7;
    L9:
        return null;
    L7:
        if (r5.getType() != Long.TYPE) goto L9;
        return r5;
    L11:
        return r4;
    }

    private static Field zzz(Class r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }
}
