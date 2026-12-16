package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ViewUtils {

    @ChecksSdkIntAtLeast(api = 27)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    static final boolean SDK_LEVEL_SUPPORTS_AUTOSIZE = false;
    private static final String TAG = "ViewUtils";
    private static Method sComputeFitSystemWindowsMethod;
    private static boolean sInitComputeFitSystemWindowsMethod;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static void computeFitSystemWindows(@NonNull View r3, @NonNull Rect r4, @NonNull Rect r5) {
            Insets r6 = r3.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(r4)).build(), r5).getSystemWindowInsets();
            r4.set(r6.left, r6.top, r6.right, r6.bottom);
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 27) goto L5;
        boolean r3 = true;
    L6:
        SDK_LEVEL_SUPPORTS_AUTOSIZE = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private ViewUtils() {
    }

    public static void computeFitSystemWindows(@NonNull View r5, @NonNull Rect r6, @NonNull Rect r7) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        Api29Impl.computeFitSystemWindows(r5, r6, r7);
        return;
    L7:
        if (sInitComputeFitSystemWindowsMethod == true) goto L14;
        sInitComputeFitSystemWindowsMethod = true;
        Method r3 = View.class.getDeclaredMethod("computeFitSystemWindows", new Class[]{Rect.class, Rect.class});     // Catch: NoSuchMethodException -> L13
        sComputeFitSystemWindowsMethod = r3;     // Catch: NoSuchMethodException -> L13
        if (r3.isAccessible() == true) goto L14;
        sComputeFitSystemWindowsMethod.setAccessible(true);     // Catch: NoSuchMethodException -> L13
    L13:
        Log.d(TAG, "Could not find method computeFitSystemWindows. Oh well.");
    L14:
        Method r4 = sComputeFitSystemWindowsMethod;
        if (r4 == null) goto L25;
        r4.invoke(r5, new Object[]{r6, r7});     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        Log.d(TAG, "Could not invoke computeFitSystemWindows", e);
        return;
    }

    public static boolean isLayoutRtl(View r3) {
        if (r3.getLayoutDirection() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void makeOptionalFitsSystemWindows(View r5) {
        Method r3 = r5.getClass().getMethod("makeOptionalFitsSystemWindows", null);     // Catch: IllegalAccessException -> L6 InvocationTargetException -> L8 NoSuchMethodException -> L14
        if (r3.isAccessible() == true) goto L10;
        r3.setAccessible(true);     // Catch: IllegalAccessException -> L6 InvocationTargetException -> L8 NoSuchMethodException -> L14
    L10:
        r3.invoke(r5, null);     // Catch: IllegalAccessException -> L6 InvocationTargetException -> L8 NoSuchMethodException -> L14
        return;
    L6:
        e = move-exception;
        Log.d(TAG, "Could not invoke makeOptionalFitsSystemWindows", e);
        return;
    L14:
        Log.d(TAG, "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        return;
    L8:
        e = move-exception;
        Log.d(TAG, "Could not invoke makeOptionalFitsSystemWindows", e);
    }
}
