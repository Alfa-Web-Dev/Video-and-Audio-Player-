package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/NetworkSignals;", "", "", "activeNetworkState", "Ljava/lang/Integer;", "", "isActiveNetworkMetered", "Ljava/lang/Boolean;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class NetworkSignals {

    @SerializedName("active_network_state")
    @JvmField
    @Nullable
    public Integer activeNetworkState;

    @SerializedName("active_network_metered")
    @JvmField
    @Nullable
    public Boolean isActiveNetworkMetered;

    public NetworkSignals() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetworkSignals) == true) goto L8;
        return false;
    L8:
        NetworkSignals r6 = (NetworkSignals) r5;
        if (Intrinsics.c(this.activeNetworkState, r6.activeNetworkState) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.isActiveNetworkMetered, r6.isActiveNetworkMetered) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.activeNetworkState;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Boolean r7 = this.isActiveNetworkMetered;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "NetworkSignals(activeNetworkState=" + this.activeNetworkState + ", isActiveNetworkMetered=" + this.isActiveNetworkMetered + ")";
    }

    public NetworkSignals(Integer r3, Boolean r4) {
        this.activeNetworkState = r3;
        this.isActiveNetworkMetered = r4;
    }

    public /* synthetic */ NetworkSignals(int r3) {
        this(null, null);
    }
}
