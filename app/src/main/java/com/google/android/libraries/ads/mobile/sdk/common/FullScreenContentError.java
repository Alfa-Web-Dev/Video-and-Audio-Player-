package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.bc;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/FullScreenContentError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/FullScreenContentError$ErrorCode;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "Lcom/google/android/libraries/ads/mobile/sdk/common/MediationAdError;", "mediationAdError", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/FullScreenContentError$ErrorCode;Ljava/lang/String;Lcom/google/android/libraries/ads/mobile/sdk/common/MediationAdError;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcom/google/android/libraries/ads/mobile/sdk/common/FullScreenContentError$ErrorCode;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/common/FullScreenContentError$ErrorCode;", "e", "Ljava/lang/String;", "c", "f", "Lcom/google/android/libraries/ads/mobile/sdk/common/MediationAdError;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/android/libraries/ads/mobile/sdk/common/MediationAdError;", "ErrorCode", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class FullScreenContentError extends BaseError<ErrorCode> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ErrorCode f33697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f33698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MediationAdError f33699f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/FullScreenContentError$ErrorCode;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "f", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum ErrorCode extends Enum<ErrorCode> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ErrorCode f33700b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ErrorCode f33701c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ErrorCode f33702d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ErrorCode f33703e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ErrorCode f33704f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ ErrorCode[] f33705g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33706a;

        static {
            ErrorCode r3 = new ErrorCode("INTERNAL_ERROR", 0, 0);
            f33700b = r3;
            ErrorCode r4 = new ErrorCode("AD_REUSED", 1, 1);
            f33701c = r4;
            ErrorCode r5 = new ErrorCode("APP_NOT_FOREGROUND", 2, 3);
            f33702d = r5;
            ErrorCode r6 = new ErrorCode("MEDIATION_SHOW_ERROR", 3, 4);
            f33703e = r6;
            ErrorCode r7 = new ErrorCode("H5_SHOW_AD_NOT_LOADED", 4, 5);
            f33704f = r7;
            ErrorCode[] r8 = {r3, r4, r5, r6, r7};
            f33705g = r8;
            EnumEntriesKt.a(r8);
        }

        private ErrorCode(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33706a = r5;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) f33705g.clone();
        }

        public final int d() {
            return this.f33706a;
        }
    }

    public FullScreenContentError(ErrorCode r3, String r4, MediationAdError r5) {
        Intrinsics.h(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        this.f33697d = r3;
        this.f33698e = r4;
        this.f33699f = r5;
    }

    public ErrorCode a() {
        return this.f33697d;
    }

    public final MediationAdError b() {
        return this.f33699f;
    }

    public String c() {
        return this.f33698e;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FullScreenContentError) == true) goto L8;
        return false;
    L8:
        FullScreenContentError r6 = (FullScreenContentError) r5;
        if (this.f33697d == r6.f33697d) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f33698e, r6.f33698e) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f33699f, r6.f33699f) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = this.f33697d.hashCode() * 31;
        int r4 = bc.a(this.f33698e, r3, 31);
        MediationAdError r5 = this.f33699f;
        if (r5 != null) goto L5;
        int r6 = 0;
    L7:
        return r4 + r6;
    L5:
        r6 = r5.hashCode();
        goto L7
    }

    public String toString() {
        return "FullScreenContentError(code=" + this.f33697d + ", message=" + this.f33698e + ", mediationAdError=" + this.f33699f + ")";
    }
}
