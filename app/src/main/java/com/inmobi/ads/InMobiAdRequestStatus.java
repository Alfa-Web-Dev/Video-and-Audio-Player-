package com.inmobi.ads;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.inmobi.media.R8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/inmobi/ads/InMobiAdRequestStatus;", "", "Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;", "statusCode", "<init>", "(Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;)V", "", PglCryptUtils.KEY_MESSAGE, "setCustomMessage", "(Ljava/lang/String;)Lcom/inmobi/ads/InMobiAdRequestStatus;", "a", "Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;", "getStatusCode", "()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Companion", "StatusCode", "com/inmobi/media/R8", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiAdRequestStatus {

    @NotNull
    public static final String AD_ACTIVE_MESSAGE = "The Ad Request could not be submitted as the user is viewing another Ad.";

    @NotNull
    public static final R8 Companion = null;

    @NotNull
    public static final String DEVICE_AUDIO_LEVEL_LOW = "The Ad Request could not be processed as the device volume level is below threshold.";

    @NotNull
    public static final String FEATURE_DISABLED = "The Ad Request could not be submitted as the Feature is disabled";

    @NotNull
    public static final String REQUEST_INVALID_MESSAGE = "An invalid ad request was sent and was rejected by the Ad Network. Please validate the ad request and try again";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StatusCode f46183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f46184b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;", "", "<init>", "(Ljava/lang/String;I)V", "NO_ERROR", "NETWORK_UNREACHABLE", "NO_FILL", "REQUEST_INVALID", "REQUEST_PENDING", "REQUEST_TIMED_OUT", "INTERNAL_ERROR", "SERVER_ERROR", "AD_ACTIVE", "EARLY_REFRESH_REQUEST", "AD_NO_LONGER_AVAILABLE", "MISSING_REQUIRED_DEPENDENCIES", "REPETITIVE_LOAD", "GDPR_COMPLIANCE_ENFORCED", "GET_SIGNALS_CALLED_WHILE_LOADING", "LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING", "INVALID_RESPONSE_IN_LOAD", "MONETIZATION_DISABLED", "CALLED_FROM_WRONG_THREAD", "CONFIGURATION_ERROR", "LOW_MEMORY", "FEATURE_DISABLED", "DEVICE_AUDIO_LEVEL_LOW", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum StatusCode extends Enum<StatusCode> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ StatusCode[] $VALUES = null;
        public static final StatusCode AD_ACTIVE = null;
        public static final StatusCode AD_NO_LONGER_AVAILABLE = null;
        public static final StatusCode CALLED_FROM_WRONG_THREAD = null;
        public static final StatusCode CONFIGURATION_ERROR = null;
        public static final StatusCode DEVICE_AUDIO_LEVEL_LOW = null;
        public static final StatusCode EARLY_REFRESH_REQUEST = null;
        public static final StatusCode FEATURE_DISABLED = null;
        public static final StatusCode GDPR_COMPLIANCE_ENFORCED = null;
        public static final StatusCode GET_SIGNALS_CALLED_WHILE_LOADING = null;
        public static final StatusCode INTERNAL_ERROR = null;
        public static final StatusCode INVALID_RESPONSE_IN_LOAD = null;
        public static final StatusCode LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING = null;
        public static final StatusCode LOW_MEMORY = null;
        public static final StatusCode MISSING_REQUIRED_DEPENDENCIES = null;
        public static final StatusCode MONETIZATION_DISABLED = null;
        public static final StatusCode NETWORK_UNREACHABLE = null;
        public static final StatusCode NO_ERROR = null;
        public static final StatusCode NO_FILL = null;
        public static final StatusCode REPETITIVE_LOAD = null;
        public static final StatusCode REQUEST_INVALID = null;
        public static final StatusCode REQUEST_PENDING = null;
        public static final StatusCode REQUEST_TIMED_OUT = null;
        public static final StatusCode SERVER_ERROR = null;

        private static final /* synthetic */ StatusCode[] $values() {
            return new StatusCode[]{NO_ERROR, NETWORK_UNREACHABLE, NO_FILL, REQUEST_INVALID, REQUEST_PENDING, REQUEST_TIMED_OUT, INTERNAL_ERROR, SERVER_ERROR, AD_ACTIVE, EARLY_REFRESH_REQUEST, AD_NO_LONGER_AVAILABLE, MISSING_REQUIRED_DEPENDENCIES, REPETITIVE_LOAD, GDPR_COMPLIANCE_ENFORCED, GET_SIGNALS_CALLED_WHILE_LOADING, LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING, INVALID_RESPONSE_IN_LOAD, MONETIZATION_DISABLED, CALLED_FROM_WRONG_THREAD, CONFIGURATION_ERROR, LOW_MEMORY, FEATURE_DISABLED, DEVICE_AUDIO_LEVEL_LOW};
        }

        static {
            NO_ERROR = new StatusCode("NO_ERROR", 0);
            NETWORK_UNREACHABLE = new StatusCode("NETWORK_UNREACHABLE", 1);
            NO_FILL = new StatusCode("NO_FILL", 2);
            REQUEST_INVALID = new StatusCode("REQUEST_INVALID", 3);
            REQUEST_PENDING = new StatusCode("REQUEST_PENDING", 4);
            REQUEST_TIMED_OUT = new StatusCode("REQUEST_TIMED_OUT", 5);
            INTERNAL_ERROR = new StatusCode("INTERNAL_ERROR", 6);
            SERVER_ERROR = new StatusCode("SERVER_ERROR", 7);
            AD_ACTIVE = new StatusCode("AD_ACTIVE", 8);
            EARLY_REFRESH_REQUEST = new StatusCode("EARLY_REFRESH_REQUEST", 9);
            AD_NO_LONGER_AVAILABLE = new StatusCode("AD_NO_LONGER_AVAILABLE", 10);
            MISSING_REQUIRED_DEPENDENCIES = new StatusCode("MISSING_REQUIRED_DEPENDENCIES", 11);
            REPETITIVE_LOAD = new StatusCode("REPETITIVE_LOAD", 12);
            GDPR_COMPLIANCE_ENFORCED = new StatusCode("GDPR_COMPLIANCE_ENFORCED", 13);
            GET_SIGNALS_CALLED_WHILE_LOADING = new StatusCode("GET_SIGNALS_CALLED_WHILE_LOADING", 14);
            LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING = new StatusCode("LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING", 15);
            INVALID_RESPONSE_IN_LOAD = new StatusCode("INVALID_RESPONSE_IN_LOAD", 16);
            MONETIZATION_DISABLED = new StatusCode("MONETIZATION_DISABLED", 17);
            CALLED_FROM_WRONG_THREAD = new StatusCode("CALLED_FROM_WRONG_THREAD", 18);
            CONFIGURATION_ERROR = new StatusCode("CONFIGURATION_ERROR", 19);
            LOW_MEMORY = new StatusCode("LOW_MEMORY", 20);
            FEATURE_DISABLED = new StatusCode("FEATURE_DISABLED", 21);
            DEVICE_AUDIO_LEVEL_LOW = new StatusCode("DEVICE_AUDIO_LEVEL_LOW", 22);
            StatusCode[] r3 = $values();
            $VALUES = r3;
            $ENTRIES = EnumEntriesKt.a(r3);
        }

        private StatusCode(String r3, int r4) {
            super(r3, r4);
        }

        @NotNull
        public static EnumEntries<StatusCode> getEntries() {
            return $ENTRIES;
        }

        public static StatusCode valueOf(String r3) {
            return (StatusCode) Enum.valueOf(StatusCode.class, r3);
        }

        public static StatusCode[] values() {
            return (StatusCode[]) $VALUES.clone();
        }
    }

    static {
        Companion = new R8();
    }

    public InMobiAdRequestStatus(@NotNull StatusCode r3) {
        Intrinsics.h(r3, "statusCode");
        this.f46183a = r3;
        a();
    }

    public final void a() {
        StatusCode r3 = this.f46183a;
        switch(c.f46221a[r3.ordinal()]) {
            case 1: goto L48;
            case 2: goto L46;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L38;
            case 7: goto L36;
            case 8: goto L34;
            case 9: goto L32;
            case 10: goto L30;
            case 11: goto L28;
            case 12: goto L26;
            case 13: goto L24;
            case 14: goto L22;
            case 15: goto L20;
            case 16: goto L18;
            case 17: goto L16;
            case 18: goto L14;
            case 19: goto L12;
            case 20: goto L10;
            case 21: goto L8;
            case 22: goto L6;
            default: goto L4;
        };
    L4:
        Intrinsics.g("InMobiAdRequestStatus", AbstractID3v1Tag.TAG);
        Objects.toString(this.f46183a);
        return;
    L6:
        this.f46184b = DEVICE_AUDIO_LEVEL_LOW;
        return;
    L8:
        this.f46184b = FEATURE_DISABLED;
        return;
    L10:
        this.f46184b = "The app is running low on memory, hence resulting in failure";
        return;
    L12:
        this.f46184b = "InMobi Ad Object is not configured properly Please check if setBannerSize(int widthInDp, int heightInDp) or setLayoutParams(<Layout_Params>) have been configured correctly";
        return;
    L14:
        this.f46184b = "An API call is made from non-ui thread.";
        return;
    L16:
        this.f46184b = "The Ad Request is terminated because monetization is disabled.";
        return;
    L18:
        this.f46184b = "Null or empty response as parameter is not allowed in load(response).";
        return;
    L20:
        this.f46184b = "An ad load is already in progress, load(response) call in this state is not allowed.";
        return;
    L22:
        this.f46184b = "An ad load is already in progress, getSignals() call in this state is not allowed.";
        return;
    L24:
        this.f46184b = "Network Request dropped as current request is not GDPR compliant.";
        return;
    L26:
        this.f46184b = "The SDK rejected the ad load request. Multiple load() call on the same object is not allowed if the previous ad request was successful.";
        return;
    L28:
        this.f46184b = "The SDK rejected the ad request as one or more required dependencies could not be found. Please ensure you have included the required dependencies.";
        return;
    L30:
        this.f46184b = "An ad is no longer available. Please call load() to fetch a fresh ad.";
        return;
    L32:
        this.f46184b = "The Ad Request cannot be done so frequently. Please wait for some time before loading another ad.";
        return;
    L34:
        this.f46184b = AD_ACTIVE_MESSAGE;
        return;
    L36:
        this.f46184b = "Ad request successful but no ad served.";
        return;
    L38:
        this.f46184b = "The Ad Server encountered an error when processing the ad request. This may be a transient issue. Please try again in a few minutes";
        return;
    L40:
        this.f46184b = "The Ad Request timed out waiting for a response from the network. This can be caused due to a bad network connection. Please try again after a few minutes.";
        return;
    L42:
        this.f46184b = "The SDK is pending response to a previous ad request. Please wait for the previous ad request to complete before requesting for another ad.";
        return;
    L44:
        this.f46184b = REQUEST_INVALID_MESSAGE;
        return;
    L46:
        this.f46184b = "The Internet is unreachable. Please check your Internet connection.";
        return;
    L48:
        this.f46184b = "The InMobi SDK encountered an internal error.";
    }

    @Nullable
    public final String getMessage() {
        return this.f46184b;
    }

    @NotNull
    public final StatusCode getStatusCode() {
        return this.f46183a;
    }

    @NotNull
    public final InMobiAdRequestStatus setCustomMessage(@Nullable String r3) {
        if (r3 == null) goto L4;
        this.f46184b = r3;
    L4:
        return this;
    }
}
