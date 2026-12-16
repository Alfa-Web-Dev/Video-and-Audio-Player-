package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class ViewGroupCompat {
    public static final int LAYOUT_MODE_CLIP_BOUNDS = 0;
    public static final int LAYOUT_MODE_OPTICAL_BOUNDS = 1;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static int getNestedScrollAxes(ViewGroup r3) {
            return r3.getNestedScrollAxes();
        }

        static boolean isTransitionGroup(ViewGroup r3) {
            return r3.isTransitionGroup();
        }

        static void setTransitionGroup(ViewGroup r3, boolean r4) {
            r3.setTransitionGroup(r4);
        }
    }

    private ViewGroupCompat() {
    }

    @ReplaceWith(expression = "group.getLayoutMode()")
    @Deprecated
    public static int getLayoutMode(@NonNull ViewGroup r3) {
        return r3.getLayoutMode();
    }

    public static int getNestedScrollAxes(@NonNull ViewGroup r3) {
        return Api21Impl.getNestedScrollAxes(r3);
    }

    public static boolean isTransitionGroup(@NonNull ViewGroup r3) {
        return Api21Impl.isTransitionGroup(r3);
    }

    @ReplaceWith(expression = "group.onRequestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean onRequestSendAccessibilityEvent(ViewGroup r3, View r4, AccessibilityEvent r5) {
        return r3.onRequestSendAccessibilityEvent(r4, r5);
    }

    @ReplaceWith(expression = "group.setLayoutMode(mode)")
    @Deprecated
    public static void setLayoutMode(@NonNull ViewGroup r3, int r4) {
        r3.setLayoutMode(r4);
    }

    @ReplaceWith(expression = "group.setMotionEventSplittingEnabled(split)")
    @Deprecated
    public static void setMotionEventSplittingEnabled(ViewGroup r3, boolean r4) {
        r3.setMotionEventSplittingEnabled(r4);
    }

    public static void setTransitionGroup(@NonNull ViewGroup r3, boolean r4) {
        Api21Impl.setTransitionGroup(r3, r4);
    }
}
