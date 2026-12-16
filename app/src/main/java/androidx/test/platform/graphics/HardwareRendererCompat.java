package androidx.test.platform.graphics;

import android.os.Build;
import android.util.Log;
import androidx.test.internal.platform.reflect.ReflectionException;
import androidx.test.internal.platform.reflect.ReflectiveMethod;

/* JADX INFO: loaded from: classes2.dex */
public class HardwareRendererCompat {
    private static final String TAG = "HardwareRendererCompat";
    private static final ReflectiveMethod<Boolean> isDrawingEnabledReflectiveCall = null;
    private static final ReflectiveMethod<Void> setDrawingEnabledReflectiveCall = null;

    static {
        isDrawingEnabledReflectiveCall = new ReflectiveMethod("android.graphics.HardwareRenderer", "isDrawingEnabled", new Class[0]);
        setDrawingEnabledReflectiveCall = new ReflectiveMethod("android.graphics.HardwareRenderer", "setDrawingEnabled", new Class[]{Boolean.TYPE});
    }

    private HardwareRendererCompat() {
    }

    public static boolean isDrawingEnabled() {
        if (Build.VERSION.SDK_INT >= 30) goto L9;
        return true;
    L9:
        return isDrawingEnabledReflectiveCall.invokeStatic(new Object[0]).booleanValue();
    L7:
        Log.d(TAG, "Failed to reflectively call HardwareRenderer#isDrawingEnabled. It probably doesn't exist on this platform. Returning true.");
        return true;
    }

    public static void setDrawingEnabled(boolean r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L9;
        return;
    L9:
        setDrawingEnabledReflectiveCall.invokeStatic(new Object[]{Boolean.valueOf(r3)});     // Catch: ReflectionException -> L7
        return;
    L7:
        Log.i(TAG, "Failed to reflectively call HardwareRenderer#setDrawingEnabled.  It probably doesn't exist on this platform. Ignoring.");
    }
}
