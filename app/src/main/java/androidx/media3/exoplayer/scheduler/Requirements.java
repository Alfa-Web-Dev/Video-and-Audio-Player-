package androidx.media3.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = null;
    public static final int DEVICE_CHARGING = 8;
    public static final int DEVICE_IDLE = 4;
    public static final int DEVICE_STORAGE_NOT_LOW = 16;
    public static final int NETWORK = 1;
    public static final int NETWORK_UNMETERED = 2;
    private final int requirements;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RequirementFlags {
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    public Requirements(int r3) {
        if ((r3 & 2) == 0) goto L5;
        r3 = r3 | 1;
    L5:
        this.requirements = r3;
    }

    private int getNotMetNetworkRequirements(Context r3) {
        if (isNetworkRequired() == true) goto L5;
        return 0;
    L5:
        ConnectivityManager r4 = (ConnectivityManager) Preconditions.t(r3.getSystemService("connectivity"));
        NetworkInfo r5 = r4.getActiveNetworkInfo();
        if (r5 == null) goto L20;
        if (r5.isConnected() == false) goto L20;
        if (isInternetConnectivityValidated(r4) == false) goto L20;
        if (isUnmeteredNetworkRequired() == true) goto L15;
    L18:
        return 0;
    L15:
        if (r4.isActiveNetworkMetered() == false) goto L18;
        return 2;
    L20:
        return this.requirements & 3;
    }

    private boolean isDeviceCharging(Context r4) {
        Intent r5 = r4.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r5 != null) goto L5;
        return false;
    L5:
        int r6 = r5.getIntExtra("status", -1);
        if (r6 != 2) goto L8;
        return true;
    L8:
        if (r6 == 5) goto L13;
        return false;
    L13:
        return true;
    }

    private boolean isDeviceIdle(Context r3) {
        return ((PowerManager) Preconditions.t(r3.getSystemService("power"))).isDeviceIdleMode();
    }

    private static boolean isInternetConnectivityValidated(ConnectivityManager r3) {
        Network r4 = r3.getActiveNetwork();
        if (r4 != null) goto L13;
        return false;
    L13:
        NetworkCapabilities r5 = r3.getNetworkCapabilities(r4);     // Catch: SecurityException -> L12
        if (r5 == null) goto L11;
        if (r5.hasCapability(16) == false) goto L11;
        return true;
    L11:
        return false;
    L12:
        return true;
    }

    private boolean isStorageNotLow(Context r3) {
        if (r3.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) != null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean checkRequirements(Context r3) {
        if (getNotMetRequirements(r3) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L13:
        return false;
    L8:
        if (Requirements.class != r5.getClass()) goto L13;
        if (this.requirements != ((Requirements) r5).requirements) goto L13;
        return true;
    }

    public Requirements filterRequirements(int r3) {
        int r4 = this.requirements;
        int r5 = r3 & r4;
        if (r5 != r4) goto L6;
        return this;
    L6:
        return new Requirements(r5);
    }

    public int getNotMetRequirements(Context r3) {
        int r4 = getNotMetNetworkRequirements(r3);
        if (isChargingRequired() == false) goto L8;
        if (isDeviceCharging(r3) == true) goto L8;
        r4 = r4 | 8;
    L8:
        if (isIdleRequired() == false) goto L13;
        if (isDeviceIdle(r3) == true) goto L13;
        r4 = r4 | 4;
    L13:
        if (isStorageNotLowRequired() == true) goto L15;
    L18:
        return r4;
    L15:
        if (isStorageNotLow(r3) == true) goto L18;
        return r4 | 16;
    }

    public int getRequirements() {
        return this.requirements;
    }

    public int hashCode() {
        return this.requirements;
    }

    public boolean isChargingRequired() {
        if ((this.requirements & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isIdleRequired() {
        if ((this.requirements & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isNetworkRequired() {
        if ((this.requirements & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isStorageNotLowRequired() {
        if ((this.requirements & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isUnmeteredNetworkRequired() {
        if ((this.requirements & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.requirements);
    }
}
