package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.SideEffectFree;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class DeviceProperties {

    @Nullable
    private static Boolean zza;

    @Nullable
    private static Boolean zzb;

    @Nullable
    private static Boolean zzc;

    @Nullable
    private static Boolean zzd;

    @Nullable
    private static Boolean zze;

    @Nullable
    private static Boolean zzf;

    @Nullable
    private static Boolean zzg;

    @Nullable
    private static Boolean zzh;

    @Nullable
    private static Boolean zzi;

    @Nullable
    private static Boolean zzj;

    @Nullable
    private static Boolean zzk;

    @Nullable
    private static Boolean zzl;

    @Nullable
    private static Boolean zzm;

    @Nullable
    private static Boolean zzn;

    @Nullable
    private static Boolean zzo;

    @Nullable
    private static Boolean zzp;

    @Nullable
    private static Boolean zzq;

    private DeviceProperties() {
    }

    @SideEffectFree
    @KeepForSdk
    public static boolean isAuto(@NonNull Context r3) {
        return zze(r3.getPackageManager());
    }

    @SideEffectFree
    @KeepForSdk
    public static boolean isBstar(@NonNull Context r3) {
        if (zzo != null) goto L11;
        boolean r4 = false;
        if (PlatformVersion.isAtLeastR() == true) goto L7;
    L9:
        zzo = Boolean.valueOf(r4);
        goto L11
    L7:
        if (r3.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE") == false) goto L9;
        r4 = true;
    L11:
        return zzo.booleanValue();
    }

    @KeepForSdk
    public static boolean isFoldable(@NonNull Context r3) {
        if (zzd != null) goto L11;
        boolean r4 = false;
        if (PlatformVersion.isAtLeastR() == true) goto L7;
    L9:
        zzd = Boolean.valueOf(r4);
        goto L11
    L7:
        if (r3.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle") == false) goto L9;
        r4 = true;
    L11:
        return zzd.booleanValue();
    }

    @KeepForSdk
    public static boolean isLatchsky(@NonNull Context r3) {
        if (zzh != null) goto L11;
        PackageManager r4 = r3.getPackageManager();
        boolean r5 = false;
        if (r4.hasSystemFeature("com.google.android.feature.services_updater") == true) goto L7;
    L9:
        zzh = Boolean.valueOf(r5);
        goto L11
    L7:
        if (r4.hasSystemFeature("cn.google.services") == false) goto L9;
        r5 = true;
    L11:
        return zzh.booleanValue();
    }

    @KeepForSdk
    public static boolean isPhone(@NonNull Context r4) {
        if (zza != null) goto L39;
        boolean r3 = true;
        if (isFoldable(r4) == false) goto L7;
    L37:
        zza = Boolean.valueOf(r3);
        goto L39
    L7:
        if (isTablet(r4) == false) goto L9;
    L36:
        r3 = false;
        goto L37
    L9:
        if (isWearable(r4) == true) goto L36;
        if (zzd(r4) == true) goto L36;
        if (zzk != null) goto L16;
        zzk = Boolean.valueOf(r4.getPackageManager().hasSystemFeature("org.chromium.arc"));
    L16:
        if (zzk.booleanValue() == true) goto L36;
        if (isAuto(r4) == true) goto L36;
        if (isTv(r4) == true) goto L36;
        if (zzn != null) goto L25;
        zzn = Boolean.valueOf(r4.getPackageManager().hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE"));
    L25:
        if (zzn.booleanValue() == true) goto L36;
        if (isBstar(r4) == true) goto L36;
        if (isXr(r4) == true) goto L36;
        if (zzq != null) goto L34;
        zzq = Boolean.valueOf(r4.getPackageManager().hasSystemFeature("com.google.desktop.gms"));
    L34:
        if (zzq.booleanValue() == true) goto L36;
    L39:
        return zza.booleanValue();
    }

    @KeepForSdk
    public static boolean isPhoneGo(@NonNull Context r3) {
        boolean r4 = false;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (zzb != null) goto L21;
        if (isPhone(r3) == true) goto L10;
    L19:
        zzb = Boolean.valueOf(r4);
        goto L21
    L10:
        if (zzi != null) goto L15;
        ActivityManager r5 = (ActivityManager) r3.getSystemService("activity");
        if (r5 == null) goto L15;
        zzi = Boolean.valueOf(r5.isLowRamDevice());
    L15:
        if (Objects.equal(zzi, Boolean.TRUE) == false) goto L19;
        if (Build.VERSION.SDK_INT < 27) goto L19;
        r4 = true;
    L21:
        return zzb.booleanValue();
    }

    @KeepForSdk
    public static boolean isSevenInchTablet(@NonNull Context r3) {
        return zza(r3.getResources());
    }

    @KeepForSdk
    public static boolean isSidewinder(@NonNull Context r3) {
        return zzc(r3);
    }

    @KeepForSdk
    public static boolean isTablet(@NonNull Context r3) {
        return isTablet(r3.getResources());
    }

    @SideEffectFree
    @KeepForSdk
    public static boolean isTv(@NonNull Context r3) {
        return zzf(r3.getPackageManager());
    }

    @KeepForSdk
    public static boolean isUserBuild() {
        int r3 = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    @KeepForSdk
    public static boolean isWearable(@NonNull Context r3) {
        return zzb(r3.getPackageManager());
    }

    @KeepForSdk
    @TargetApi(26)
    public static boolean isWearableWithoutPlayStore(@NonNull Context r3) {
        if (isWearable(r3) == false) goto L7;
        if (PlatformVersion.isAtLeastN() == true) goto L7;
        return true;
    L7:
        if (zzc(r3) == true) goto L9;
        return false;
    L9:
        if (PlatformVersion.isAtLeastO() == true) goto L11;
        return true;
    L11:
        if (PlatformVersion.isAtLeastR() == false) goto L18;
        return true;
    L18:
        return false;
    }

    @SideEffectFree
    @KeepForSdk
    public static boolean isXr(@NonNull Context r3) {
        return zzg(r3.getPackageManager());
    }

    public static boolean zza(@NonNull Resources r3) {
        boolean r4 = false;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (zze != null) goto L14;
        Configuration r5 = r3.getConfiguration();
        if ((r5.screenLayout & 15) <= 3) goto L10;
    L12:
        zze = Boolean.valueOf(r4);
        goto L14
    L10:
        if (r5.smallestScreenWidthDp < 600) goto L12;
        r4 = true;
    L14:
        return zze.booleanValue();
    }

    @SideEffectFree
    public static boolean zzb(@NonNull PackageManager r3) {
        if (zzf != null) goto L6;
        zzf = Boolean.valueOf(r3.hasSystemFeature("android.hardware.type.watch"));
    L6:
        return zzf.booleanValue();
    }

    public static boolean zzc(@NonNull Context r3) {
        if (zzg != null) goto L6;
        zzg = Boolean.valueOf(r3.getPackageManager().hasSystemFeature("cn.google"));
    L6:
        return zzg.booleanValue();
    }

    public static boolean zzd(@NonNull Context r3) {
        if (zzj != null) goto L10;
        if (PlatformVersion.isAtLeastO() == false) goto L7;
        boolean r4 = r3.getPackageManager().hasSystemFeature("android.hardware.type.embedded");
    L8:
        zzj = Boolean.valueOf(r4);
        goto L10
    L7:
        r4 = r3.getPackageManager().hasSystemFeature("android.hardware.type.iot");
    L10:
        return zzj.booleanValue();
    }

    @SideEffectFree
    public static boolean zze(@NonNull PackageManager r3) {
        if (zzl != null) goto L11;
        boolean r4 = false;
        if (PlatformVersion.isAtLeastO() == true) goto L7;
    L9:
        zzl = Boolean.valueOf(r4);
        goto L11
    L7:
        if (r3.hasSystemFeature("android.hardware.type.automotive") == false) goto L9;
        r4 = true;
    L11:
        return zzl.booleanValue();
    }

    @SideEffectFree
    public static boolean zzf(@NonNull PackageManager r3) {
        if (zzm != null) goto L16;
        boolean r4 = true;
        if (r3.hasSystemFeature("com.google.android.tv") == false) goto L7;
    L14:
        zzm = Boolean.valueOf(r4);
        goto L16
    L7:
        if (r3.hasSystemFeature("android.hardware.type.television") == true) goto L14;
        if (r3.hasSystemFeature("android.software.leanback") == true) goto L14;
        if (r3.hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE") == true) goto L14;
        r4 = false;
    L16:
        return zzm.booleanValue();
    }

    @SideEffectFree
    public static boolean zzg(@NonNull PackageManager r3) {
        if (zzp != null) goto L6;
        zzp = Boolean.valueOf(r3.hasSystemFeature("android.software.xr.api.spatial"));
    L6:
        return zzp.booleanValue();
    }

    @KeepForSdk
    public static boolean isTablet(@NonNull Resources r4) {
        boolean r3 = false;
        if (r4 != null) goto L6;
        return false;
    L6:
        if (zzc != null) goto L15;
        if ((r4.getConfiguration().screenLayout & 15) <= 3) goto L11;
    L9:
        r3 = true;
    L13:
        zzc = Boolean.valueOf(r3);
        goto L15
    L11:
        if (zza(r4) == false) goto L13;
    L15:
        return zzc.booleanValue();
    }
}
