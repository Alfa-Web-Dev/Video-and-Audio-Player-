package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/MemorySignals;", "", "", "runtimeFreeMemory", "Ljava/lang/Long;", "runtimeMaxMemory", "runtimeTotalMemory", "", "webviewCount", "Ljava/lang/Integer;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class MemorySignals {

    @SerializedName("runtime_free")
    @JvmField
    @Nullable
    public Long runtimeFreeMemory;

    @SerializedName("runtime_max")
    @JvmField
    @Nullable
    public Long runtimeMaxMemory;

    @SerializedName("runtime_total")
    @JvmField
    @Nullable
    public Long runtimeTotalMemory;

    @SerializedName("web_view_count")
    @JvmField
    @Nullable
    public Integer webviewCount;

    public MemorySignals() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MemorySignals) == true) goto L8;
        return false;
    L8:
        MemorySignals r6 = (MemorySignals) r5;
        if (Intrinsics.c(this.runtimeFreeMemory, r6.runtimeFreeMemory) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.runtimeMaxMemory, r6.runtimeMaxMemory) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.runtimeTotalMemory, r6.runtimeTotalMemory) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.webviewCount, r6.webviewCount) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        Long r3 = this.runtimeFreeMemory;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Long r7 = this.runtimeMaxMemory;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Long r10 = this.runtimeTotalMemory;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Integer r13 = this.webviewCount;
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
        return "MemorySignals(runtimeFreeMemory=" + this.runtimeFreeMemory + ", runtimeMaxMemory=" + this.runtimeMaxMemory + ", runtimeTotalMemory=" + this.runtimeTotalMemory + ", webviewCount=" + this.webviewCount + ")";
    }

    public MemorySignals(Long r3, Long r4, Long r5, Integer r6) {
        this.runtimeFreeMemory = r3;
        this.runtimeMaxMemory = r4;
        this.runtimeTotalMemory = r5;
        this.webviewCount = r6;
    }

    public /* synthetic */ MemorySignals(int r3) {
        this(null, null, null, null);
    }
}
