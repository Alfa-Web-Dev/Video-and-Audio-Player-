package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.core.util.Supplier;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ViewConfigurationCompat {
    private static final int NO_FLING_MAX_VELOCITY = Integer.MIN_VALUE;
    private static final int NO_FLING_MIN_VELOCITY = Integer.MAX_VALUE;
    private static final int RESOURCE_ID_NOT_SUPPORTED = -1;
    private static final int RESOURCE_ID_SUPPORTED_BUT_NOT_FOUND = 0;
    private static final String TAG = "ViewConfigCompat";
    private static Method sGetScaledScrollFactorMethod;

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static float getScaledHorizontalScrollFactor(ViewConfiguration r3) {
            return r3.getScaledHorizontalScrollFactor();
        }

        static float getScaledVerticalScrollFactor(ViewConfiguration r3) {
            return r3.getScaledVerticalScrollFactor();
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static int getScaledHoverSlop(ViewConfiguration r3) {
            return r3.getScaledHoverSlop();
        }

        static boolean shouldShowMenuShortcutsWhenKeyboardPresent(ViewConfiguration r3) {
            return r3.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    @RequiresApi(34)
    static class Api34Impl {
        private Api34Impl() {
        }

        static int getScaledMaximumFlingVelocity(@NonNull ViewConfiguration r3, int r4, int r5, int r6) {
            return r3.getScaledMaximumFlingVelocity(r4, r5, r6);
        }

        static int getScaledMinimumFlingVelocity(@NonNull ViewConfiguration r3, int r4, int r5, int r6) {
            return r3.getScaledMinimumFlingVelocity(r4, r5, r6);
        }
    }

    static {
        if (Build.VERSION.SDK_INT != 25) goto L10;
        sGetScaledScrollFactorMethod = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);     // Catch: Exception -> L6
        return;
    L6:
        Log.i(TAG, "Could not find method getScaledScrollFactor() on ViewConfiguration");
        return;
    }

    private ViewConfigurationCompat() {
    }

    private static int getCompatFlingVelocityThreshold(Resources r3, int r4, Supplier<Integer> r5, int r6) {
        if (r4 == (-1)) goto L11;
        if (r4 == 0) goto L9;
        int r7 = r3.getDimensionPixelSize(r4);
        if (r7 < 0) goto L9;
        return r7;
    L9:
        return r6;
    L11:
        return r5.get().intValue();
    }

    private static float getLegacyScrollFactor(ViewConfiguration r3, Context r4) {
        if (Build.VERSION.SDK_INT < 25) goto L11;
        Method r5 = sGetScaledScrollFactorMethod;
        if (r5 == null) goto L11;
        return ((Integer) r5.invoke(r3, null)).intValue();
    L10:
        Log.i(TAG, "Could not find method getScaledScrollFactor() on ViewConfiguration");
    L11:
        TypedValue r6 = new TypedValue();
        if (r4.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r6, true) == true) goto L14;
        return 0.0f;
    L14:
        return r6.getDimension(r4.getResources().getDisplayMetrics());
    }

    private static int getPlatformResId(Resources r3, String r4, String r5) {
        return r3.getIdentifier(r4, r5, "android");
    }

    private static int getPreApi34MaximumFlingVelocityResId(Resources r3, int r4, int r5) {
        if (r4 == 4194304) goto L5;
        return -1;
    L5:
        if (r5 == 26) goto L7;
        return -1;
    L7:
        return getPlatformResId(r3, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
    }

    private static int getPreApi34MinimumFlingVelocityResId(Resources r3, int r4, int r5) {
        if (r4 == 4194304) goto L5;
        return -1;
    L5:
        if (r5 == 26) goto L7;
        return -1;
    L7:
        return getPlatformResId(r3, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
    }

    public static float getScaledHorizontalScrollFactor(@NonNull ViewConfiguration r3, @NonNull Context r4) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.getScaledHorizontalScrollFactor(r3);
    L7:
        return getLegacyScrollFactor(r3, r4);
    }

    public static int getScaledHoverSlop(@NonNull ViewConfiguration r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.getScaledHoverSlop(r3);
    L7:
        return r3.getScaledTouchSlop() / 2;
    }

    public static int getScaledMaximumFlingVelocity(@NonNull Context r3, @NonNull final ViewConfiguration r4, int r5, int r6, int r7) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getScaledMaximumFlingVelocity(r4, r5, r6, r7);
    L7:
        if (isInputDeviceInfoValid(r5, r6, r7) == true) goto L9;
        return Integer.MIN_VALUE;
    L9:
        Resources r8 = r3.getResources();
        int r9 = getPreApi34MaximumFlingVelocityResId(r8, r7, r6);
        Objects.requireNonNull(r4);
        return getCompatFlingVelocityThreshold(r8, r9, new h0(r4), Integer.MIN_VALUE);
    }

    public static int getScaledMinimumFlingVelocity(@NonNull Context r3, @NonNull final ViewConfiguration r4, int r5, int r6, int r7) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getScaledMinimumFlingVelocity(r4, r5, r6, r7);
    L7:
        if (isInputDeviceInfoValid(r5, r6, r7) == true) goto L9;
        return Integer.MAX_VALUE;
    L9:
        Resources r8 = r3.getResources();
        int r9 = getPreApi34MinimumFlingVelocityResId(r8, r7, r6);
        Objects.requireNonNull(r4);
        return getCompatFlingVelocityThreshold(r8, r9, new i0(r4), Integer.MAX_VALUE);
    }

    @ReplaceWith(expression = "config.getScaledPagingTouchSlop()")
    @Deprecated
    public static int getScaledPagingTouchSlop(ViewConfiguration r3) {
        return r3.getScaledPagingTouchSlop();
    }

    public static float getScaledVerticalScrollFactor(@NonNull ViewConfiguration r3, @NonNull Context r4) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.getScaledVerticalScrollFactor(r3);
    L7:
        return getLegacyScrollFactor(r3, r4);
    }

    @ReplaceWith(expression = "config.hasPermanentMenuKey()")
    @Deprecated
    public static boolean hasPermanentMenuKey(ViewConfiguration r3) {
        return r3.hasPermanentMenuKey();
    }

    private static boolean isInputDeviceInfoValid(int r3, int r4, int r5) {
        InputDevice r6 = InputDevice.getDevice(r3);
        if (r6 != null) goto L5;
        return false;
    L5:
        if (r6.getMotionRange(r4, r5) == null) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean shouldShowMenuShortcutsWhenKeyboardPresent(@NonNull ViewConfiguration r3, @NonNull Context r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        Resources r5 = r4.getResources();
        int r6 = getPlatformResId(r5, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        if (r6 != 0) goto L9;
        return false;
    L9:
        if (r5.getBoolean(r6) == false) goto L14;
        return true;
    L14:
        return false;
    L5:
        return Api28Impl.shouldShowMenuShortcutsWhenKeyboardPresent(r3);
    }
}
