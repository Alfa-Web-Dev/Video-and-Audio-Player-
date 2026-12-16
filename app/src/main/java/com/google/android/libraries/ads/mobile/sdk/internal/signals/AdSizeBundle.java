package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import ads_mobile_sdk.b2;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AdSizeBundle;", "", "", "width", "I", "height", "", "isFluid", "Z", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdSizeBundle {

    @SerializedName("height")
    @JvmField
    public final int height;

    @SerializedName("is_fluid_height")
    @JvmField
    public final boolean isFluid;

    @SerializedName("width")
    @JvmField
    public final int width;

    public AdSizeBundle(int r3, int r4, boolean r5) {
        this.width = r3;
        this.height = r4;
        this.isFluid = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdSizeBundle) == true) goto L8;
        return false;
    L8:
        AdSizeBundle r6 = (AdSizeBundle) r5;
        if (this.width == r6.width) goto L12;
        return false;
    L12:
        if (this.height == r6.height) goto L15;
        return false;
    L15:
        if (this.isFluid == r6.isFluid) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int r3 = Integer.hashCode(this.width) * 31;
        int r4 = b2.a(this.height, r3, 31);
        boolean r5 = this.isFluid;
        ?? r6 = r5;
        if (r5 == false) goto L6;
        r6 = 1;
    L6:
        return r4 + r6;
    }

    public final String toString() {
        return "AdSizeBundle(width=" + this.width + ", height=" + this.height + ", isFluid=" + this.isFluid + ")";
    }
}
