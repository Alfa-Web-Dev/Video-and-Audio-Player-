package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.common.zzh;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class ProviderInstaller {

    @NonNull
    public static final String PROVIDER_NAME = "GmsCore_OpenSSL";
    private static final GoogleApiAvailabilityLight zza = null;
    private static final Object zzb = null;

    @Nullable
    @GuardedBy("ProviderInstaller.lock")
    private static Method zzc;

    @GuardedBy("ProviderInstaller.lock")
    private static boolean zzd;

    public interface ProviderInstallListener {
        void onProviderInstallFailed(int r3, @Nullable Intent r4);

        void onProviderInstalled();
    }

    static {
        zza = GoogleApiAvailabilityLight.getInstance();
        zzb = new Object();
        zzc = null;
        zzd = false;
    }

    public ProviderInstaller() {
    }

    public static void installIfNeeded(@NonNull Context r12) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        Preconditions.checkNotNull(r12, "Context must not be null");
        zza.verifyGooglePlayServicesIsAvailable(r12, 11925000);
        long r3 = SystemClock.uptimeMillis();
        Object r4 = zzb;
        monitor-enter(r4);
        Context r5 = null;
        if (zzd == false) goto L37;
    L17:
        boolean r6 = zzd;     // Catch: Throwable -> L9
        Context r7 = GooglePlayServicesUtilLight.getRemoteContext(r12);     // Catch: Throwable -> L9
        if (r7 == null) goto L27;
        zzd = true;     // Catch: Throwable -> L9
        if (r6 == false) goto L35;
    L26:
        r5 = r7;
        goto L27
    L35:
        zzj.zzb("com.google.android.gms.common.security.ProviderInstallerImpl", "reportRequestStats2", r7.getClassLoader(), new zzi[]{zzi.zzb(Context.class, r12), zzh.zza(r3), zzh.zza(SystemClock.uptimeMillis())});     // Catch: Throwable -> L9 Exception -> L24
    L24:
        e = move-exception;
        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e.toString()));     // Catch: Throwable -> L9
    L27:
        if (r5 == null) goto L31;
        zzb(r5, r12, "com.google.android.gms.common.security.ProviderInstallerImpl");     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L31:
        Log.e("ProviderInstaller", "Failed to get remote context");     // Catch: Throwable -> L9
        throw new GooglePlayServicesNotAvailableException(8);     // Catch: Throwable -> L9
    L37:
        Context r8 = DynamiteModule.load(r12, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.providerinstaller.dynamite").getModuleContext();     // Catch: Throwable -> L9 DynamiteModule.LoadingException -> L11
    L13:
        if (r8 == null) goto L17;
        zzb(r8, r12, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L11:
        e = move-exception;
        Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));     // Catch: Throwable -> L9
        r8 = null;
    L9:
        th = move-exception;
        throw th;
    }

    public static void installIfNeededAsync(@NonNull Context r3, @NonNull ProviderInstallListener r4) {
        Preconditions.checkNotNull(r3, "Context must not be null");
        Preconditions.checkNotNull(r4, "Listener must not be null");
        Preconditions.checkMainThread("Must be called on the UI thread");
        new zza(r3, r4).execute(new Void[0]);
    }

    static /* synthetic */ GoogleApiAvailabilityLight zza() {
        return zza;
    }

    @GuardedBy("ProviderInstaller.lock")
    private static void zzb(Context r3, Context r4, String r5) throws GooglePlayServicesNotAvailableException {
    L7:
        e = move-exception;
        Throwable r6 = e.getCause();
        if (Log.isLoggable("ProviderInstaller", 6) == false) goto L15;
        if (r6 != null) goto L12;
        String r7 = e.toString();
    L13:
        Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(r7)));
        goto L15
    L12:
        r7 = r6.toString();
    L15:
        throw new GooglePlayServicesNotAvailableException(8);
    L3:
        if (zzc != null) goto L5;
        Class<?> r8 = r3.getClassLoader().loadClass(r5);     // Catch: Exception -> L7
        zzc = r8.getMethod("insertProvider", new Class[]{Context.class});     // Catch: Exception -> L7
    L5:
        zzc.invoke(null, new Object[]{r3});     // Catch: Exception -> L7
    }
}
