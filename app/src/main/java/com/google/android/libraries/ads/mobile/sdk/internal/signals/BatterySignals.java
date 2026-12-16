package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/BatterySignals;", "", "", "isCharging", "Z", "", "batteryLevel", "D", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class BatterySignals {

    @SerializedName("battery_level")
    @JvmField
    public double batteryLevel;

    @SerializedName("is_charging")
    @JvmField
    public boolean isCharging;

    public BatterySignals() {
        this(0);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof BatterySignals) == true) goto L8;
        return false;
    L8:
        BatterySignals r9 = (BatterySignals) r8;
        if (this.isCharging == r9.isCharging) goto L12;
        return false;
    L12:
        if (Double.compare(this.batteryLevel, r9.batteryLevel) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean r3 = this.isCharging;
        ?? r4 = r3;
        if (r3 == false) goto L5;
        r4 = 1;
    L5:
        int r5 = Double.hashCode(this.batteryLevel);
        return r5 + (r4 * 31);
    }

    public final String toString() {
        return "BatterySignals(isCharging=" + this.isCharging + ", batteryLevel=" + this.batteryLevel + ")";
    }

    public BatterySignals(double r3, boolean r4) {
        this.isCharging = r4;
        this.batteryLevel = r3;
    }

    public /* synthetic */ BatterySignals(int r3) {
        this(0.0d, false);
    }
}
