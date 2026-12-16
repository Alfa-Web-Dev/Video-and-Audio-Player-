package com.inmobi.ads;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/inmobi/ads/WatermarkData;", "", "watermarkBase64EncodedString", "", "alpha", "", "<init>", "(Ljava/lang/String;F)V", "getWatermarkBase64EncodedString", "()Ljava/lang/String;", "getAlpha", "()F", "setAlpha", "(F)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WatermarkData {
    private float alpha;

    @NotNull
    private final String watermarkBase64EncodedString;

    public WatermarkData(@NotNull String r3, float r4) {
        Intrinsics.h(r3, "watermarkBase64EncodedString");
        this.watermarkBase64EncodedString = r3;
        this.alpha = r4;
    }

    public static /* synthetic */ WatermarkData copy$default(WatermarkData r3, String r4, float r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.watermarkBase64EncodedString;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.alpha;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final String component1() {
        return this.watermarkBase64EncodedString;
    }

    public final float component2() {
        return this.alpha;
    }

    @NotNull
    public final WatermarkData copy(@NotNull String r3, float r4) {
        Intrinsics.h(r3, "watermarkBase64EncodedString");
        return new WatermarkData(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof WatermarkData) == true) goto L8;
        return false;
    L8:
        WatermarkData r6 = (WatermarkData) r5;
        if (Intrinsics.c(this.watermarkBase64EncodedString, r6.watermarkBase64EncodedString) == true) goto L12;
        return false;
    L12:
        if (Float.compare(this.alpha, r6.alpha) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    @NotNull
    public final String getWatermarkBase64EncodedString() {
        return this.watermarkBase64EncodedString;
    }

    public int hashCode() {
        int r3 = this.watermarkBase64EncodedString.hashCode() * 31;
        return Float.hashCode(this.alpha) + r3;
    }

    public final void setAlpha(float r3) {
        this.alpha = r3;
    }

    @NotNull
    public String toString() {
        return "WatermarkData(watermarkBase64EncodedString=" + this.watermarkBase64EncodedString + ", alpha=" + this.alpha + ")";
    }

    public /* synthetic */ WatermarkData(String r3, float r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = 1.0f;
    L5:
        this(r3, r4);
    }
}
