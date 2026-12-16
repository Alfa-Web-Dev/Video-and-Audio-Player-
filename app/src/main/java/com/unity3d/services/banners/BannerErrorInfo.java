package com.unity3d.services.banners;

import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsErrorKt;
import gatewayprotocol.v1.ErrorOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public class BannerErrorInfo {
    public BannerErrorCode errorCode;
    public String errorMessage;
    public int publicErrorCode;

    /* JADX INFO: renamed from: com.unity3d.services.banners.BannerErrorInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError = null;
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError = null;
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$banners$BannerErrorCode = null;

        static {
            int[] r3 = new int[UnityAds.UnityAdsShowError.values().length];
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError = r3;
            r3[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L27
        L64:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.NOT_INITIALIZED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L28
        L46:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.NOT_READY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L29
        L60:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.VIDEO_PLAYER_ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L30
        L66:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.INVALID_ARGUMENT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L31
        L48:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.NO_CONNECTION.ordinal()] = 6;     // Catch: NoSuchFieldError -> L32
        L52:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.INTERNAL_ERROR.ordinal()] = 7;     // Catch: NoSuchFieldError -> L33
        L76:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 8;     // Catch: NoSuchFieldError -> L34
        L44:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[UnityAds.UnityAdsShowError.EXPIRED.ordinal()] = 9;     // Catch: NoSuchFieldError -> L35
        L16:
            int[] r5 = new int[UnityAds.UnityAdsLoadError.values().length];
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError = r5;
            r5[UnityAds.UnityAdsLoadError.INITIALIZE_FAILED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L36
        L72:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[UnityAds.UnityAdsLoadError.INVALID_ARGUMENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L37
        L56:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[UnityAds.UnityAdsLoadError.TIMEOUT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L38
        L68:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[UnityAds.UnityAdsLoadError.INTERNAL_ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L39
        L70:
            $SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[UnityAds.UnityAdsLoadError.NO_FILL.ordinal()] = 5;     // Catch: NoSuchFieldError -> L40
        L22:
            int[] r4 = new int[BannerErrorCode.values().length];
            $SwitchMap$com$unity3d$services$banners$BannerErrorCode = r4;
            r4[BannerErrorCode.NATIVE_ERROR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L41
        L74:
            $SwitchMap$com$unity3d$services$banners$BannerErrorCode[BannerErrorCode.NO_FILL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L42
        L50:
            $SwitchMap$com$unity3d$services$banners$BannerErrorCode[BannerErrorCode.WEBVIEW_ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L43
            return;
        }
    }

    public BannerErrorInfo(String r3, BannerErrorCode r4) {
        this.errorCode = r4;
        this.errorMessage = r3;
    }

    public static BannerErrorInfo fromLoadError(UnityAds.UnityAdsLoadError r3, String r4) {
        int r5 = AnonymousClass1.$SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[r3.ordinal()];
        if (r5 == 1) goto L19;
        if (r5 == 2) goto L19;
        if (r5 == 3) goto L19;
        if (r5 == 4) goto L17;
        if (r5 == 5) goto L15;
        return new BannerErrorInfo(r4, BannerErrorCode.UNKNOWN);
    L15:
        return new BannerErrorInfo(r4, BannerErrorCode.NO_FILL);
    L17:
        return new BannerErrorInfo(r4, BannerErrorCode.WEBVIEW_ERROR);
    L19:
        return new BannerErrorInfo(r4, BannerErrorCode.NATIVE_ERROR);
    }

    public static BannerErrorInfo fromShowError(UnityAds.UnityAdsShowError r3, String r4) {
        switch(AnonymousClass1.$SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[r3.ordinal()]) {
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L7;
            default: goto L5;
        };
    L5:
        return new BannerErrorInfo(r4, BannerErrorCode.UNKNOWN, 0);
    L7:
        return new BannerErrorInfo(UnityAdsErrorKt.getShowErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_EXPIRED), BannerErrorCode.NATIVE_ERROR, ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_EXPIRED_VALUE);
    L9:
        return new BannerErrorInfo(UnityAdsErrorKt.getShowErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT), BannerErrorCode.NATIVE_ERROR, 2);
    L11:
        return new BannerErrorInfo(UnityAdsErrorKt.getShowErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_INTERNAL), BannerErrorCode.WEBVIEW_ERROR, ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_INTERNAL_VALUE);
    L13:
        return new BannerErrorInfo(UnityAdsErrorKt.getShowErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN), BannerErrorCode.NATIVE_ERROR, ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN_VALUE);
    }

    public UnityAds.UnityAdsLoadError toLoadError() {
        int r3 = AnonymousClass1.$SwitchMap$com$unity3d$services$banners$BannerErrorCode[this.errorCode.ordinal()];
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L13;
        if (r3 == 3) goto L11;
        return UnityAds.UnityAdsLoadError.INTERNAL_ERROR;
    L11:
        return UnityAds.UnityAdsLoadError.INTERNAL_ERROR;
    L13:
        return UnityAds.UnityAdsLoadError.NO_FILL;
    L15:
        return UnityAds.UnityAdsLoadError.INVALID_ARGUMENT;
    }

    public BannerErrorInfo(String r3, BannerErrorCode r4, int r5) {
        this.errorCode = r4;
        this.errorMessage = r3;
        this.publicErrorCode = r5;
    }

    public static BannerErrorInfo fromLoadError(UnityAdsError r3) {
        return new BannerErrorInfo(r3.getMessage(), BannerErrorCode.NATIVE_ERROR, r3.getCode());
    }
}
