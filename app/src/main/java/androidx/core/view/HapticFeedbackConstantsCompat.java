package androidx.core.view;

import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class HapticFeedbackConstantsCompat {
    public static final int CLOCK_TICK = 4;
    public static final int CONFIRM = 16;
    public static final int CONTEXT_CLICK = 6;
    public static final int DRAG_START = 25;

    @VisibleForTesting
    static final int FIRST_CONSTANT_INT = 0;
    public static final int FLAG_IGNORE_VIEW_SETTING = 1;
    public static final int GESTURE_END = 13;
    public static final int GESTURE_START = 12;
    public static final int GESTURE_THRESHOLD_ACTIVATE = 23;
    public static final int GESTURE_THRESHOLD_DEACTIVATE = 24;
    public static final int KEYBOARD_PRESS = 3;
    public static final int KEYBOARD_RELEASE = 7;
    public static final int KEYBOARD_TAP = 3;

    @VisibleForTesting
    static final int LAST_CONSTANT_INT = 27;
    public static final int LONG_PRESS = 0;
    public static final int NO_HAPTICS = -1;
    public static final int REJECT = 17;
    public static final int SEGMENT_FREQUENT_TICK = 27;
    public static final int SEGMENT_TICK = 26;
    public static final int TEXT_HANDLE_MOVE = 9;
    public static final int TOGGLE_OFF = 22;
    public static final int TOGGLE_ON = 21;
    public static final int VIRTUAL_KEY = 1;
    public static final int VIRTUAL_KEY_RELEASE = 8;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface HapticFeedbackFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface HapticFeedbackType {
    }

    private HapticFeedbackConstantsCompat() {
    }

    static int getFeedbackConstantOrFallback(int r5) {
        if (r5 != (-1)) goto L5;
        return -1;
    L5:
        int r3 = Build.VERSION.SDK_INT;
        int r4 = 6;
        if (r3 >= 34) goto L13;
        switch(r5) {
            case 21: goto L11;
            case 22: goto L10;
            case 23: goto L11;
            case 24: goto L10;
            case 25: goto L9;
            case 26: goto L11;
            case 27: goto L10;
            default: goto L13;
        };
    L9:
        r5 = 0;
        goto L13
    L10:
        r5 = 4;
        goto L13
    L11:
        r5 = 6;
    L13:
        if (r3 < 30) goto L15;
    L25:
        r4 = r5;
    L27:
        if (r3 >= 27) goto L35;
        if (r4 != 7) goto L31;
        return -1;
    L31:
        if (r4 != 8) goto L33;
        return -1;
    L33:
        if (r4 != 9) goto L35;
        return -1;
    L35:
        return r4;
    L15:
        if (r5 != 12) goto L17;
    L24:
        r4 = 1;
        goto L27
    L17:
        if (r5 == 13) goto L27;
        if (r5 == 16) goto L24;
        if (r5 != 17) goto L25;
        r4 = 0;
        goto L27
    }
}
