package androidx.test.platform.view.inspector;

import android.os.Build;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.test.internal.platform.reflect.ReflectionException;
import androidx.test.internal.platform.reflect.ReflectiveField;
import androidx.test.internal.platform.reflect.ReflectiveMethod;
import androidx.test.internal.util.Checks;
import com.unity3d.services.core.fid.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WindowInspectorCompat {
    private static final ReflectiveMethod<Object> getWindowManagerGlobalReflectiveCall = null;
    private static final ReflectiveField<List<View>> windowViewsReflectiveField = null;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class ViewRetrievalException extends Exception {
        ViewRetrievalException(Throwable r3) {
            super("failed to retrieve window views", r3);
        }
    }

    static {
        getWindowManagerGlobalReflectiveCall = new ReflectiveMethod("android.view.WindowManagerGlobal", Constants.GET_INSTANCE, new Class[0]);
        windowViewsReflectiveField = new ReflectiveField("android.view.WindowManagerGlobal", "mViews");
    }

    private WindowInspectorCompat() {
    }

    public static List<View> getGlobalWindowViews() throws ViewRetrievalException {
        Checks.checkMainThread();
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return getViews(getWindowManager());
    L8:
        e = move-exception;
        throw new ViewRetrievalException(e.getCause());
    L5:
        return a.a();
    }

    private static List<View> getViews(Object r3) throws ReflectionException {
        return new ArrayList(windowViewsReflectiveField.get(r3));
    }

    private static Object getWindowManager() throws ReflectionException {
        return getWindowManagerGlobalReflectiveCall.invokeStatic(new Object[0]);
    }
}
