package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class TwilightManager {
    private static final int SUNRISE = 6;
    private static final int SUNSET = 22;
    private static final String TAG = "TwilightManager";
    private static TwilightManager sInstance;
    private final Context mContext;
    private final LocationManager mLocationManager;
    private final TwilightState mTwilightState;

    private static class TwilightState {
        boolean isNight;
        long nextUpdate;

        TwilightState() {
        }
    }

    @VisibleForTesting
    TwilightManager(@NonNull Context r3, @NonNull LocationManager r4) {
        this.mTwilightState = new TwilightState();
        this.mContext = r3;
        this.mLocationManager = r4;
    }

    static TwilightManager getInstance(@NonNull Context r3) {
        if (sInstance != null) goto L6;
        Context r4 = r3.getApplicationContext();
        sInstance = new TwilightManager(r4, (LocationManager) r4.getSystemService("location"));
    L6:
        return sInstance;
    }

    @SuppressLint({"MissingPermission"})
    private Location getLastKnownLocation() {
        Location r3 = null;
        if (PermissionChecker.checkSelfPermission(this.mContext, "android.permission.ACCESS_COARSE_LOCATION") != 0) goto L5;
        Location r4 = getLastKnownLocationForProvider("network");
    L7:
        if (PermissionChecker.checkSelfPermission(this.mContext, "android.permission.ACCESS_FINE_LOCATION") != 0) goto L9;
        r3 = getLastKnownLocationForProvider("gps");
    L9:
        if (r3 == null) goto L15;
        if (r4 == null) goto L15;
        if (r3.getTime() <= r4.getTime()) goto L14;
        return r3;
    L14:
        return r4;
    L15:
        if (r3 == null) goto L17;
        return r3;
    L17:
        return r4;
    L5:
        r4 = null;
        goto L7
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    private Location getLastKnownLocationForProvider(String r3) {
    L6:
        e = move-exception;
        Log.d(TAG, "Failed to get last known location", e);
        return null;
    L3:
        if (this.mLocationManager.isProviderEnabled(r3) == false) goto L12;
        return this.mLocationManager.getLastKnownLocation(r3);
    L12:
        return null;
    }

    private boolean isStateValid() {
        if (this.mTwilightState.nextUpdate <= System.currentTimeMillis()) goto L6;
        return true;
    L6:
        return false;
    }

    @VisibleForTesting
    static void setInstance(TwilightManager r3) {
        sInstance = r3;
    }

    private void updateState(@NonNull Location r19) {
        TwilightState r3 = this.mTwilightState;
        long r4 = System.currentTimeMillis();
        TwilightCalculator r5 = TwilightCalculator.getInstance();
        r5.calculateTwilight(r4 - 86400000, r19.getLatitude(), r19.getLongitude());
        r5.calculateTwilight(r4, r19.getLatitude(), r19.getLongitude());
        boolean r6 = true;
        if (r5.state != 1) goto L5;
    L4:
        boolean r7 = r6;
        long r14 = r5.sunrise;
        long r8 = r5.sunset;
        r5.calculateTwilight(r4 + 86400000, r19.getLatitude(), r19.getLongitude());
        long r9 = r5.sunrise;
        if (r14 != (-1)) goto L9;
    L18:
        long r15 = r4 + 43200000;
    L19:
        r3.isNight = r7;
        r3.nextUpdate = r15;
        return;
    L9:
        if (r8 == (-1)) goto L18;
        if (r4 <= r8) goto L15;
        r14 = r9;
    L17:
        r15 = r14 + 60000;
        goto L19
    L15:
        if (r4 <= r14) goto L17;
        r14 = r8;
        goto L17
    L5:
        r6 = false;
        goto L4
    }

    boolean isNight() {
        TwilightState r3 = this.mTwilightState;
        if (isStateValid() == true) goto L5;
        Location r4 = getLastKnownLocation();
        if (r4 == null) goto L10;
        updateState(r4);
        return r3.isNight;
    L10:
        Log.i(TAG, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int r5 = Calendar.getInstance().get(11);
        if (r5 >= 6) goto L13;
        return true;
    L13:
        if (r5 >= 22) goto L19;
        return false;
    L19:
        return true;
    L5:
        return r3.isNight;
    }
}
