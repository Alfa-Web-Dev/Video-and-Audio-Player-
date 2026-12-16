package com.unity3d.ads.adplayer.model;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/unity3d/ads/adplayer/model/ErrorReason;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "REASON_UNKNOWN", "REASON_WEB_BLANK", "REASON_WEB_ERROR_UNKNOWN", "REASON_WEB_ERROR_HOST_LOOKUP", "REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME", "REASON_WEB_ERROR_AUTHENTICATION", "REASON_WEB_ERROR_PROXY_AUTHENTICATION", "REASON_WEB_ERROR_CONNECT", "REASON_WEB_ERROR_IO", "REASON_WEB_ERROR_TIMEOUT", "REASON_WEB_ERROR_REDIRECT_LOOP", "REASON_WEB_ERROR_UNSUPPORTED_SCHEME", "REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE", "REASON_WEB_ERROR_BAD_URL", "REASON_WEB_ERROR_FILE", "REASON_WEB_ERROR_FILE_NOT_FOUND", "REASON_WEB_ERROR_TOO_MANY_REQUESTS", "REASON_WEB_ERROR_UNSAFE_RESOURCE", "REASON_WEB_ERROR_RECEIVED_HTTP", "REASON_WEBVIEW_RENDER_PROCESS_GONE", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ErrorReason extends Enum<ErrorReason> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ ErrorReason[] $VALUES = null;
    public static final ErrorReason REASON_UNKNOWN = null;
    public static final ErrorReason REASON_WEBVIEW_RENDER_PROCESS_GONE = null;
    public static final ErrorReason REASON_WEB_BLANK = null;
    public static final ErrorReason REASON_WEB_ERROR_AUTHENTICATION = null;
    public static final ErrorReason REASON_WEB_ERROR_BAD_URL = null;
    public static final ErrorReason REASON_WEB_ERROR_CONNECT = null;
    public static final ErrorReason REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE = null;
    public static final ErrorReason REASON_WEB_ERROR_FILE = null;
    public static final ErrorReason REASON_WEB_ERROR_FILE_NOT_FOUND = null;
    public static final ErrorReason REASON_WEB_ERROR_HOST_LOOKUP = null;
    public static final ErrorReason REASON_WEB_ERROR_IO = null;
    public static final ErrorReason REASON_WEB_ERROR_PROXY_AUTHENTICATION = null;
    public static final ErrorReason REASON_WEB_ERROR_RECEIVED_HTTP = null;
    public static final ErrorReason REASON_WEB_ERROR_REDIRECT_LOOP = null;
    public static final ErrorReason REASON_WEB_ERROR_TIMEOUT = null;
    public static final ErrorReason REASON_WEB_ERROR_TOO_MANY_REQUESTS = null;
    public static final ErrorReason REASON_WEB_ERROR_UNKNOWN = null;
    public static final ErrorReason REASON_WEB_ERROR_UNSAFE_RESOURCE = null;
    public static final ErrorReason REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME = null;
    public static final ErrorReason REASON_WEB_ERROR_UNSUPPORTED_SCHEME = null;
    private final int code;

    private static final /* synthetic */ ErrorReason[] $values() {
        return new ErrorReason[]{REASON_UNKNOWN, REASON_WEB_BLANK, REASON_WEB_ERROR_UNKNOWN, REASON_WEB_ERROR_HOST_LOOKUP, REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME, REASON_WEB_ERROR_AUTHENTICATION, REASON_WEB_ERROR_PROXY_AUTHENTICATION, REASON_WEB_ERROR_CONNECT, REASON_WEB_ERROR_IO, REASON_WEB_ERROR_TIMEOUT, REASON_WEB_ERROR_REDIRECT_LOOP, REASON_WEB_ERROR_UNSUPPORTED_SCHEME, REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE, REASON_WEB_ERROR_BAD_URL, REASON_WEB_ERROR_FILE, REASON_WEB_ERROR_FILE_NOT_FOUND, REASON_WEB_ERROR_TOO_MANY_REQUESTS, REASON_WEB_ERROR_UNSAFE_RESOURCE, REASON_WEB_ERROR_RECEIVED_HTTP, REASON_WEBVIEW_RENDER_PROCESS_GONE};
    }

    static {
        REASON_UNKNOWN = new ErrorReason("REASON_UNKNOWN", 0, 0);
        REASON_WEB_BLANK = new ErrorReason("REASON_WEB_BLANK", 1, 1);
        REASON_WEB_ERROR_UNKNOWN = new ErrorReason("REASON_WEB_ERROR_UNKNOWN", 2, 2);
        REASON_WEB_ERROR_HOST_LOOKUP = new ErrorReason("REASON_WEB_ERROR_HOST_LOOKUP", 3, 3);
        REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME = new ErrorReason("REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME", 4, 4);
        REASON_WEB_ERROR_AUTHENTICATION = new ErrorReason("REASON_WEB_ERROR_AUTHENTICATION", 5, 5);
        REASON_WEB_ERROR_PROXY_AUTHENTICATION = new ErrorReason("REASON_WEB_ERROR_PROXY_AUTHENTICATION", 6, 6);
        REASON_WEB_ERROR_CONNECT = new ErrorReason("REASON_WEB_ERROR_CONNECT", 7, 7);
        REASON_WEB_ERROR_IO = new ErrorReason("REASON_WEB_ERROR_IO", 8, 8);
        REASON_WEB_ERROR_TIMEOUT = new ErrorReason("REASON_WEB_ERROR_TIMEOUT", 9, 9);
        REASON_WEB_ERROR_REDIRECT_LOOP = new ErrorReason("REASON_WEB_ERROR_REDIRECT_LOOP", 10, 10);
        REASON_WEB_ERROR_UNSUPPORTED_SCHEME = new ErrorReason("REASON_WEB_ERROR_UNSUPPORTED_SCHEME", 11, 11);
        REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE = new ErrorReason("REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE", 12, 12);
        REASON_WEB_ERROR_BAD_URL = new ErrorReason("REASON_WEB_ERROR_BAD_URL", 13, 13);
        REASON_WEB_ERROR_FILE = new ErrorReason("REASON_WEB_ERROR_FILE", 14, 14);
        REASON_WEB_ERROR_FILE_NOT_FOUND = new ErrorReason("REASON_WEB_ERROR_FILE_NOT_FOUND", 15, 15);
        REASON_WEB_ERROR_TOO_MANY_REQUESTS = new ErrorReason("REASON_WEB_ERROR_TOO_MANY_REQUESTS", 16, 16);
        REASON_WEB_ERROR_UNSAFE_RESOURCE = new ErrorReason("REASON_WEB_ERROR_UNSAFE_RESOURCE", 17, 17);
        REASON_WEB_ERROR_RECEIVED_HTTP = new ErrorReason("REASON_WEB_ERROR_RECEIVED_HTTP", 18, 18);
        REASON_WEBVIEW_RENDER_PROCESS_GONE = new ErrorReason("REASON_WEBVIEW_RENDER_PROCESS_GONE", 19, 19);
        ErrorReason[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private ErrorReason(String r3, int r4, int r5) {
        super(r3, r4);
        this.code = r5;
    }

    @NotNull
    public static EnumEntries<ErrorReason> getEntries() {
        return $ENTRIES;
    }

    public static ErrorReason valueOf(String r3) {
        return (ErrorReason) Enum.valueOf(ErrorReason.class, r3);
    }

    public static ErrorReason[] values() {
        return (ErrorReason[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
