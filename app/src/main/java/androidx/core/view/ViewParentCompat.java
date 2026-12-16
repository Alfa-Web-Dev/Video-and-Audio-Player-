package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class ViewParentCompat {
    private static final String TAG = "ViewParentCompat";
    private static int[] sTempNestedScrollConsumed;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean onNestedFling(ViewParent r3, View r4, float r5, float r6, boolean r7) {
            return r3.onNestedFling(r4, r5, r6, r7);
        }

        static boolean onNestedPreFling(ViewParent r3, View r4, float r5, float r6) {
            return r3.onNestedPreFling(r4, r5, r6);
        }

        static void onNestedPreScroll(ViewParent r3, View r4, int r5, int r6, int[] r7) {
            r3.onNestedPreScroll(r4, r5, r6, r7);
        }

        static void onNestedScroll(ViewParent r3, View r4, int r5, int r6, int r7, int r8) {
            r3.onNestedScroll(r4, r5, r6, r7, r8);
        }

        static void onNestedScrollAccepted(ViewParent r3, View r4, View r5, int r6) {
            r3.onNestedScrollAccepted(r4, r5, r6);
        }

        static boolean onStartNestedScroll(ViewParent r3, View r4, View r5, int r6) {
            return r3.onStartNestedScroll(r4, r5, r6);
        }

        static void onStopNestedScroll(ViewParent r3, View r4) {
            r3.onStopNestedScroll(r4);
        }
    }

    private ViewParentCompat() {
    }

    private static int[] getTempNestedScrollConsumed() {
        int[] r3 = sTempNestedScrollConsumed;
        if (r3 != null) goto L5;
        sTempNestedScrollConsumed = new int[2];
    L7:
        return sTempNestedScrollConsumed;
    L5:
        r3[0] = 0;
        r3[1] = 0;
        goto L7
    }

    @ReplaceWith(expression = "parent.notifySubtreeAccessibilityStateChanged(child, source, changeType)")
    @Deprecated
    public static void notifySubtreeAccessibilityStateChanged(@NonNull ViewParent r3, @NonNull View r4, @NonNull View r5, int r6) {
        r3.notifySubtreeAccessibilityStateChanged(r4, r5, r6);
    }

    public static boolean onNestedFling(@NonNull ViewParent r3, @NonNull View r4, float r5, float r6, boolean r7) {
        return Api21Impl.onNestedFling(r3, r4, r5, r6, r7);
    L4:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onNestedFling", e);
        return false;
    }

    public static boolean onNestedPreFling(@NonNull ViewParent r3, @NonNull View r4, float r5, float r6) {
        return Api21Impl.onNestedPreFling(r3, r4, r5, r6);
    L4:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onNestedPreFling", e);
        return false;
    }

    public static void onNestedPreScroll(@NonNull ViewParent r6, @NonNull View r7, int r8, int r9, @NonNull int[] r10) {
        onNestedPreScroll(r6, r7, r8, r9, r10, 0);
    }

    public static void onNestedScroll(@NonNull ViewParent r8, @NonNull View r9, int r10, int r11, int r12, int r13) {
        onNestedScroll(r8, r9, r10, r11, r12, r13, 0, getTempNestedScrollConsumed());
    }

    public static void onNestedScrollAccepted(@NonNull ViewParent r3, @NonNull View r4, @NonNull View r5, int r6) {
        onNestedScrollAccepted(r3, r4, r5, r6, 0);
    }

    public static boolean onStartNestedScroll(@NonNull ViewParent r3, @NonNull View r4, @NonNull View r5, int r6) {
        return onStartNestedScroll(r3, r4, r5, r6, 0);
    }

    public static void onStopNestedScroll(@NonNull ViewParent r3, @NonNull View r4) {
        onStopNestedScroll(r3, r4, 0);
    }

    @ReplaceWith(expression = "parent.requestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean requestSendAccessibilityEvent(ViewParent r3, View r4, AccessibilityEvent r5) {
        return r3.requestSendAccessibilityEvent(r4, r5);
    }

    public static void onNestedPreScroll(@NonNull ViewParent r3, @NonNull View r4, int r5, int r6, @NonNull int[] r7, int r8) {
        if ((r3 instanceof NestedScrollingParent2) == false) goto L6;
        ((NestedScrollingParent2) r3).onNestedPreScroll(r4, r5, r6, r7, r8);
        return;
    L6:
        if (r8 != 0) goto L14;
        Api21Impl.onNestedPreScroll(r3, r4, r5, r6, r7);     // Catch: AbstractMethodError -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onNestedPreScroll", e);
        return;
    }

    public static void onNestedScrollAccepted(@NonNull ViewParent r3, @NonNull View r4, @NonNull View r5, int r6, int r7) {
        if ((r3 instanceof NestedScrollingParent2) == false) goto L6;
        ((NestedScrollingParent2) r3).onNestedScrollAccepted(r4, r5, r6, r7);
        return;
    L6:
        if (r7 != 0) goto L14;
        Api21Impl.onNestedScrollAccepted(r3, r4, r5, r6);     // Catch: AbstractMethodError -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onNestedScrollAccepted", e);
        return;
    }

    public static boolean onStartNestedScroll(@NonNull ViewParent r3, @NonNull View r4, @NonNull View r5, int r6, int r7) {
        if ((r3 instanceof NestedScrollingParent2) == true) goto L5;
        if (r7 != 0) goto L15;
        return Api21Impl.onStartNestedScroll(r3, r4, r5, r6);
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onStartNestedScroll", e);
        return false;
    L15:
        return false;
    L5:
        return ((NestedScrollingParent2) r3).onStartNestedScroll(r4, r5, r6, r7);
    }

    public static void onStopNestedScroll(@NonNull ViewParent r3, @NonNull View r4, int r5) {
        if ((r3 instanceof NestedScrollingParent2) == false) goto L6;
        ((NestedScrollingParent2) r3).onStopNestedScroll(r4, r5);
        return;
    L6:
        if (r5 != 0) goto L14;
        Api21Impl.onStopNestedScroll(r3, r4);     // Catch: AbstractMethodError -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onStopNestedScroll", e);
        return;
    }

    public static void onNestedScroll(@NonNull ViewParent r8, @NonNull View r9, int r10, int r11, int r12, int r13, int r14) {
        onNestedScroll(r8, r9, r10, r11, r12, r13, r14, getTempNestedScrollConsumed());
    }

    public static void onNestedScroll(@NonNull ViewParent r3, @NonNull View r4, int r5, int r6, int r7, int r8, int r9, @NonNull int[] r10) {
        if ((r3 instanceof NestedScrollingParent3) == false) goto L6;
        ((NestedScrollingParent3) r3).onNestedScroll(r4, r5, r6, r7, r8, r9, r10);
        return;
    L6:
        r10[0] = r10[0] + r7;
        r10[1] = r10[1] + r8;
        if ((r3 instanceof NestedScrollingParent2) == false) goto L10;
        ((NestedScrollingParent2) r3).onNestedScroll(r4, r5, r6, r7, r8, r9);
        return;
    L10:
        if (r9 == 0) goto L17;
        return;
    L17:
        Api21Impl.onNestedScroll(r3, r4, r5, r6, r7, r8);     // Catch: AbstractMethodError -> L14
        return;
    L14:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onNestedScroll", e);
    }
}
