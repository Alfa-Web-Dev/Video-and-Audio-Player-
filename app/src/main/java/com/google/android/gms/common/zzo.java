package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
final class zzo {
    static final zzm zza = null;
    static final zzm zzb = null;
    static final zzm zzc = null;
    static final zzm zzd = null;
    static final zzm zze = null;
    static final zzm zzf = null;

    @VisibleForTesting(otherwise = 2)
    static volatile com.google.android.gms.common.internal.zzad zzg;
    public static final /* synthetic */ int zzh = 0;
    private static final Object zzi = null;

    @Nullable
    private static Context zzj;

    static {
        zza = new zzd(zzj.zzf("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
        zzb = new zze(zzj.zzf("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
        zzc = new zzf(zzj.zzf("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        zzd = new zzg(zzj.zzf("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        zze = new zzh(zzj.zzf("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        zzf = new zzi(zzj.zzf("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        zzi = new Object();
    }

    static synchronized void zza(Context r3) {
        monitor-enter(zzo.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzj != null) goto L14;
        if (r3 == null) goto L12;
        zzj = r3.getApplicationContext();     // Catch: Throwable -> L10
        monitor-exit(zzo.class);
        return;
    L12:
        monitor-exit(zzo.class);
        return;
    L14:
        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");     // Catch: Throwable -> L10
        monitor-exit(zzo.class);
    }

    @VisibleForTesting(otherwise = 2)
    static void zzb() throws DynamiteModule.LoadingException {
        if (zzg == null) goto L5;
        return;
    L5:
        Preconditions.checkNotNull(zzj);
        Object r3 = zzi;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (zzg != null) goto L12;
        zzg = com.google.android.gms.common.internal.zzac.zzb(DynamiteModule.load(zzj, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates").instantiate("com.google.android.gms.common.GoogleCertificatesImpl"));     // Catch: Throwable -> L10
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L10
    }

    static zzy zzc(zzw r5) {
        StrictMode.ThreadPolicy r3 = StrictMode.allowThreadDiskReads();
        Preconditions.checkNotNull(zzj);     // Catch: Throwable -> L9
        zzb();     // Catch: Throwable -> L9 DynamiteModule.LoadingException -> L26
        Preconditions.checkNotNull(zzj);     // Catch: Throwable -> L9
        zzp r4 = r5.zzb(zzj);     // Catch: Throwable -> L9
    L11:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);     // Catch: Throwable -> L9
        zzy r6 = zzy.zzd("module call", e);     // Catch: Throwable -> L9
    L28:
        StrictMode.setThreadPolicy(r3);
        return r6;
    L7:
        if (r5.zza() == false) goto L13;
        zzr r7 = zzg.zzf(r4);     // Catch: Throwable -> L9 RemoteException -> L11
    L15:
        if (r7.zza() == false) goto L17;
        r6 = zzy.zzf(r7.zze(), r7.zzc());     // Catch: Throwable -> L9
        goto L28
    L17:
        String r8 = r7.zzb();     // Catch: Throwable -> L9
        if (r7.zzd() != 4) goto L20;
        PackageManager.NameNotFoundException r9 = new PackageManager.NameNotFoundException();     // Catch: Throwable -> L9
    L22:
        if (r8 != null) goto L24;
        r8 = "error checking package certificate";
    L24:
        r6 = zzy.zzg(r7.zze(), r7.zzd(), r8, r9);     // Catch: Throwable -> L9
        goto L28
    L20:
        r9 = null;
        goto L22
    L13:
        r7 = zzg.zzh(r4);     // Catch: Throwable -> L9 RemoteException -> L11
        goto L15
    L26:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);     // Catch: Throwable -> L9
        r6 = zzy.zzd("module init: ".concat(String.valueOf(e.getMessage())), e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        StrictMode.setThreadPolicy(r3);
        throw th;
    }

    @Deprecated
    static zzy zzd(String r3, zzj r4, boolean r5, boolean r6) {
        StrictMode.ThreadPolicy r7 = StrictMode.allowThreadDiskReads();
        zzy r8 = zzf(r3, r4, r5, r6);     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r7);
        return r8;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r7);
        throw th;
    }

    static /* synthetic */ String zze(boolean r3, String r4, zzj r5) {
        if (r3 == false) goto L4;
    L6:
        String r6 = "not allowed";
    L7:
        MessageDigest r7 = AndroidUtilsLight.zza("SHA-256");
        Preconditions.checkNotNull(r7);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", new Object[]{r6, r4, Hex.bytesToStringLowercase(r7.digest(r5.zzc())), Boolean.valueOf(r3), "12451000.false"});
    L4:
        if (zzf(r4, r5, true, false).zza == false) goto L6;
        r6 = "debug cert rejected";
        goto L7
    }

    @Deprecated
    private static zzy zzf(final String r4, final zzj r5, final boolean r6, boolean r7) {
        zzb();     // Catch: DynamiteModule.LoadingException -> L14
        Preconditions.checkNotNull(zzj);
        zzt r3 = new zzt(r4, r5, r6, r7);
        if (zzg.zze(r3, ObjectWrapper.wrap(zzj.getPackageManager())) == false) goto L10;
        return zzy.zzb();
    L10:
        return new zzx(new zzl(r6, r4, r5), null);
    L11:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        return zzy.zzd("module call", e);
    L14:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        return zzy.zzd("module init: ".concat(String.valueOf(e.getMessage())), e);
    }
}
