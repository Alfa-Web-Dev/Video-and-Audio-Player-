package com.unity3d.ads.core.extensions;

import com.unity3d.ads.adplayer.model.ErrorReason;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"webResourceToErrorReason", "Lcom/unity3d/ads/adplayer/model/ErrorReason;", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IntExtensionKt {
    @NotNull
    public static final ErrorReason webResourceToErrorReason(int r3) {
        switch(r3) {
            case -16: goto L36;
            case -15: goto L34;
            case -14: goto L32;
            case -13: goto L30;
            case -12: goto L28;
            case -11: goto L26;
            case -10: goto L24;
            case -9: goto L22;
            case -8: goto L20;
            case -7: goto L18;
            case -6: goto L16;
            case -5: goto L14;
            case -4: goto L12;
            case -3: goto L10;
            case -2: goto L8;
            case -1: goto L6;
            default: goto L4;
        };
    L4:
        return ErrorReason.REASON_UNKNOWN;
    L6:
        return ErrorReason.REASON_WEB_ERROR_UNKNOWN;
    L8:
        return ErrorReason.REASON_WEB_ERROR_HOST_LOOKUP;
    L10:
        return ErrorReason.REASON_WEB_ERROR_UNSUPPORTED_AUTH_SCHEME;
    L12:
        return ErrorReason.REASON_WEB_ERROR_AUTHENTICATION;
    L14:
        return ErrorReason.REASON_WEB_ERROR_PROXY_AUTHENTICATION;
    L16:
        return ErrorReason.REASON_WEB_ERROR_CONNECT;
    L18:
        return ErrorReason.REASON_WEB_ERROR_IO;
    L20:
        return ErrorReason.REASON_WEB_ERROR_TIMEOUT;
    L22:
        return ErrorReason.REASON_WEB_ERROR_REDIRECT_LOOP;
    L24:
        return ErrorReason.REASON_WEB_ERROR_UNSUPPORTED_SCHEME;
    L26:
        return ErrorReason.REASON_WEB_ERROR_FAILED_SSL_HANDSHAKE;
    L28:
        return ErrorReason.REASON_WEB_ERROR_BAD_URL;
    L30:
        return ErrorReason.REASON_WEB_ERROR_FILE;
    L32:
        return ErrorReason.REASON_WEB_ERROR_FILE_NOT_FOUND;
    L34:
        return ErrorReason.REASON_WEB_ERROR_TOO_MANY_REQUESTS;
    L36:
        return ErrorReason.REASON_WEB_ERROR_UNSAFE_RESOURCE;
    }
}
