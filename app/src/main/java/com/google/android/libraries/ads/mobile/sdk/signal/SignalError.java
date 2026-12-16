package com.google.android.libraries.ads.mobile.sdk.signal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.libraries.ads.mobile.sdk.common.BaseError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseError;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError$ErrorCode;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError$ErrorCode;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError$ErrorCode;", "getCode", "()Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError$ErrorCode;", "e", "Ljava/lang/String;", "getMessage", "ErrorCode", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class SignalError extends BaseError<ErrorCode> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ErrorCode f33991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f33992e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError$ErrorCode;", "", "", "a", "I", "getValue", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum ErrorCode extends Enum<ErrorCode> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ErrorCode f33993b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ErrorCode f33994c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ErrorCode f33995d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ ErrorCode[] f33996e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33997a;

        static {
            ErrorCode r3 = new ErrorCode("INTERNAL_ERROR", 0, 0);
            f33993b = r3;
            ErrorCode r4 = new ErrorCode("INVALID_REQUEST", 1, 1);
            f33994c = r4;
            ErrorCode r5 = new ErrorCode("TIMEOUT", 2, 2);
            f33995d = r5;
            ErrorCode[] r6 = {r3, r4, r5};
            f33996e = r6;
            EnumEntriesKt.a(r6);
        }

        private ErrorCode(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33997a = r5;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) f33996e.clone();
        }
    }

    public SignalError(ErrorCode r3, String r4) {
        Intrinsics.h(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        this.f33991d = r3;
        this.f33992e = r4;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SignalError) == true) goto L8;
        return false;
    L8:
        SignalError r6 = (SignalError) r5;
        if (this.f33991d == r6.f33991d) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f33992e, r6.f33992e) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r3 = this.f33991d.hashCode() * 31;
        return this.f33992e.hashCode() + r3;
    }

    public String toString() {
        return "SignalError(code=" + this.f33991d + ", message=" + this.f33992e + ")";
    }
}
