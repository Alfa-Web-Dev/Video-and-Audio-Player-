package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.PendingIntentCompat;
import androidx.media3.common.C;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public class GoogleApiAvailabilityLight {

    @NonNull
    @KeepForSdk
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @KeepForSdk
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;

    @NonNull
    @KeepForSdk
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";

    @KeepForSdk
    static final String TRACKING_SOURCE_DIALOG = "d";

    @KeepForSdk
    static final String TRACKING_SOURCE_NOTIFICATION = "n";
    private static final GoogleApiAvailabilityLight zza = null;

    static {
        GOOGLE_PLAY_SERVICES_VERSION_CODE = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        zza = new GoogleApiAvailabilityLight();
    }

    @KeepForSdk
    GoogleApiAvailabilityLight() {
    }

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static GoogleApiAvailabilityLight getInstance() {
        return zza;
    }

    @KeepForSdk
    public void cancelAvailabilityErrorNotifications(@NonNull Context r3) {
        GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(r3);
    }

    @ShowFirstParty
    @KeepForSdk
    public int getApkVersion(@NonNull Context r3) {
        return GooglePlayServicesUtilLight.getApkVersion(r3);
    }

    @ShowFirstParty
    @KeepForSdk
    public int getClientVersion(@NonNull Context r3) {
        return GooglePlayServicesUtilLight.getClientVersion(r3);
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent getErrorResolutionIntent(int r3) {
        return getErrorResolutionIntent(null, r3, null);
    }

    @Nullable
    @KeepForSdk
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context r3, int r4, int r5) {
        return getErrorResolutionPendingIntent(r3, r4, r5, null);
    }

    @NonNull
    @KeepForSdk
    public String getErrorString(int r3) {
        return GooglePlayServicesUtilLight.getErrorString(r3);
    }

    @HideFirstParty
    @KeepForSdk
    public int isGooglePlayServicesAvailable(@NonNull Context r3) {
        return isGooglePlayServicesAvailable(r3, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean isPlayServicesPossiblyUpdating(@NonNull Context r3, int r4) {
        return GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r3, r4);
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean isPlayStorePossiblyUpdating(@NonNull Context r3, int r4) {
        return GooglePlayServicesUtilLight.isPlayStorePossiblyUpdating(r3, r4);
    }

    @KeepForSdk
    public boolean isUninstalledAppPossiblyUpdating(@NonNull Context r3, @NonNull String r4) {
        return GooglePlayServicesUtilLight.zza(r3, r4);
    }

    @KeepForSdk
    public boolean isUserResolvableError(int r3) {
        return GooglePlayServicesUtilLight.isUserRecoverableError(r3);
    }

    @KeepForSdk
    public void verifyGooglePlayServicesIsAvailable(@NonNull Context r3, int r4) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.ensurePlayServicesAvailable(r3, r4);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent getErrorResolutionIntent(@Nullable Context r4, int r5, @Nullable String r6) {
        if (r5 != 1) goto L5;
    L11:
        if (r4 != null) goto L13;
    L17:
        StringBuilder r7 = new StringBuilder();
        r7.append("gcore_");
        r7.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
        r7.append("-");
        if (TextUtils.isEmpty(r6) == true) goto L20;
        r7.append(r6);
    L20:
        r7.append("-");
        if (r4 == null) goto L23;
        r7.append(r4.getPackageName());
    L23:
        r7.append("-");
        if (r4 != null) goto L32;
    L26:
        String r8 = r7.toString();
        Intent r9 = new Intent("android.intent.action.VIEW");
        Uri.Builder r10 = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (TextUtils.isEmpty(r8) == true) goto L29;
        r10.appendQueryParameter("pcampaignid", r8);
    L29:
        r9.setData(r10.build());
        r9.setPackage("com.android.vending");
        r9.addFlags(524288);
        return r9;
    L32:
        r7.append(Wrappers.packageManager(r4).getPackageInfo(r4.getPackageName(), 0).versionCode);     // Catch: PackageManager.NameNotFoundException -> L31
        goto L26
    L13:
        if (DeviceProperties.isWearableWithoutPlayStore(r4) == false) goto L17;
        Intent r11 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
        r11.setPackage("com.google.android.wearable.app");
        return r11;
    L5:
        if (r5 == 2) goto L11;
        if (r5 == 3) goto L9;
        return null;
    L9:
        Uri r12 = Uri.fromParts("package", "com.google.android.gms", null);
        Intent r13 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r13.setData(r12);
        return r13;
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context r3, int r4, int r5, @Nullable String r6) {
        Intent r7 = getErrorResolutionIntent(r3, r4, r6);
        if (r7 != null) goto L7;
        return null;
    L7:
        return PendingIntentCompat.getActivity(r3, r5, r7, C.BUFFER_FLAG_FIRST_SAMPLE, false);
    }

    @KeepForSdk
    public int isGooglePlayServicesAvailable(@NonNull Context r3, int r4) {
        int r5 = GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(r3, r4);
        if (GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(r3, r5) == false) goto L6;
        return 18;
    L6:
        return r5;
    }
}
