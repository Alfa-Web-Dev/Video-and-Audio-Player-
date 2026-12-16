package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AdapterVersionData;", "", "", "adapterVersion", "Ljava/lang/String;", "sdkVersion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdapterVersionData {

    @SerializedName("adapter_version")
    @JvmField
    @Nullable
    public final String adapterVersion;

    @SerializedName("sdk_version")
    @JvmField
    @Nullable
    public final String sdkVersion;

    public AdapterVersionData(String r3, String r4) {
        this.adapterVersion = r3;
        this.sdkVersion = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdapterVersionData) == true) goto L8;
        return false;
    L8:
        AdapterVersionData r6 = (AdapterVersionData) r5;
        if (Intrinsics.c(this.adapterVersion, r6.adapterVersion) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.sdkVersion, r6.sdkVersion) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.adapterVersion;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.sdkVersion;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "AdapterVersionData(adapterVersion=" + this.adapterVersion + ", sdkVersion=" + this.sdkVersion + ")";
    }
}
