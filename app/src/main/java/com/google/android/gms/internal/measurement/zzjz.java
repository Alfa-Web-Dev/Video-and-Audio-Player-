package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.common.base.Optional;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import org.jaudiotagger.tag.reference.Languages;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjz {
    private static volatile Optional zza;

    static {
    }

    private zzjz() {
    }

    public static Optional zza(Context r16) {
        Optional r3 = zza;
        if (r3 == null) goto L5;
        return r3;
    L5:
        monitor-enter(zzjz.class);
        Optional r4 = zza;     // Catch: Throwable -> L13
        if (r4 != null) goto L79;
        String r5 = Build.TYPE;     // Catch: Throwable -> L13
        String r6 = Build.TAGS;     // Catch: Throwable -> L13
        int r7 = zzkb.zza;     // Catch: Throwable -> L13
        if (r5.equals(Languages.DEFAULT_ID) == true) goto L16;
        if (r5.equals("userdebug") == true) goto L16;
    L20:
        r4 = Optional.d();     // Catch: Throwable -> L13
    L76:
        zza = r4;     // Catch: Throwable -> L13
    L16:
        if (r6.contains("dev-keys") == true) goto L22;
        if (r6.contains("test-keys") == false) goto L20;
    L22:
        if (zzjm.zza() == true) goto L24;
    L26:
        Context r8 = r16;
    L27:
        StrictMode.ThreadPolicy r9 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L13
        StrictMode.allowThreadDiskWrites();     // Catch: Throwable -> L34
        char r10 = 0;
        File r11 = new File(r8.getDir("phenotype_hermetic", 0), "overrides.txt");     // Catch: Throwable -> L34 RuntimeException -> L37
    L32:
        if (r11.exists() == false) goto L36;
        Optional r12 = Optional.i(r11);     // Catch: Throwable -> L34
    L40:
        if (r12.h() == false) goto L74;
        File r13 = (File) r12.g();     // Catch: Throwable -> L34
        BufferedReader r14 = new BufferedReader(new InputStreamReader(new FileInputStream(r13)));     // Catch: Throwable -> L34 IOException -> L65
        SimpleArrayMap r15 = new SimpleArrayMap();     // Catch: Throwable -> L49
        HashMap r17 = new HashMap();     // Catch: Throwable -> L49
    L44:
        String r18 = r14.readLine();     // Catch: Throwable -> L49
        if (r18 == null) goto L61;
        String[] r19 = r18.split(" ", 3);     // Catch: Throwable -> L49
        if (r19.length != 3) goto L48;
        String r110 = new String(r19[r10]);     // Catch: Throwable -> L49
        String r111 = Uri.decode(new String(r19[1]));     // Catch: Throwable -> L49
        String r112 = (String) r17.get(r19[2]);     // Catch: Throwable -> L49
        if (r112 != null) goto L57;
        String r113 = new String(r19[2]);     // Catch: Throwable -> L49
        r112 = Uri.decode(r113);     // Catch: Throwable -> L49
        if (r112.length() < 1024) goto L56;
        if (r112 != r113) goto L57;
    L56:
        r17.put(r113, r112);     // Catch: Throwable -> L49
    L57:
        SimpleArrayMap r20 = (SimpleArrayMap) r15.get(r110);     // Catch: Throwable -> L49
        if (r20 != null) goto L60;
        r20 = new SimpleArrayMap();     // Catch: Throwable -> L49
        r15.put(r110, r20);     // Catch: Throwable -> L49
    L60:
        r20.put(r111, r112);     // Catch: Throwable -> L49
        r10 = 0;
        goto L44
    L48:
        StringBuilder r114 = new StringBuilder(r18.length() + 9);     // Catch: Throwable -> L49
        r114.append("Invalid: ");     // Catch: Throwable -> L49
        r114.append(r18);     // Catch: Throwable -> L49
        Log.e("HermeticFileOverrides", r114.toString());     // Catch: Throwable -> L49
        goto L44
    L61:
        String r21 = r13.toString();     // Catch: Throwable -> L49
        String r22 = r8.getPackageName();     // Catch: Throwable -> L49
        StringBuilder r115 = new StringBuilder((r21.length() + 28) + String.valueOf(r22).length());     // Catch: Throwable -> L49
        r115.append("Parsed ");     // Catch: Throwable -> L49
        r115.append(r21);     // Catch: Throwable -> L49
        r115.append(" for Android package ");     // Catch: Throwable -> L49
        r115.append(r22);     // Catch: Throwable -> L49
        Log.w("HermeticFileOverrides", r115.toString());     // Catch: Throwable -> L49
        zzjt r23 = new zzjt(r15);     // Catch: Throwable -> L49
        r14.close();     // Catch: Throwable -> L34 IOException -> L65
        r4 = Optional.i(r23);     // Catch: Throwable -> L34
    L75:
        StrictMode.setThreadPolicy(r9);     // Catch: Throwable -> L13
    L49:
        th = move-exception;
        r14.close();     // Catch: Throwable -> L69
        throw th;     // Catch: Throwable -> L34 IOException -> L65
    L69:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L34 IOException -> L65
        throw th;     // Catch: Throwable -> L34 IOException -> L65
    L65:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L34
    L74:
        r4 = Optional.d();     // Catch: Throwable -> L34
        goto L75
    L36:
        r12 = Optional.d();     // Catch: Throwable -> L34
    L37:
        e = move-exception;
        Log.e("HermeticFileOverrides", "no data dir", e);     // Catch: Throwable -> L34
        r12 = Optional.d();     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        StrictMode.setThreadPolicy(r9);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L24:
        if (r16.isDeviceProtectedStorage() == true) goto L26;
        r8 = r16.createDeviceProtectedStorageContext();     // Catch: Throwable -> L13
    L79:
        monitor-exit(zzjz.class);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    }
}
