package com.tiktok.util;

import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes6.dex */
public class TTConst {
    public static final String ERROR_MESSAGE_INVALID_ID = "Invalid appId or tiktokAppId";
    public static final String TRACK_TYPE = "type";
    public static final String TRACK_TYPE_AUTO = "auto";
    public static final String TTSDK_APP_2DR_TIME = "com.tiktok.sdk.2drTime";
    public static final String TTSDK_APP_ANONYMOUS_ID = "com.tiktok.sdk.anonymousId";
    public static final String TTSDK_APP_FIRST_INSTALL = "com.tiktok.sdk.firstInstall";
    public static final String TTSDK_APP_LAST_LAUNCH = "com.tiktok.sdk.lastLaunch";
    public static final String TTSDK_APP_SENSIG_LIST = "com.tiktok.sdk.anonymousId.list";
    public static final String TTSDK_APP_SENSIG_VERSION = "com.tiktok.sdk.anonymousId.version";
    public static final int TTSDK_EXCEPTION_CRASH = 3;
    public static final int TTSDK_EXCEPTION_NET_ERROR = 1;
    public static final int TTSDK_EXCEPTION_SDK_CATCH = 2;
    public static final String TTSDK_KEY_VALUE_STORE = "com.tiktok.sdk.keystore";
    public static final String TTSDK_PREFIX = "com.tiktok";
    public static final String TTSDK_USER_AGENT = "com.tiktok.user.agent";

    public static final enum ApiErrorCodes extends Enum<ApiErrorCodes> {
        private static final /* synthetic */ ApiErrorCodes[] $VALUES = null;
        public static final ApiErrorCodes API_ERROR = null;
        public static final ApiErrorCodes PARTIAL_SUCCESS = null;
        public Integer code;

        static {
            ApiErrorCodes r3 = new ApiErrorCodes("PARTIAL_SUCCESS", 0, 20001);
            PARTIAL_SUCCESS = r3;
            ApiErrorCodes r4 = new ApiErrorCodes("API_ERROR", 1, Integer.valueOf(MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND));
            API_ERROR = r4;
            $VALUES = new ApiErrorCodes[]{r3, r4};
        }

        private ApiErrorCodes(String r3, int r4, Integer r5) {
            super(r3, r4);
            this.code = r5;
        }

        public static ApiErrorCodes valueOf(String r3) {
            return (ApiErrorCodes) Enum.valueOf(ApiErrorCodes.class, r3);
        }

        public static ApiErrorCodes[] values() {
            return (ApiErrorCodes[]) $VALUES.clone();
        }
    }

    public static final enum AutoEvents extends Enum<AutoEvents> {
        private static final /* synthetic */ AutoEvents[] $VALUES = null;
        public static final AutoEvents InstallApp = null;
        public static final AutoEvents LaunchAPP = null;
        public static final AutoEvents SecondDayRetention = null;
        public String name;

        static {
            AutoEvents r3 = new AutoEvents("InstallApp", 0, "InstallApp");
            InstallApp = r3;
            AutoEvents r4 = new AutoEvents("SecondDayRetention", 1, "2Dretention");
            SecondDayRetention = r4;
            AutoEvents r5 = new AutoEvents("LaunchAPP", 2, "LaunchAPP");
            LaunchAPP = r5;
            $VALUES = new AutoEvents[]{r3, r4, r5};
        }

        private AutoEvents(String r3, int r4, String r5) {
            super(r3, r4);
            this.name = r5;
        }

        public static AutoEvents valueOf(String r3) {
            return (AutoEvents) Enum.valueOf(AutoEvents.class, r3);
        }

        public static AutoEvents[] values() {
            return (AutoEvents[]) $VALUES.clone();
        }
    }

    public TTConst() {
    }
}
