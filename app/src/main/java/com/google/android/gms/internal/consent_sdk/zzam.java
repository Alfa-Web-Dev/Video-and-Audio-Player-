package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam {
    private final Context zza;
    private final AtomicReference zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;
    private final AtomicReference zze;
    private final AtomicReference zzf;
    private final AtomicReference zzg;

    zzam(Application r3) {
        this.zzb = new AtomicReference();
        this.zzc = new AtomicReference();
        this.zzd = new AtomicReference();
        this.zze = new AtomicReference();
        this.zzf = new AtomicReference();
        this.zzg = new AtomicReference();
        this.zza = r3.getApplicationContext();
    }

    public final Object zza(String r3) {
        AtomicReference r4 = this.zzf;
        if (r4.get() == null) goto L18;
        Object r5 = ((Bundle) r4.get()).get(r3);
        if (r5 != null) goto L8;
        return null;
    L8:
        if ((r5 instanceof Boolean) == false) goto L12;
        return (Boolean) r5;
    L12:
        if ((r5 instanceof String) == true) goto L14;
        return null;
    L14:
        return (String) r5;
    L18:
        return null;
    }

    public final void zzb(Context r4) {
        AtomicReference r3 = this.zzf;
        if (r3.get() != null) goto L13;
        r3.set(Wrappers.packageManager(r4).getApplicationInfo(r4.getPackageName(), 128).metaData);     // Catch: Throwable -> L6 PackageManager.NameNotFoundException -> L8
        return;
    L6:
        e = move-exception;
        Log.w("UserMessagingPlatform", "Failed to get metadata. ", e);
        return;
    }

    public final void zzc(Map r8) {
        Log.d("UserMessagingPlatform", "Update Firebase: ".concat(r8.toString()));
        HashMap r3 = new HashMap();
        Iterator r4 = r8.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        String r5 = (String) r4.next();
        r3.put((Enum) ((Method) this.zze.get()).invoke(null, new Object[]{r5}), (Enum) ((Method) this.zzd.get()).invoke(null, new Object[]{r8.get(r5)}));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        Log.w("UserMessagingPlatform", "Failed to invoke the Firebase static method.", e);
        goto L4
    L10:
        AtomicReference r9 = this.zzc;
        if (r9.get() != null) goto L13;
        return;
    L13:
        if (r3.isEmpty() == true) goto L29;
        ((Method) r9.get()).invoke(this.zzb.get(), new Object[]{r3});     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        Log.w("UserMessagingPlatform", "Failed to invoke Firebase method. ", e);
        return;
    }

    public final boolean zzd() {
        AtomicReference r3 = this.zzg;
        if (r3.get() != null) goto L5;
        Context r4 = this.zza;
        if (r4 != null) goto L16;
        r3.set(Boolean.FALSE);
        return false;
    L16:
        Method r5 = FirebaseAnalytics.class.getDeclaredMethod(Constants.GET_INSTANCE, new Class[]{Context.class});     // Catch: Exception -> L13
        this.zzb.set(r5.invoke(null, new Object[]{r4}));     // Catch: Exception -> L13
        Method r6 = FirebaseAnalytics.class.getDeclaredMethod("setConsent", new Class[]{Map.class});     // Catch: Exception -> L13
        this.zzc.set(r6);     // Catch: Exception -> L13
        FirebaseAnalytics.ConsentStatus r7 = FirebaseAnalytics.ConsentStatus.f41748a;     // Catch: Exception -> L13
        FirebaseAnalytics.ConsentType r8 = FirebaseAnalytics.ConsentType.f41751a;     // Catch: Exception -> L13
        Method r9 = FirebaseAnalytics.ConsentStatus.class.getDeclaredMethod("valueOf", new Class[]{String.class});     // Catch: Exception -> L13
        Method r10 = FirebaseAnalytics.ConsentType.class.getDeclaredMethod("valueOf", new Class[]{String.class});     // Catch: Exception -> L13
        this.zzd.set(r9);     // Catch: Exception -> L13
        this.zze.set(r10);     // Catch: Exception -> L13
        this.zzg.set(Boolean.TRUE);
        return true;
    L13:
        e = move-exception;
        Log.w("UserMessagingPlatform", "No Firebase class found. ", e);
        this.zzg.set(Boolean.FALSE);
        return false;
    L5:
        return ((Boolean) r3.get()).booleanValue();
    }
}
