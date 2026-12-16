package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.bc;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError$ErrorCode;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;", "responseInfo", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError$ErrorCode;Ljava/lang/String;Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError$ErrorCode;", "c", "()Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError$ErrorCode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "d", "Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;", "getResponseInfo", "()Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;", "ErrorCode", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class LoadAdError extends BaseError<ErrorCode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("Code")
    @NotNull
    private final ErrorCode f33710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("Message")
    @NotNull
    private final String f33711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("Response Info")
    @Nullable
    private final ResponseInfo f33712c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError$ErrorCode;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum ErrorCode extends Enum<ErrorCode> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ErrorCode f33713b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ErrorCode f33714c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ErrorCode f33715d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ErrorCode f33716e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ErrorCode f33717f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final ErrorCode f33718g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ErrorCode f33719h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final ErrorCode f33720i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final ErrorCode f33721j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final ErrorCode f33722k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final ErrorCode f33723l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final /* synthetic */ ErrorCode[] f33724m = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33725a;

        static {
            ErrorCode r3 = new ErrorCode("INTERNAL_ERROR", 0, 0);
            f33713b = r3;
            ErrorCode r4 = new ErrorCode("INVALID_REQUEST", 1, 1);
            f33714c = r4;
            ErrorCode r5 = new ErrorCode("NETWORK_ERROR", 2, 2);
            f33715d = r5;
            ErrorCode r6 = new ErrorCode("NO_FILL", 3, 3);
            f33716e = r6;
            ErrorCode r7 = new ErrorCode("TIMEOUT", 4, 4);
            f33717f = r7;
            ErrorCode r8 = new ErrorCode("CANCELLED", 5, 5);
            f33718g = r8;
            ErrorCode r9 = new ErrorCode("NOT_FOUND", 6, 7);
            f33719h = r9;
            ErrorCode r10 = new ErrorCode("APP_ID_MISSING", 7, 8);
            f33720i = r10;
            ErrorCode r11 = new ErrorCode("REQUEST_ID_MISMATCH", 8, 10);
            f33721j = r11;
            ErrorCode r12 = new ErrorCode("INVALID_AD_RESPONSE", 9, 11);
            f33722k = r12;
            ErrorCode r13 = new ErrorCode("AD_RESPONSE_ALREADY_USED", 10, 12);
            f33723l = r13;
            ErrorCode[] r14 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
            f33724m = r14;
            EnumEntriesKt.a(r14);
        }

        private ErrorCode(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33725a = r5;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) f33724m.clone();
        }

        public final int d() {
            return this.f33725a;
        }
    }

    public LoadAdError(ErrorCode r3, String r4, ResponseInfo r5) {
        Intrinsics.h(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        this.f33710a = r3;
        this.f33711b = r4;
        this.f33712c = r5;
    }

    public static /* synthetic */ JsonElement a(ErrorCode r3, Type r4, JsonSerializationContext r5) {
        return b(r3, r4, r5);
    }

    private static final JsonElement b(ErrorCode r3, Type r4, JsonSerializationContext r5) {
        return new JsonPrimitive(r3.name() + " (" + r3.d() + ")");
    }

    public ErrorCode c() {
        return this.f33710a;
    }

    public String d() {
        return this.f33711b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LoadAdError) == true) goto L8;
        return false;
    L8:
        LoadAdError r6 = (LoadAdError) r5;
        if (this.f33710a == r6.f33710a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f33711b, r6.f33711b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f33712c, r6.f33712c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = this.f33710a.hashCode() * 31;
        int r4 = bc.a(this.f33711b, r3, 31);
        ResponseInfo r5 = this.f33712c;
        if (r5 != null) goto L5;
        int r6 = 0;
    L7:
        return r4 + r6;
    L5:
        r6 = r5.hashCode();
        goto L7
    }

    public String toString() {
        String r3 = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).registerTypeAdapter(ErrorCode.class, new c()).setPrettyPrinting().serializeNulls().create().toJson(this);
        Intrinsics.g(r3, "toJson(...)");
        return r3;
    }
}
