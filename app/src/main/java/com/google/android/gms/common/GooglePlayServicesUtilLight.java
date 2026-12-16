package com.google.android.gms.common;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public class GooglePlayServicesUtilLight {

    @KeepForSdk
    static final int GMS_AVAILABILITY_NOTIFICATION_ID = 10436;

    @KeepForSdk
    static final int GMS_GENERAL_ERROR_NOTIFICATION_ID = 39789;

    @NonNull
    @KeepForSdk
    public static final String GOOGLE_PLAY_GAMES_PACKAGE = "com.google.android.play.games";

    @NonNull
    @KeepForSdk
    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @KeepForSdk
    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 12451000;

    @NonNull
    @KeepForSdk
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";

    @NonNull
    @KeepForSdk
    public static final String GOOGLE_SERVICES_FRAMEWORK_PACKAGE = "com.google.android.gsf";

    @KeepForSdk
    @Deprecated
    static final AtomicBoolean sCanceledAvailabilityNotification = null;

    @VisibleForTesting
    public static boolean zza = false;

    @VisibleForTesting
    public static boolean zzb = false;
    private static final AtomicBoolean zzc = null;

    static {
        sCanceledAvailabilityNotification = new AtomicBoolean();
        zzc = new AtomicBoolean();
    }

    @KeepForSdk
    GooglePlayServicesUtilLight() {
    }

    @KeepForSdk
    @Deprecated
    public static void cancelAvailabilityErrorNotifications(@NonNull Context r3) {
        if (sCanceledAvailabilityNotification.getAndSet(true) == true) goto L15;
        NotificationManager r4 = (NotificationManager) r3.getSystemService("notification");     // Catch: SecurityException -> L9
        if (r4 == null) goto L14;
        r4.cancel(GMS_AVAILABILITY_NOTIFICATION_ID);     // Catch: SecurityException -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e);
        return;
    }

    @ShowFirstParty
    @KeepForSdk
    public static void enableUsingApkIndependentContext() {
        zzc.set(true);
    }

    @KeepForSdk
    @Deprecated
    public static void ensurePlayServicesAvailable(@NonNull Context r3, int r4) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int r5 = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r3, r4);
        if (r5 == 0) goto L10;
        Intent r6 = GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(r3, r5, "e");
        StringBuilder r7 = new StringBuilder(String.valueOf(r5).length() + 46);
        r7.append("GooglePlayServices not available due to error ");
        r7.append(r5);
        Log.e("GooglePlayServicesUtil", r7.toString());
        if (r6 != null) goto L9;
        throw new GooglePlayServicesNotAvailableException(r5);
    L9:
        throw new GooglePlayServicesRepairableException(r5, "Google Play Services not available", r6);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static int getApkVersion(@NonNull Context r3) {
        return r3.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
    L6:
        Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
        return 0;
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static int getClientVersion(@NonNull Context r3) {
        Preconditions.checkState(true);
        return ClientLibraryUtils.getClientVersion(r3, r3.getPackageName());
    }

    @Nullable
    @KeepForSdk
    @Deprecated
    public static PendingIntent getErrorPendingIntent(int r3, @NonNull Context r4, int r5) {
        return GoogleApiAvailabilityLight.getInstance().getErrorResolutionPendingIntent(r4, r3, r5);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static String getErrorString(int r3) {
        return ConnectionResult.zza(r3);
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public static Intent getGooglePlayServicesAvailabilityRecoveryIntent(int r3) {
        return GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(null, r3, null);
    }

    @Nullable
    @KeepForSdk
    public static Context getRemoteContext(@NonNull Context r3) {
        return r3.createPackageContext("com.google.android.gms", 3);
    L4:
        return null;
    }

    @Nullable
    @KeepForSdk
    public static Resources getRemoteResource(@NonNull Context r3) {
        return r3.getPackageManager().getResourcesForApplication("com.google.android.gms");
    L4:
        return null;
    }

    @ShowFirstParty
    @KeepForSdk
    public static boolean honorsDebugCertificates(@NonNull Context r5) {
        if (zzb == true) goto L26;
        PackageManagerWrapper r3 = Wrappers.packageManager(r5);     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
        if (Build.VERSION.SDK_INT < 28) goto L7;
        int r4 = 134217792;
    L8:
        PackageInfo r6 = r3.getPackageInfo("com.google.android.gms", r4);     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
        GoogleSignatureVerifier.getInstance(r5);     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
        if (r6 != null) goto L11;
    L19:
        zza = false;     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
    L20:
        zzb = true;
        goto L26
    L11:
        if (GoogleSignatureVerifier.zza(r6, false) == true) goto L19;
        if (GoogleSignatureVerifier.zza(r6, true) == false) goto L19;
        zza = true;     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
        goto L20
    L7:
        r4 = 64;
    L17:
        e = move-exception;
        Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);     // Catch: Throwable -> L15
        zzb = true;
    L26:
        if (zza == false) goto L28;
    L31:
        return true;
    L28:
        if (DeviceProperties.isUserBuild() == false) goto L31;
        return false;
    L15:
        th = move-exception;
        zzb = true;
        throw th;
    }

    @HideFirstParty
    @KeepForSdk
    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context r3) {
        return isGooglePlayServicesAvailable(r3, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    @KeepForSdk
    @Deprecated
    public static boolean isGooglePlayServicesUid(@NonNull Context r3, int r4) {
        return UidVerifier.isGooglePlayServicesUid(r3, r4);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean isPlayServicesPossiblyUpdating(@NonNull Context r3, int r4) {
        if (r4 != 18) goto L5;
        return true;
    L5:
        if (r4 == 1) goto L7;
        return false;
    L7:
        return zza(r3, "com.google.android.gms");
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean isPlayStorePossiblyUpdating(@NonNull Context r3, int r4) {
        if (r4 == 9) goto L5;
        return false;
    L5:
        return zza(r3, "com.android.vending");
    }

    @KeepForSdk
    public static boolean isRestrictedUserProfile(@NonNull Context r3) {
        Object r4 = r3.getSystemService("user");
        Preconditions.checkNotNull(r4);
        Bundle r5 = ((UserManager) r4).getApplicationRestrictions(r3.getPackageName());
        if (r5 != null) goto L5;
        return false;
    L5:
        if ("true".equals(r5.getString("restricted_profile")) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean isSidewinderDevice(@NonNull Context r3) {
        return DeviceProperties.isSidewinder(r3);
    }

    @KeepForSdk
    @Deprecated
    public static boolean isUserRecoverableError(int r3) {
        if (r3 != 1) goto L5;
    L12:
        return true;
    L5:
        if (r3 == 2) goto L12;
        if (r3 == 3) goto L12;
        if (r3 == 9) goto L12;
        return false;
    }

    @KeepForSdk
    @Deprecated
    public static boolean uidHasPackageName(@NonNull Context r3, int r4, @NonNull String r5) {
        return UidVerifier.uidHasPackageName(r3, r4, r5);
    }

    static boolean zza(Context r5, String r6) {
        boolean r3 = r6.equals("com.google.android.gms");
        Iterator<PackageInstaller.SessionInfo> r4 = r5.getPackageManager().getPackageInstaller().getAllSessions().iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        if (r6.equals(r4.next().getAppPackageName()) == false) goto L6;
        return true;
    L10:
        ApplicationInfo r7 = r5.getPackageManager().getApplicationInfo(r6, 8192);
        if (r3 == false) goto L15;
        return r7.enabled;
    L15:
        if (r7.enabled == false) goto L19;
        if (isRestrictedUserProfile(r5) == true) goto L19;
        return true;
    L19:
        return false;
    }

    @KeepForSdk
    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context r11, int r12) {
        r11.getResources().getString(R.string.common_google_play_services_unknown_issue);     // Catch: Throwable -> L5
    L7:
        if ("com.google.android.gms".equals(r11.getPackageName()) == true) goto L21;
        if (zzc.get() == true) goto L21;
        int r3 = com.google.android.gms.common.internal.zzae.zzb(r11);
        if (r3 == 0) goto L19;
        if (r3 == GOOGLE_PLAY_SERVICES_VERSION_CODE) goto L21;
        throw new GooglePlayServicesIncorrectManifestValueException(r3);
    L19:
        throw new GooglePlayServicesMissingManifestValueException();
    L21:
        if (DeviceProperties.isWearableWithoutPlayStore(r11) == false) goto L23;
    L25:
        boolean r4 = false;
    L26:
        if (r12 < 0) goto L28;
        boolean r5 = true;
    L29:
        Preconditions.checkArgument(r5);
        String r6 = r11.getPackageName();
        PackageManager r7 = r11.getPackageManager();
        if (r4 == true) goto L74;
        PackageInfo r9 = null;
    L72:
    L70:
        Log.w("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play services, but they are missing."));
        return 1;
    L41:
        if (Build.VERSION.SDK_INT < 28) goto L43;
        int r8 = 134217792;
    L44:
        PackageInfo r10 = r7.getPackageInfo("com.google.android.gms", r8);     // Catch: PackageManager.NameNotFoundException -> L70
        GoogleSignatureVerifier.getInstance(r11);
        if (GoogleSignatureVerifier.zza(r10, true) == true) goto L48;
        Log.w("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play services, but their signature is invalid."));
    L80:
        return 9;
    L48:
        if (r4 == false) goto L52;
        Preconditions.checkNotNull(r9);
        if (GoogleSignatureVerifier.zza(r9, true) == true) goto L52;
        Log.w("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play Store, but its signature is invalid."));
    L52:
        if (r4 == false) goto L58;
        if (r9 == null) goto L58;
        if (r9.signatures[0].equals(r10.signatures[0]) == true) goto L58;
        Log.w("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
    L58:
        if (com.google.android.gms.common.util.zzb.zza(r10.versionCode) >= com.google.android.gms.common.util.zzb.zza(r12)) goto L60;
        int r13 = r10.versionCode;
        int r14 = String.valueOf(r6).length();
        StringBuilder r15 = new StringBuilder((((r14 + 49) + String.valueOf(r12).length()) + 11) + String.valueOf(r13).length());
        r15.append("Google Play services out of date for ");
        r15.append(r6);
        r15.append(".  Requires ");
        r15.append(r12);
        r15.append(" but found ");
        r15.append(r13);
        Log.w("GooglePlayServicesUtil", r15.toString());
        return 2;
    L60:
        ApplicationInfo r16 = r10.applicationInfo;
        if (r16 != null) goto L67;
        r16 = r7.getApplicationInfo("com.google.android.gms", 0);     // Catch: PackageManager.NameNotFoundException -> L64
    L64:
        e = move-exception;
        Log.wtf("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires Google Play services, but they're missing when getting application info."), e);
        return 1;
    L67:
        if (r16.enabled == true) goto L69;
        return 3;
    L69:
        return 0;
    L43:
        r8 = 64;
        goto L44
    L74:
    L37:
        Log.w("GooglePlayServicesUtil", String.valueOf(r6).concat(" requires the Google Play Store, but it is missing."));
        goto L80
    L32:
        if (Build.VERSION.SDK_INT < 28) goto L34;
        int r17 = 134225984;
    L35:
        r9 = r7.getPackageInfo("com.android.vending", r17);     // Catch: PackageManager.NameNotFoundException -> L37
        goto L72
    L34:
        r17 = 8256;
        goto L35
    L28:
        r5 = false;
        goto L29
    L23:
        if (DeviceProperties.zzd(r11) == true) goto L25;
        r4 = true;
    L5:
        Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        goto L7
    }
}
