package com.mbridge.msdk.playercommon.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public final class Requirements {
    private static final int DEVICE_CHARGING = 16;
    private static final int DEVICE_IDLE = 8;
    public static final int NETWORK_TYPE_ANY = 1;
    private static final int NETWORK_TYPE_MASK = 7;
    public static final int NETWORK_TYPE_METERED = 4;
    public static final int NETWORK_TYPE_NONE = 0;
    public static final int NETWORK_TYPE_NOT_ROAMING = 3;
    private static final String[] NETWORK_TYPE_STRINGS = null;
    public static final int NETWORK_TYPE_UNMETERED = 2;
    private static final String TAG = "Requirements";
    private final int requirements;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetworkType {
    }

    static {
    }

    public Requirements(int r3, boolean r4, boolean r5) {
        int r6 = 0;
        if (r4 == false) goto L5;
        int r7 = 16;
    L6:
        int r8 = r3 | r7;
        if (r5 == false) goto L9;
        r6 = 8;
    L9:
        this(r8 | r6);
        return;
    L5:
        r7 = 0;
        goto L6
    }

    private boolean checkChargingRequirement(Context r5) {
        if (isChargingRequired() == true) goto L5;
        return true;
    L5:
        Intent r6 = r5.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r6 != null) goto L8;
        return false;
    L8:
        int r7 = r6.getIntExtra("status", -1);
        if (r7 != 2) goto L11;
    L14:
        return true;
    L11:
        if (r7 == 5) goto L14;
        return false;
    }

    private boolean checkIdleRequirement(Context r4) {
        if (isIdleRequired() == true) goto L5;
        return true;
    L5:
        PowerManager r5 = (PowerManager) r4.getSystemService("power");
        int r3 = Util.SDK_INT;
        if (r3 < 23) goto L11;
        if (r5.isDeviceIdleMode() == false) goto L17;
        return false;
    L17:
        return true;
    L11:
        if (r3 < 20) goto L16;
        if (r5.isInteractive() == false) goto L17;
        return false;
    L16:
        if (r5.isScreenOn() == false) goto L17;
        return false;
    }

    private static boolean checkInternetConnectivity(ConnectivityManager r3) {
        if (Util.SDK_INT >= 23) goto L5;
        return true;
    L5:
        Network r4 = r3.getActiveNetwork();
        boolean r5 = false;
        if (r4 != null) goto L9;
        logd("No active network.");
        return false;
    L9:
        NetworkCapabilities r6 = r3.getNetworkCapabilities(r4);
        if (r6 != null) goto L12;
    L13:
        r5 = true;
    L14:
        logd("Network capability validated: " + r5);
        return !r5;
    L12:
        if (r6.hasCapability(16) == true) goto L14;
        goto L13
    }

    private boolean checkNetworkRequirements(Context r6) {
        int r3 = getRequiredNetworkType();
        if (r3 != 0) goto L5;
        return true;
    L5:
        ConnectivityManager r7 = (ConnectivityManager) r6.getSystemService("connectivity");
        NetworkInfo r4 = r7.getActiveNetworkInfo();
        if (r4 != null) goto L8;
    L28:
        logd("No network info or no connection.");
        return false;
    L8:
        if (r4.isConnected() == false) goto L28;
        if (checkInternetConnectivity(r7) == true) goto L13;
        return false;
    L13:
        if (r3 != 1) goto L16;
        return true;
    L16:
        if (r3 != 3) goto L19;
        boolean r8 = r4.isRoaming();
        logd("Roaming: " + r8);
        return !r8;
    L19:
        boolean r9 = isActiveNetworkMetered(r7, r4);
        logd("Metered network: " + r9);
        if (r3 != 2) goto L24;
        return !r9;
    L24:
        if (r3 != 4) goto L27;
        return r9;
    L27:
        throw new IllegalStateException();
    }

    private static boolean isActiveNetworkMetered(ConnectivityManager r3, NetworkInfo r4) {
        if (Util.SDK_INT >= 16) goto L5;
        int r5 = r4.getType();
        if (r5 != 1) goto L9;
        return false;
    L9:
        if (r5 != 7) goto L11;
        return false;
    L11:
        if (r5 == 9) goto L16;
        return true;
    L16:
        return false;
    L5:
        return r3.isActiveNetworkMetered();
    }

    private static void logd(String r3) {
    }

    public boolean checkRequirements(Context r3) {
        if (checkNetworkRequirements(r3) == true) goto L5;
        return false;
    L5:
        if (checkChargingRequirement(r3) == true) goto L7;
        return false;
    L7:
        if (checkIdleRequirement(r3) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public int getRequiredNetworkType() {
        return this.requirements & 7;
    }

    public int getRequirementsData() {
        return this.requirements;
    }

    public boolean isChargingRequired() {
        if ((this.requirements & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isIdleRequired() {
        if ((this.requirements & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return super.toString();
    }

    public Requirements(int r3) {
        this.requirements = r3;
    }
}
