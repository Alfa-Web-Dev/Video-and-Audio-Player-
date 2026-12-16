package com.google.android.libraries.ads.mobile.sdk.common;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdValue;", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/PrecisionType;", "precisionType", "", "valueMicros", "", "currencyCode", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/PrecisionType;JLjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/android/libraries/ads/mobile/sdk/common/PrecisionType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/android/libraries/ads/mobile/sdk/common/PrecisionType;", "J", "c", "()J", "Ljava/lang/String;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PrecisionType f33661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33663c;

    public AdValue(PrecisionType r3, long r4, String r5) {
        Intrinsics.h(r3, "precisionType");
        Intrinsics.h(r5, "currencyCode");
        this.f33661a = r3;
        this.f33662b = r4;
        this.f33663c = r5;
    }

    public final String a() {
        return this.f33663c;
    }

    public final PrecisionType b() {
        return this.f33661a;
    }

    public final long c() {
        return this.f33662b;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AdValue) == true) goto L8;
        return false;
    L8:
        AdValue r9 = (AdValue) r8;
        if (this.f33661a == r9.f33661a) goto L12;
        return false;
    L12:
        if (this.f33662b == r9.f33662b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f33663c, r9.f33663c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = this.f33661a.hashCode() * 31;
        int r4 = (Long.hashCode(this.f33662b) + r3) * 31;
        return this.f33663c.hashCode() + r4;
    }

    public String toString() {
        return "AdValue(precisionType=" + this.f33661a + ", valueMicros=" + this.f33662b + ", currencyCode=" + this.f33663c + ")";
    }
}
