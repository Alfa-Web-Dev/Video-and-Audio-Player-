package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/DeviceTierSignals;", "", "", "advertisedMemoryTier", "Ljava/lang/Integer;", "availableMemoryTier", "availableProcessorsTier", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class DeviceTierSignals {

    @SerializedName("ad_mem_tier")
    @JvmField
    @Nullable
    public Integer advertisedMemoryTier;

    @SerializedName("avai_mem_tier")
    @JvmField
    @Nullable
    public Integer availableMemoryTier;

    @SerializedName("avai_proc_tier")
    @JvmField
    @Nullable
    public Integer availableProcessorsTier;

    public DeviceTierSignals() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeviceTierSignals) == true) goto L8;
        return false;
    L8:
        DeviceTierSignals r6 = (DeviceTierSignals) r5;
        if (Intrinsics.c(this.advertisedMemoryTier, r6.advertisedMemoryTier) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.availableMemoryTier, r6.availableMemoryTier) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.availableProcessorsTier, r6.availableProcessorsTier) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.advertisedMemoryTier;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.availableMemoryTier;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Integer r10 = this.availableProcessorsTier;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "DeviceTierSignals(advertisedMemoryTier=" + this.advertisedMemoryTier + ", availableMemoryTier=" + this.availableMemoryTier + ", availableProcessorsTier=" + this.availableProcessorsTier + ")";
    }

    public DeviceTierSignals(Integer r3, Integer r4, Integer r5) {
        this.advertisedMemoryTier = r3;
        this.availableMemoryTier = r4;
        this.availableProcessorsTier = r5;
    }

    public /* synthetic */ DeviceTierSignals(int r3) {
        this(null, null, null);
    }
}
