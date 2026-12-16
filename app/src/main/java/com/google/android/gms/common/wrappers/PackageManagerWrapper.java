package com.google.android.gms.common.wrappers;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class PackageManagerWrapper {

    @NonNull
    protected final Context zza;

    public PackageManagerWrapper(@NonNull Context r3) {
        this.zza = r3;
    }

    @KeepForSdk
    public int checkCallingOrSelfPermission(@NonNull String r3) {
        return this.zza.checkCallingOrSelfPermission(r3);
    }

    @KeepForSdk
    public int checkPermission(@NonNull String r3, @NonNull String r4) {
        return this.zza.getPackageManager().checkPermission(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public ApplicationInfo getApplicationInfo(@NonNull String r3, int r4) throws PackageManager.NameNotFoundException {
        return this.zza.getPackageManager().getApplicationInfo(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public CharSequence getApplicationLabel(@NonNull String r4) throws PackageManager.NameNotFoundException {
        Context r3 = this.zza;
        return r3.getPackageManager().getApplicationLabel(r3.getPackageManager().getApplicationInfo(r4, 0));
    }

    @NonNull
    @KeepForSdk
    public Pair<CharSequence, Drawable> getApplicationLabelAndIcon(@NonNull String r4) throws PackageManager.NameNotFoundException {
        Context r3 = this.zza;
        ApplicationInfo r5 = r3.getPackageManager().getApplicationInfo(r4, 0);
        return Pair.create(r3.getPackageManager().getApplicationLabel(r5), r3.getPackageManager().getApplicationIcon(r5));
    }

    @NonNull
    @KeepForSdk
    public PackageInfo getPackageInfo(@NonNull String r3, int r4) throws PackageManager.NameNotFoundException {
        return this.zza.getPackageManager().getPackageInfo(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public String[] getPackagesForUid(int r3) {
        return this.zza.getPackageManager().getPackagesForUid(r3);
    }

    @KeepForSdk
    public boolean isCallerInstantApp() {
        if (Binder.getCallingUid() != Process.myUid()) goto L7;
        return InstantApps.isInstantApp(this.zza);
    L7:
        if (PlatformVersion.isAtLeastO() == false) goto L12;
        Context r3 = this.zza;
        String r4 = r3.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (r4 != null) goto L11;
        return false;
    L11:
        return a.a(r3.getPackageManager(), r4);
    L12:
        return false;
    }

    public final boolean zza(int r3, @NonNull String r4) {
        AppOpsManager r5 = (AppOpsManager) this.zza.getSystemService("appops");     // Catch: SecurityException -> L8
        if (r5 == null) goto L7;
        r5.checkPackage(r3, r4);     // Catch: SecurityException -> L8
        return true;
    L7:
        throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");     // Catch: SecurityException -> L8
    L8:
        return false;
    }
}
