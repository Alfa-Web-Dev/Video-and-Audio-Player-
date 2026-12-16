package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcb {
    public static final Uri zza = null;
    public static final Uri zzb = null;
    public static final Pattern zzc = null;
    public static final Pattern zzd = null;
    static HashMap zze;
    static final HashMap zzf = null;
    static final HashMap zzg = null;
    static final HashMap zzh = null;
    static final HashMap zzi = null;
    static boolean zzj;
    static final String[] zzk = null;
    private static final AtomicBoolean zzl = null;
    private static Object zzm;

    static {
        zza = Uri.parse("content://com.google.android.gsf.gservices");
        zzb = Uri.parse("content://com.google.android.gsf.gservices/prefix");
        zzc = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        zzd = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        zzl = new AtomicBoolean();
        zzf = new HashMap(16, 1.0f);
        zzg = new HashMap(16, 1.0f);
        zzh = new HashMap(16, 1.0f);
        zzi = new HashMap(16, 1.0f);
        zzk = new String[0];
    }

    public zzcb() {
    }

    public static String zza(ContentResolver r10, String r11, String r12) {
        monitor-enter(zzcb.class);
        String r3 = null;
        if (zze != null) goto L10;
        zzl.set(false);     // Catch: Throwable -> L7
        zze = new HashMap(16, 1.0f);     // Catch: Throwable -> L7
        zzm = new Object();     // Catch: Throwable -> L7
        zzj = false;     // Catch: Throwable -> L7
        r10.registerContentObserver(zza, true, new zzca(null));     // Catch: Throwable -> L7
    L12:
        Object r4 = zzm;     // Catch: Throwable -> L7
        if (zze.containsKey(r11) == false) goto L20;
        String r13 = (String) zze.get(r11);     // Catch: Throwable -> L7
        if (r13 == null) goto L18;
        r3 = r13;
    L18:
        monitor-exit(zzcb.class);     // Catch: Throwable -> L7
        return r3;
    L20:
        int r5 = zzk.length;     // Catch: Throwable -> L7
        monitor-exit(zzcb.class);     // Catch: Throwable -> L7
        Cursor r14 = r10.query(zza, null, null, new String[]{r11}, null);
        if (r14 != null) goto L46;
        return null;
    L46:
    L30:
        th = move-exception;
        r14.close();
        throw th;
    L26:
        if (r14.moveToFirst() == true) goto L32;
        zzc(r4, r11, null);     // Catch: Throwable -> L30
        r14.close();
        return null;
    L32:
        String r15 = r14.getString(1);     // Catch: Throwable -> L30
        r14.close();
        if (r15 != null) goto L36;
    L38:
        zzc(r4, r11, r15);
        if (r15 == null) goto L41;
        return r15;
    L41:
        return null;
    L36:
        if (r15.equals(null) == false) goto L38;
        r15 = null;
        goto L38
    L10:
        if (zzl.getAndSet(false) == false) goto L12;
        zze.clear();     // Catch: Throwable -> L7
        zzf.clear();     // Catch: Throwable -> L7
        zzg.clear();     // Catch: Throwable -> L7
        zzh.clear();     // Catch: Throwable -> L7
        zzi.clear();     // Catch: Throwable -> L7
        zzm = new Object();     // Catch: Throwable -> L7
        zzj = false;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean zzb() {
        return zzl;
    }

    private static void zzc(Object r3, String r4, String r5) {
        monitor-enter(zzcb.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3 != zzm) goto L9;
        zze.put(r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(zzcb.class);     // Catch: Throwable -> L7
    }
}
