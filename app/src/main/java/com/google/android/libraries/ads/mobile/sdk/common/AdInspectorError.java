package com.google.android.libraries.ads.mobile.sdk.common;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdInspectorError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdInspectorError$ErrorCode;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/AdInspectorError$ErrorCode;Ljava/lang/String;)V", "d", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdInspectorError$ErrorCode;", "getCode", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdInspectorError$ErrorCode;", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "ErrorCode", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdInspectorError extends BaseError<ErrorCode> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ErrorCode f33639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f33640e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdInspectorError$ErrorCode;", "", "", "a", "I", "getValue", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum ErrorCode extends Enum<ErrorCode> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ErrorCode f33641b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ErrorCode f33642c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ErrorCode f33643d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ErrorCode f33644e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ErrorCode f33645f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ ErrorCode[] f33646g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33647a;

        static {
            ErrorCode r3 = new ErrorCode("INTERNAL_ERROR", 0, 0);
            f33641b = r3;
            ErrorCode r4 = new ErrorCode("FAILED_TO_LOAD", 1, 1);
            f33642c = r4;
            ErrorCode r5 = new ErrorCode("NOT_IN_TEST_MODE", 2, 2);
            f33643d = r5;
            ErrorCode r6 = new ErrorCode("ALREADY_OPEN", 3, 3);
            f33644e = r6;
            ErrorCode r7 = new ErrorCode("DISABLED", 4, 4);
            f33645f = r7;
            ErrorCode[] r8 = {r3, r4, r5, r6, r7};
            f33646g = r8;
            EnumEntriesKt.a(r8);
        }

        private ErrorCode(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33647a = r5;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) f33646g.clone();
        }
    }

    public AdInspectorError(ErrorCode r3, String r4) {
        Intrinsics.h(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        this.f33639d = r3;
        this.f33640e = r4;
    }

    public String a() {
        return this.f33640e;
    }
}
