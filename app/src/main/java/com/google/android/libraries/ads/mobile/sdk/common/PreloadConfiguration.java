package com.google.android.libraries.ads.mobile.sdk.common;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/PreloadConfiguration;", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "request", "", "bufferSize", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;Ljava/lang/Integer;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class PreloadConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdRequest f33735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f33736b;

    public PreloadConfiguration(AdRequest r3, Integer r4) {
        Intrinsics.h(r3, "request");
        this.f33735a = r3;
        this.f33736b = r4;
    }

    public final Integer a() {
        return this.f33736b;
    }

    public final AdRequest b() {
        return this.f33735a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PreloadConfiguration) == true) goto L8;
        return false;
    L8:
        PreloadConfiguration r6 = (PreloadConfiguration) r5;
        if (Intrinsics.c(this.f33735a, r6.f33735a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f33736b, r6.f33736b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r3 = this.f33735a.hashCode() * 31;
        Integer r4 = this.f33736b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "PreloadConfiguration(request=" + this.f33735a + ", bufferSize=" + this.f33736b + ")";
    }
}
