package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class CanvasUtils {
    private static Method sInorderBarrierMethod;
    private static boolean sOrderMethodsFetched;
    private static Method sReorderBarrierMethod;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static void disableZ(Canvas r3) {
            r3.disableZ();
        }

        @DoNotInline
        static void enableZ(Canvas r3) {
            r3.enableZ();
        }
    }

    private CanvasUtils() {
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static void enableZ(@NonNull Canvas r4, boolean r5) {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 29) goto L10;
        if (r5 == false) goto L7;
        Api29Impl.enableZ(r4);
        return;
    L7:
        Api29Impl.disableZ(r4);
        return;
    L10:
        if (r3 == 28) goto L30;
        if (sOrderMethodsFetched == false) goto L33;
    L16:
        if (r5 == true) goto L35;
    L20:
        if (r5 == true) goto L28;
        Method r6 = sInorderBarrierMethod;     // Catch: InvocationTargetException -> L25 IllegalAccessException -> L32
        if (r6 == null) goto L37;
        r6.invoke(r4, null);     // Catch: InvocationTargetException -> L25 IllegalAccessException -> L32
    L25:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    L39:
        return;
    L38:
        return;
    L37:
        return;
    L28:
        return;
    L35:
        Method r7 = sReorderBarrierMethod;     // Catch: InvocationTargetException -> L25 IllegalAccessException -> L32
        if (r7 == null) goto L20;
        r7.invoke(r4, null);     // Catch: InvocationTargetException -> L25 IllegalAccessException -> L32
        goto L20
    L33:
        Method r8 = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);     // Catch: NoSuchMethodException -> L31
        sReorderBarrierMethod = r8;     // Catch: NoSuchMethodException -> L31
        r8.setAccessible(true);     // Catch: NoSuchMethodException -> L31
        Method r9 = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);     // Catch: NoSuchMethodException -> L31
        sInorderBarrierMethod = r9;     // Catch: NoSuchMethodException -> L31
        r9.setAccessible(true);     // Catch: NoSuchMethodException -> L31
    L15:
        sOrderMethodsFetched = true;
        goto L16
    L30:
        throw new IllegalStateException("This method doesn't work on Pie!");
    }
}
