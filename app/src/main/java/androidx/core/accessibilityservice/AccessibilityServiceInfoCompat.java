package androidx.core.accessibilityservice;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityServiceInfoCompat {
    public static final int CAPABILITY_CAN_FILTER_KEY_EVENTS = 8;
    public static final int CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY = 4;
    public static final int CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = 2;
    public static final int CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = 1;
    public static final int FEEDBACK_ALL_MASK = -1;
    public static final int FEEDBACK_BRAILLE = 32;
    public static final int FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = 2;
    public static final int FLAG_REPORT_VIEW_IDS = 16;
    public static final int FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY = 8;
    public static final int FLAG_REQUEST_FILTER_KEY_EVENTS = 32;
    public static final int FLAG_REQUEST_TOUCH_EXPLORATION_MODE = 4;

    private AccessibilityServiceInfoCompat() {
    }

    @NonNull
    public static String capabilityToString(int r3) {
        if (r3 != 1) goto L5;
        return "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
    L5:
        if (r3 != 2) goto L7;
        return "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION";
    L7:
        if (r3 != 4) goto L9;
        return "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
    L9:
        if (r3 == 8) goto L12;
        return "UNKNOWN";
    L12:
        return "CAPABILITY_CAN_FILTER_KEY_EVENTS";
    }

    @NonNull
    public static String feedbackTypeToString(int r4) {
        StringBuilder r3 = new StringBuilder();
        r3.append("[");
    L3:
        if (r4 <= 0) goto L22;
        int r5 = 1 << Integer.numberOfTrailingZeros(r4);
        r4 = r4 & (~r5);
        if (r3.length() <= 1) goto L7;
        r3.append(", ");
    L7:
        if (r5 != 1) goto L9;
        r3.append("FEEDBACK_SPOKEN");
        goto L3
    L9:
        if (r5 != 2) goto L11;
        r3.append("FEEDBACK_HAPTIC");
        goto L3
    L11:
        if (r5 != 4) goto L13;
        r3.append("FEEDBACK_AUDIBLE");
        goto L3
    L13:
        if (r5 != 8) goto L15;
        r3.append("FEEDBACK_VISUAL");
        goto L3
    L15:
        if (r5 != 16) goto L3;
        r3.append("FEEDBACK_GENERIC");
        goto L3
    L22:
        r3.append("]");
        return r3.toString();
    }

    @Nullable
    public static String flagToString(int r3) {
        if (r3 != 1) goto L5;
        return "DEFAULT";
    L5:
        if (r3 != 2) goto L7;
        return "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
    L7:
        if (r3 != 4) goto L9;
        return "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
    L9:
        if (r3 != 8) goto L11;
        return "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
    L11:
        if (r3 != 16) goto L13;
        return "FLAG_REPORT_VIEW_IDS";
    L13:
        if (r3 == 32) goto L16;
        return null;
    L16:
        return "FLAG_REQUEST_FILTER_KEY_EVENTS";
    }

    @ReplaceWith(expression = "info.getCapabilities()")
    @Deprecated
    public static int getCapabilities(@NonNull AccessibilityServiceInfo r3) {
        return r3.getCapabilities();
    }

    @Nullable
    @ReplaceWith(expression = "info.loadDescription(packageManager)")
    @Deprecated
    public static String loadDescription(@NonNull AccessibilityServiceInfo r3, @NonNull PackageManager r4) {
        return r3.loadDescription(r4);
    }
}
