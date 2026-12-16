package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class DisplayCompat {
    private static final int DISPLAY_SIZE_4K_HEIGHT = 2160;
    private static final int DISPLAY_SIZE_4K_WIDTH = 3840;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        @NonNull
        static ModeCompat getMode(@NonNull Context r3, @NonNull Display r4) {
            Display.Mode r5 = r4.getMode();
            Point r6 = DisplayCompat.getCurrentDisplaySizeFromWorkarounds(r3, r4);
            if (r6 == null) goto L10;
            if (physicalSizeEquals(r5, r6) == true) goto L10;
            return new ModeCompat(r5, r6);
        L10:
            return new ModeCompat(r5, true);
        }

        @NonNull
        @SuppressLint({"ArrayReturn"})
        public static ModeCompat[] getSupportedModes(@NonNull Context r6, @NonNull Display r7) {
            Display.Mode[] r3 = r7.getSupportedModes();
            ModeCompat[] r4 = new ModeCompat[r3.length];
            Display.Mode r5 = r7.getMode();
            Point r8 = DisplayCompat.getCurrentDisplaySizeFromWorkarounds(r6, r7);
            int r9 = 0;
            if (r8 == null) goto L16;
            if (physicalSizeEquals(r5, r8) == true) goto L16;
            int r10 = 0;
        L9:
            if (r10 >= r3.length) goto L18;
            if (physicalSizeEquals(r3[r10], r5) == false) goto L13;
            ModeCompat r11 = new ModeCompat(r3[r10], r8);
        L14:
            r4[r10] = r11;
            r10 = r10 + 1;
            goto L9
        L13:
            r11 = new ModeCompat(r3[r10], false);
        L18:
            return r4;
        L16:
            if (r9 >= r3.length) goto L18;
            r4[r9] = new ModeCompat(r3[r9], physicalSizeEquals(r3[r9], r5));
            r9 = r9 + 1;
            goto L16
        }

        static boolean isCurrentModeTheLargestMode(@NonNull Display r7) {
            Display.Mode r3 = r7.getMode();
            Display.Mode[] r8 = r7.getSupportedModes();
            int r4 = r8.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L11;
            Display.Mode r6 = r8[r5];
            if (r3.getPhysicalHeight() < r6.getPhysicalHeight()) goto L10;
            if (r3.getPhysicalWidth() < r6.getPhysicalWidth()) goto L10;
            r5 = r5 + 1;
        L10:
            return false;
        L11:
            return true;
        }

        static boolean physicalSizeEquals(Display.Mode r3, Point r4) {
            if (r3.getPhysicalWidth() != r4.x) goto L7;
            if (r3.getPhysicalHeight() != r4.y) goto L7;
            return true;
        L7:
            if (r3.getPhysicalWidth() == r4.y) goto L9;
            return false;
        L9:
            if (r3.getPhysicalHeight() != r4.x) goto L15;
            return true;
        L15:
            return false;
        }

        static boolean physicalSizeEquals(Display.Mode r3, Display.Mode r4) {
            if (r3.getPhysicalWidth() == r4.getPhysicalWidth()) goto L5;
            return false;
        L5:
            if (r3.getPhysicalHeight() != r4.getPhysicalHeight()) goto L10;
            return true;
        L10:
            return false;
        }
    }

    public static final class ModeCompat {
        private final boolean mIsNative;
        private final Display.Mode mMode;
        private final Point mPhysicalSize;

        @RequiresApi(23)
        static class Api23Impl {
            private Api23Impl() {
            }

            static int getPhysicalHeight(Display.Mode r3) {
                return r3.getPhysicalHeight();
            }

            static int getPhysicalWidth(Display.Mode r3) {
                return r3.getPhysicalWidth();
            }
        }

        ModeCompat(@NonNull Point r3) {
            Preconditions.checkNotNull(r3, "physicalSize == null");
            this.mPhysicalSize = r3;
            this.mMode = null;
            this.mIsNative = true;
        }

        public int getPhysicalHeight() {
            return this.mPhysicalSize.y;
        }

        public int getPhysicalWidth() {
            return this.mPhysicalSize.x;
        }

        @Deprecated
        public boolean isNative() {
            return this.mIsNative;
        }

        @Nullable
        @RequiresApi(23)
        public Display.Mode toMode() {
            return this.mMode;
        }

        @RequiresApi(23)
        ModeCompat(@NonNull Display.Mode r4, boolean r5) {
            Preconditions.checkNotNull(r4, "mode == null, can't wrap a null reference");
            this.mPhysicalSize = new Point(Api23Impl.getPhysicalWidth(r4), Api23Impl.getPhysicalHeight(r4));
            this.mMode = r4;
            this.mIsNative = r5;
        }

        @RequiresApi(23)
        ModeCompat(@NonNull Display.Mode r3, @NonNull Point r4) {
            Preconditions.checkNotNull(r3, "mode == null, can't wrap a null reference");
            Preconditions.checkNotNull(r4, "physicalSize == null");
            this.mPhysicalSize = r4;
            this.mMode = r3;
            this.mIsNative = true;
        }
    }

    private DisplayCompat() {
    }

    static Point getCurrentDisplaySizeFromWorkarounds(@NonNull Context r3, @NonNull Display r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        Point r5 = parsePhysicalDisplaySizeFromSystemProperties("sys.display-size", r4);
    L6:
        if (r5 == null) goto L9;
        return r5;
    L9:
        if (isSonyBravia4kTv(r3) == true) goto L11;
    L14:
        return null;
    L11:
        if (isCurrentModeTheLargestMode(r4) == false) goto L14;
        return new Point(DISPLAY_SIZE_4K_WIDTH, DISPLAY_SIZE_4K_HEIGHT);
    L5:
        r5 = parsePhysicalDisplaySizeFromSystemProperties("vendor.display-size", r4);
        goto L6
    }

    @NonNull
    private static Point getDisplaySize(@NonNull Context r3, @NonNull Display r4) {
        Point r5 = getCurrentDisplaySizeFromWorkarounds(r3, r4);
        if (r5 == null) goto L5;
        return r5;
    L5:
        Point r6 = new Point();
        r4.getRealSize(r6);
        return r6;
    }

    @NonNull
    public static ModeCompat getMode(@NonNull Context r3, @NonNull Display r4) {
        return Api23Impl.getMode(r3, r4);
    }

    @NonNull
    @SuppressLint({"ArrayReturn"})
    public static ModeCompat[] getSupportedModes(@NonNull Context r3, @NonNull Display r4) {
        return Api23Impl.getSupportedModes(r3, r4);
    }

    @Nullable
    private static String getSystemProperty(String r3) {
        Class<?> r4 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L4
        return (String) r4.getMethod("get", new Class[]{String.class}).invoke(r4, new Object[]{r3});
    L4:
        return null;
    }

    static boolean isCurrentModeTheLargestMode(@NonNull Display r3) {
        return Api23Impl.isCurrentModeTheLargestMode(r3);
    }

    private static boolean isSonyBravia4kTv(@NonNull Context r3) {
        if (isTv(r3) == true) goto L5;
        return false;
    L5:
        if ("Sony".equals(Build.MANUFACTURER) == true) goto L7;
        return false;
    L7:
        if (Build.MODEL.startsWith("BRAVIA") == true) goto L9;
        return false;
    L9:
        if (r3.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd") == false) goto L16;
        return true;
    L16:
        return false;
    }

    private static boolean isTv(@NonNull Context r3) {
        UiModeManager r4 = (UiModeManager) r3.getSystemService("uimode");
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getCurrentModeType() != 4) goto L10;
        return true;
    L10:
        return false;
    }

    private static Point parseDisplaySize(@NonNull String r3) throws NumberFormatException {
        String[] r4 = r3.trim().split("x", -1);
        if (r4.length != 2) goto L10;
        int r5 = Integer.parseInt(r4[0]);
        int r6 = Integer.parseInt(r4[1]);
        if (r5 <= 0) goto L10;
        if (r6 <= 0) goto L10;
        return new Point(r5, r6);
    L10:
        throw new NumberFormatException();
    }

    @Nullable
    private static Point parsePhysicalDisplaySizeFromSystemProperties(@NonNull String r3, @NonNull Display r4) {
        if (r4.getDisplayId() == 0) goto L5;
        return null;
    L5:
        String r5 = getSystemProperty(r3);
        if (TextUtils.isEmpty(r5) == true) goto L11;
        if (r5 == null) goto L11;
        return parseDisplaySize(r5);
    L11:
        return null;
    }
}
