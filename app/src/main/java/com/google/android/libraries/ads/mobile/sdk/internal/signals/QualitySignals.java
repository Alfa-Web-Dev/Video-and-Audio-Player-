package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/QualitySignals;", "", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AppStats;", "appStats", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AppStats;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class QualitySignals {

    @SerializedName(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    @JvmField
    @NotNull
    public final AppStats appStats;

    public QualitySignals(AppStats r3) {
        Intrinsics.h(r3, "appStats");
        this.appStats = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof QualitySignals) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.appStats, ((QualitySignals) r4).appStats) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.appStats.hashCode();
    }

    public final String toString() {
        return "QualitySignals(appStats=" + this.appStats + ")";
    }
}
