package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/CoarseLocation;", "", "", "latitude", "Ljava/lang/Double;", "longitude", "", CampaignEx.JSON_KEY_TIMESTAMP, "Ljava/lang/Long;", "", "radius", "Ljava/lang/Float;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class CoarseLocation {

    @SerializedName("cllt")
    @JvmField
    @Nullable
    public Double latitude;

    @SerializedName("cllg")
    @JvmField
    @Nullable
    public Double longitude;

    @SerializedName("clrd")
    @JvmField
    @Nullable
    public Float radius;

    @SerializedName("clts")
    @JvmField
    @Nullable
    public Long timestamp;

    public CoarseLocation() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoarseLocation) == true) goto L8;
        return false;
    L8:
        CoarseLocation r6 = (CoarseLocation) r5;
        if (Intrinsics.c(this.latitude, r6.latitude) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.longitude, r6.longitude) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.timestamp, r6.timestamp) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.radius, r6.radius) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        Double r3 = this.latitude;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Double r7 = this.longitude;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Long r10 = this.timestamp;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Float r13 = this.radius;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "CoarseLocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ", timestamp=" + this.timestamp + ", radius=" + this.radius + ")";
    }

    public CoarseLocation(Double r3, Double r4, Long r5, Float r6) {
        this.latitude = r3;
        this.longitude = r4;
        this.timestamp = r5;
        this.radius = r6;
    }

    public /* synthetic */ CoarseLocation(int r3) {
        this(null, null, null, null);
    }
}
