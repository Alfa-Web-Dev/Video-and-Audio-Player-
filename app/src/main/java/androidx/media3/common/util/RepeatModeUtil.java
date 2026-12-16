package androidx.media3.common.util;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class RepeatModeUtil {
    public static final int REPEAT_TOGGLE_MODE_ALL = 2;
    public static final int REPEAT_TOGGLE_MODE_NONE = 0;
    public static final int REPEAT_TOGGLE_MODE_ONE = 1;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatToggleModes {
    }

    private RepeatModeUtil() {
    }

    public static int getNextRepeatMode(int r3, int r4) {
        int r5 = 1;
    L4:
        if (r5 > 2) goto L9;
        int r6 = (r3 + r5) % 3;
        if (isRepeatModeEnabled(r6, r4) == true) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r6;
    L9:
        return r3;
    }

    public static boolean isRepeatModeEnabled(int r3, int r4) {
        if (r3 != 0) goto L5;
        return true;
    L5:
        if (r3 == 1) goto L14;
        if (r3 == 2) goto L10;
        return false;
    L10:
        if ((r4 & 2) == 0) goto L12;
        return true;
    L12:
        return false;
    L14:
        if ((r4 & 1) == 0) goto L16;
        return true;
    L16:
        return false;
    }
}
