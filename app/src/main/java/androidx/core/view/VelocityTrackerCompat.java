package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class VelocityTrackerCompat {
    private static Map<VelocityTracker, VelocityTrackerFallback> sFallbackTrackers;

    @RequiresApi(34)
    private static class Api34Impl {
        private Api34Impl() {
        }

        static float getAxisVelocity(VelocityTracker r3, int r4, int r5) {
            return r3.getAxisVelocity(r4, r5);
        }

        static boolean isAxisSupported(VelocityTracker r3, int r4) {
            return r3.isAxisSupported(r4);
        }

        static float getAxisVelocity(VelocityTracker r3, int r4) {
            return r3.getAxisVelocity(r4);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface VelocityTrackableMotionEventAxis {
    }

    static {
        sFallbackTrackers = Collections.synchronizedMap(new WeakHashMap());
    }

    private VelocityTrackerCompat() {
    }

    public static void addMovement(@NonNull VelocityTracker r3, @NonNull MotionEvent r4) {
        r3.addMovement(r4);
        if (Build.VERSION.SDK_INT < 34) goto L6;
        return;
    L6:
        if (r4.getSource() == 4194304) goto L8;
        return;
    L8:
        if (sFallbackTrackers.containsKey(r3) == true) goto L10;
        sFallbackTrackers.put(r3, new VelocityTrackerFallback());
    L10:
        sFallbackTrackers.get(r3).addMovement(r4);
    }

    public static void clear(@NonNull VelocityTracker r3) {
        r3.clear();
        removeFallbackForTracker(r3);
    }

    public static void computeCurrentVelocity(@NonNull VelocityTracker r3, int r4, float r5) {
        r3.computeCurrentVelocity(r4, r5);
        VelocityTrackerFallback r6 = getFallbackTrackerOrNull(r3);
        if (r6 == null) goto L6;
        r6.computeCurrentVelocity(r4, r5);
        return;
    }

    public static float getAxisVelocity(@NonNull VelocityTracker r3, int r4) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        if (r4 != 0) goto L10;
        return r3.getXVelocity();
    L10:
        if (r4 == 1) goto L12;
        VelocityTrackerFallback r5 = getFallbackTrackerOrNull(r3);
        if (r5 != null) goto L16;
        return 0.0f;
    L16:
        return r5.getAxisVelocity(r4);
    L12:
        return r3.getYVelocity();
    L5:
        return Api34Impl.getAxisVelocity(r3, r4);
    }

    @Nullable
    private static VelocityTrackerFallback getFallbackTrackerOrNull(VelocityTracker r3) {
        return sFallbackTrackers.get(r3);
    }

    @ReplaceWith(expression = "tracker.getXVelocity(pointerId)")
    @Deprecated
    public static float getXVelocity(VelocityTracker r3, int r4) {
        return r3.getXVelocity(r4);
    }

    @ReplaceWith(expression = "tracker.getYVelocity(pointerId)")
    @Deprecated
    public static float getYVelocity(VelocityTracker r3, int r4) {
        return r3.getYVelocity(r4);
    }

    public static boolean isAxisSupported(@NonNull VelocityTracker r3, int r4) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.isAxisSupported(r3, r4);
    L7:
        if (r4 == 26) goto L13;
        if (r4 == 0) goto L13;
        if (r4 == 1) goto L13;
        return false;
    L13:
        return true;
    }

    public static void recycle(@NonNull VelocityTracker r3) {
        r3.recycle();
        removeFallbackForTracker(r3);
    }

    private static void removeFallbackForTracker(VelocityTracker r3) {
        sFallbackTrackers.remove(r3);
    }

    public static void computeCurrentVelocity(@NonNull VelocityTracker r3, int r4) {
        computeCurrentVelocity(r3, r4, Float.MAX_VALUE);
    }

    public static float getAxisVelocity(@NonNull VelocityTracker r3, int r4, int r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        if (r4 != 0) goto L10;
        return r3.getXVelocity(r5);
    L10:
        if (r4 == 1) goto L12;
        return 0.0f;
    L12:
        return r3.getYVelocity(r5);
    L5:
        return Api34Impl.getAxisVelocity(r3, r4, r5);
    }
}
