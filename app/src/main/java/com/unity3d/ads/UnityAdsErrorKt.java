package com.unity3d.ads;

import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import gatewayprotocol.v1.ErrorOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\f\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\f\u001a\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0001\u001a\n\u0010\u001b\u001a\u00020\u0001*\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"BOLD_LOAD_FAIL_MSG_PREF", "", "MSG_BOLD_LOAD_FAIL_TIME_OUT", "MSG_BOLD_LOAD_FAIL_NO_FILL", "MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED", "MSG_BOLD_LOAD_FAIL_PLACEMENT_NOT_FOUND", "MSG_BOLD_LOAD_FAIL_PROTO_ERROR", "MSG_BOLD_LOAD_FAIL_UNSUPPORTED_PLACEMENT", "MSG_BOLD_LOAD_FAIL_NETWORK_ERROR", "MSG_BOLD_LOAD_FAIL_INSUFFICIENT_STORAGE", "MSG_BOLD_LOAD_FAIL_PARSING_ERROR", "getLoadErrorMsg", "Lgatewayprotocol/v1/ErrorOuterClass$PublicErrorCode;", "MSG_INIT_FAIL_TIMEOUT", "MSG_INIT_FAIL_UNKNOWN_ERROR", "MSG_INIT_FAIL_GAME_NOT_FOUND", "MSG_INIT_FAIL_WRONG_PLATFORM", "MSG_INIT_FAIL_PARSING_ERROR", "MSG_INIT_FAIL_SYSTEM_ERROR", "MSG_INIT_FAIL_NETWORK_ERROR", "MSG_INIT_FAIL_INSUFFICIENT_STORAGE", "getInitErrorMsg", AndroidGetAdPlayerContext.KEY_GAME_ID, "MSG_BOLD_SHOW_FAIL_AD_OBJECT_EXPIRED", "MSG_BOLD_SHOW_FAIL_TIMEOUT", "MSG_BOLD_SHOW_FAIL_ALREADY_SHOWING", "MSG_BOLD_SHOW_FAIL_INTERNAL_ERROR", "getShowErrorMsg", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsErrorKt {

    @NotNull
    private static final String BOLD_LOAD_FAIL_MSG_PREF = "Unity Ads SDK ad load failed:";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_INSUFFICIENT_STORAGE = "Unity Ads SDK ad load failed: Insufficient storage space on the device. Free up space and try again.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_NETWORK_ERROR = "Unity Ads SDK ad load failed: Network error occurred. Check your network connection and try again later.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_NO_FILL = "Unity Ads SDK ad load failed: No ad fill available for the requested placement.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_PARSING_ERROR = "Unity Ads SDK ad load failed: Internal error occurred while parsing ad response.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_PLACEMENT_NOT_FOUND = "Unity Ads SDK ad load failed: Placement not found. Use the correct placement ID from your Unity Ads Monetization dashboard.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_PROTO_ERROR = "Unity Ads SDK ad load failed: Internal protocol error occurred. Try again later.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED = "Unity Ads SDK ad load failed: The Unity Ads SDK is not initialized. Initialize the SDK before loading ads.";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_TIME_OUT = "Unity Ads SDK ad load failed: Request timed out. Check your network connection and try again later.\n";

    @NotNull
    public static final String MSG_BOLD_LOAD_FAIL_UNSUPPORTED_PLACEMENT = "Unity Ads SDK ad load failed: The placement ID doesn’t match the ad format or the placement type. Check your placement settings in the Monetization dashboard.";

    @NotNull
    public static final String MSG_BOLD_SHOW_FAIL_AD_OBJECT_EXPIRED = "Unity Ads SDK ad show failed: The ad has expired. Load a new ad.";

    @NotNull
    public static final String MSG_BOLD_SHOW_FAIL_ALREADY_SHOWING = "Unity Ads SDK ad show failed: An ad is already being shown. Wait until the current ad finishes before showing a new one.";

    @NotNull
    public static final String MSG_BOLD_SHOW_FAIL_INTERNAL_ERROR = "Unity Ads SDK ad show failed: Internal error occurred.";

    @NotNull
    public static final String MSG_BOLD_SHOW_FAIL_TIMEOUT = "Unity Ads SDK ad show failed: Request timed out. Check your network connection and try again later.";

    @NotNull
    public static final String MSG_INIT_FAIL_GAME_NOT_FOUND = "Invalid Game ID: %s. Verify the Game ID in your Unity Ads Monetization dashboard.";

    @NotNull
    public static final String MSG_INIT_FAIL_INSUFFICIENT_STORAGE = "Unity Ads SDK initialization failed: Insufficient storage space on the device. Free up space and try again.";

    @NotNull
    public static final String MSG_INIT_FAIL_NETWORK_ERROR = "Unity Ads SDK initialization failed: Network error occurred. Check your network connection and try again later.";

    @NotNull
    public static final String MSG_INIT_FAIL_PARSING_ERROR = "Unity Ads SDK initialization failed: Internal protocol error occurred.Try again later.";

    @NotNull
    public static final String MSG_INIT_FAIL_SYSTEM_ERROR = "Unity Ads SDK initialization failed: System error occurred. Try again later.";

    @NotNull
    public static final String MSG_INIT_FAIL_TIMEOUT = "Unity Ads SDK initialization failed: Request timed out. Check your network connection and try again later.";

    @NotNull
    public static final String MSG_INIT_FAIL_UNKNOWN_ERROR = "Unity Ads SDK initialization failed: Unknown error occurred.";

    @NotNull
    public static final String MSG_INIT_FAIL_WRONG_PLATFORM = "Unity Ads SDK initialization failed: Game ID mismatch. Use the correct Game ID for the target platform from your Unity Ads Monetization dashboard.";

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[ErrorOuterClass.PublicErrorCode.values().length];
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L63:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L75:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L47:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L51:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_PROTO.ordinal()] = 5;     // Catch: NoSuchFieldError -> L27
        L59:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L28
        L69:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK.ordinal()] = 7;     // Catch: NoSuchFieldError -> L29
        L55:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L30
        L65:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_ADVIEWER.ordinal()] = 9;     // Catch: NoSuchFieldError -> L31
        L67:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_UNKNOWN.ordinal()] = 10;     // Catch: NoSuchFieldError -> L32
        L43:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_NOT_FOUND.ordinal()] = 11;     // Catch: NoSuchFieldError -> L33
        L61:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM.ordinal()] = 12;     // Catch: NoSuchFieldError -> L34
        L73:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_PROTO.ordinal()] = 13;     // Catch: NoSuchFieldError -> L35
        L41:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM.ordinal()] = 14;     // Catch: NoSuchFieldError -> L36
        L53:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_NETWORK.ordinal()] = 15;     // Catch: NoSuchFieldError -> L37
        L71:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM.ordinal()] = 16;     // Catch: NoSuchFieldError -> L38
        L45:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_EXPIRED.ordinal()] = 17;     // Catch: NoSuchFieldError -> L39
        L49:
            r3[ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN.ordinal()] = 18;     // Catch: NoSuchFieldError -> L40
        L21:
            $EnumSwitchMapping$0 = r3;
        }
    }

    @Nullable
    public static final String getInitErrorMsg(@NotNull ErrorOuterClass.PublicErrorCode r3, @Nullable String r4) {
        Intrinsics.h(r3, "<this>");
        int r5 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r5 == 1) goto L21;
        switch(r5) {
            case 10: goto L19;
            case 11: goto L18;
            case 12: goto L15;
            case 13: goto L13;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L7;
            default: goto L5;
        };
    L5:
        return null;
    L7:
        return MSG_INIT_FAIL_INSUFFICIENT_STORAGE;
    L9:
        return MSG_INIT_FAIL_NETWORK_ERROR;
    L11:
        return MSG_INIT_FAIL_SYSTEM_ERROR;
    L13:
        return MSG_INIT_FAIL_PARSING_ERROR;
    L15:
        return MSG_INIT_FAIL_WRONG_PLATFORM;
    L19:
        return MSG_INIT_FAIL_UNKNOWN_ERROR;
    L18:
        return String.format(MSG_INIT_FAIL_GAME_NOT_FOUND, new Object[]{r4});
    L21:
        return MSG_INIT_FAIL_TIMEOUT;
    }

    public static /* synthetic */ String getInitErrorMsg$default(ErrorOuterClass.PublicErrorCode r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = null;
    L6:
        return getInitErrorMsg(r3, r4);
    }

    @Nullable
    public static final String getLoadErrorMsg(@NotNull ErrorOuterClass.PublicErrorCode r3) {
        Intrinsics.h(r3, "<this>");
        switch(WhenMappings.$EnumSwitchMapping$0[r3.ordinal()]) {
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return null;
    L6:
        return MSG_BOLD_LOAD_FAIL_PARSING_ERROR;
    L8:
        return MSG_BOLD_LOAD_FAIL_INSUFFICIENT_STORAGE;
    L10:
        return MSG_BOLD_LOAD_FAIL_NETWORK_ERROR;
    L12:
        return MSG_BOLD_LOAD_FAIL_UNSUPPORTED_PLACEMENT;
    L14:
        return MSG_BOLD_LOAD_FAIL_PROTO_ERROR;
    L16:
        return MSG_BOLD_LOAD_FAIL_PLACEMENT_NOT_FOUND;
    L18:
        return MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED;
    L20:
        return MSG_BOLD_LOAD_FAIL_NO_FILL;
    L22:
        return MSG_BOLD_LOAD_FAIL_TIME_OUT;
    }

    @NotNull
    public static final String getShowErrorMsg(@NotNull ErrorOuterClass.PublicErrorCode r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r4 != 1) goto L5;
        return MSG_BOLD_SHOW_FAIL_TIMEOUT;
    L5:
        if (r4 != 17) goto L7;
        return MSG_BOLD_SHOW_FAIL_AD_OBJECT_EXPIRED;
    L7:
        if (r4 == 18) goto L10;
        return MSG_BOLD_SHOW_FAIL_INTERNAL_ERROR;
    L10:
        return MSG_BOLD_SHOW_FAIL_ALREADY_SHOWING;
    }
}
