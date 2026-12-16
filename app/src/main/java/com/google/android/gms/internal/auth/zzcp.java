package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import org.jaudiotagger.tag.reference.Languages;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcp {
    private static volatile zzdh zza;

    static {
    }

    private zzcp() {
    }

    public static zzdh zza(Context r13) {
        monitor-enter(zzcp.class);
        zzdh r3 = zza;     // Catch: Throwable -> L11
        if (r3 != null) goto L77;
        String r4 = Build.TYPE;     // Catch: Throwable -> L11
        String r5 = Build.TAGS;     // Catch: Throwable -> L11
        if (r4.equals(Languages.DEFAULT_ID) == true) goto L14;
        if (r4.equals("userdebug") == true) goto L14;
    L18:
        zzdh r14 = zzdh.zzc();     // Catch: Throwable -> L11
    L19:
        r3 = r14;
        zza = r3;     // Catch: Throwable -> L11
    L14:
        if (r5.contains("dev-keys") == true) goto L21;
        if (r5.contains("test-keys") == false) goto L18;
    L21:
        if (zzcc.zzb() == true) goto L23;
    L25:
        StrictMode.ThreadPolicy r6 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L11
        StrictMode.allowThreadDiskWrites();     // Catch: Throwable -> L32
        File r7 = new File(r13.getDir("phenotype_hermetic", 0), "overrides.txt");     // Catch: Throwable -> L32 RuntimeException -> L35
    L30:
        if (r7.exists() == false) goto L34;
        zzdh r8 = zzdh.zzd(r7);     // Catch: Throwable -> L32
    L38:
        if (r8.zzb() == false) goto L72;
        Object r9 = r8.zza();     // Catch: Throwable -> L32
        BufferedReader r10 = new BufferedReader(new InputStreamReader(new FileInputStream((File) r9)));     // Catch: Throwable -> L32 IOException -> L63
        SimpleArrayMap r11 = new SimpleArrayMap();     // Catch: Throwable -> L47
        HashMap r12 = new HashMap();     // Catch: Throwable -> L47
    L42:
        String r15 = r10.readLine();     // Catch: Throwable -> L47
        if (r15 == null) goto L59;
        String[] r16 = r15.split(" ", 3);     // Catch: Throwable -> L47
        if (r16.length != 3) goto L46;
        String r17 = new String(r16[0]);     // Catch: Throwable -> L47
        String r18 = Uri.decode(new String(r16[1]));     // Catch: Throwable -> L47
        String r19 = (String) r12.get(r16[2]);     // Catch: Throwable -> L47
        if (r19 != null) goto L56;
        String r110 = new String(r16[2]);     // Catch: Throwable -> L47
        r19 = Uri.decode(r110);     // Catch: Throwable -> L47
        if (r19.length() < 1024) goto L54;
        if (r19 != r110) goto L56;
    L54:
        r12.put(r110, r19);     // Catch: Throwable -> L47
    L56:
        if (r11.containsKey(r17) == true) goto L58;
        r11.put(r17, new SimpleArrayMap());     // Catch: Throwable -> L47
    L58:
        ((SimpleArrayMap) r11.get(r17)).put(r18, r19);     // Catch: Throwable -> L47
        goto L42
    L46:
        Log.e("HermeticFileOverrides", "Invalid: " + r15);     // Catch: Throwable -> L47
        goto L42
    L59:
        Log.w("HermeticFileOverrides", "Parsed " + r9.toString() + " for Android package " + r13.getPackageName());     // Catch: Throwable -> L47
        zzci r111 = new zzci(r11);     // Catch: Throwable -> L47
        r10.close();     // Catch: Throwable -> L32 IOException -> L63
        r14 = zzdh.zzd(r111);     // Catch: Throwable -> L32
    L73:
        StrictMode.setThreadPolicy(r6);     // Catch: Throwable -> L11
    L47:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L67
    L69:
        throw th;     // Catch: Throwable -> L32 IOException -> L63
    L67:
        th = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(th, new Object[]{th});     // Catch: Throwable -> L32 Exception -> L81
    L63:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L32
    L72:
        r14 = zzdh.zzc();     // Catch: Throwable -> L32
        goto L73
    L34:
        r8 = zzdh.zzc();     // Catch: Throwable -> L32
    L35:
        e = move-exception;
        Log.e("HermeticFileOverrides", "no data dir", e);     // Catch: Throwable -> L32
        r8 = zzdh.zzc();     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        StrictMode.setThreadPolicy(r6);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L23:
        if (r13.isDeviceProtectedStorage() == true) goto L25;
        r13 = r13.createDeviceProtectedStorageContext();     // Catch: Throwable -> L11
    L77:
        monitor-exit(zzcp.class);     // Catch: Throwable -> L11
        return r3;
    L11:
        th = move-exception;
        throw th;
    }
}
