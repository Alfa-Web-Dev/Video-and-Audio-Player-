package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class ViewGroupUtils {
    private static Method sGetChildDrawingOrderMethod = null;
    private static boolean sGetChildDrawingOrderMethodFetched = false;
    private static boolean sTryHiddenSuppressLayout = true;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static int getChildDrawingOrder(ViewGroup r3, int r4) {
            return r3.getChildDrawingOrder(r4);
        }

        @DoNotInline
        static void suppressLayout(ViewGroup r3, boolean r4) {
            r3.suppressLayout(r4);
        }
    }

    static {
    }

    private ViewGroupUtils() {
    }

    static int getChildDrawingOrder(@NonNull ViewGroup r4, int r5) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return Api29Impl.getChildDrawingOrder(r4, r5);
    L7:
        if (sGetChildDrawingOrderMethodFetched == false) goto L20;
    L11:
        Method r3 = sGetChildDrawingOrderMethod;
        if (r3 != null) goto L18;
    L15:
        return r5;
    L18:
        return ((Integer) r3.invoke(r4, new Object[]{Integer.valueOf(r4.getChildCount()), Integer.valueOf(r5)})).intValue();
    L20:
        Class r6 = Integer.TYPE;     // Catch: NoSuchMethodException -> L16
        Method r7 = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", new Class[]{r6, r6});     // Catch: NoSuchMethodException -> L16
        sGetChildDrawingOrderMethod = r7;     // Catch: NoSuchMethodException -> L16
        r7.setAccessible(true);     // Catch: NoSuchMethodException -> L16
    L10:
        sGetChildDrawingOrderMethodFetched = true;
        goto L11
    }

    @SuppressLint({"NewApi"})
    private static void hiddenSuppressLayout(@NonNull ViewGroup r3, boolean r4) {
        if (sTryHiddenSuppressLayout == false) goto L10;
        Api29Impl.suppressLayout(r3, r4);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        sTryHiddenSuppressLayout = false;
        return;
    }

    static void suppressLayout(@NonNull ViewGroup r3, boolean r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Api29Impl.suppressLayout(r3, r4);
        return;
    L6:
        hiddenSuppressLayout(r3, r4);
    }
}
