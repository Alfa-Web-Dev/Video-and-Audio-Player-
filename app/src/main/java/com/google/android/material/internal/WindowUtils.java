package com.google.android.material.internal;

import ads_mobile_sdk.ah4;
import ads_mobile_sdk.oh4;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WindowUtils {
    private static final String TAG = "WindowUtils";

    private static class Api14Impl {
        private Api14Impl() {
        }

        @NonNull
        static Rect getCurrentWindowBounds(@NonNull WindowManager r3) {
            Display r4 = r3.getDefaultDisplay();
            Point r5 = getRealSizeForDisplay(r4);
            Rect r6 = new Rect();
            int r7 = r5.x;
            if (r7 == 0) goto L9;
            int r8 = r5.y;
            if (r8 == 0) goto L9;
            r6.right = r7;
            r6.bottom = r8;
            return r6;
        L9:
            r4.getRectSize(r6);
            return r6;
        }

        private static Point getRealSizeForDisplay(Display r4) {
            Point r3 = new Point();
            Method r5 = Display.class.getDeclaredMethod("getRealSize", new Class[]{Point.class});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7 NoSuchMethodException -> L9
            r5.setAccessible(true);     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7 NoSuchMethodException -> L9
            r5.invoke(r4, new Object[]{r3});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7 NoSuchMethodException -> L9
            return r3;
        L7:
            e = move-exception;
            Log.w(WindowUtils.access$000(), e);
        L14:
            return r3;
        L9:
            e = move-exception;
            Log.w(WindowUtils.access$000(), e);
        L5:
            e = move-exception;
            Log.w(WindowUtils.access$000(), e);
            goto L14
        }
    }

    @RequiresApi(api = 17)
    private static class Api17Impl {
        private Api17Impl() {
        }

        @NonNull
        static Rect getCurrentWindowBounds(@NonNull WindowManager r3) {
            Display r4 = r3.getDefaultDisplay();
            Point r5 = new Point();
            r4.getRealSize(r5);
            Rect r6 = new Rect();
            r6.right = r5.x;
            r6.bottom = r5.y;
            return r6;
        }
    }

    @RequiresApi(api = 30)
    private static class Api30Impl {
        private Api30Impl() {
        }

        @NonNull
        static Rect getCurrentWindowBounds(@NonNull WindowManager r3) {
            return ah4.a(oh4.a(r3));
        }
    }

    static {
    }

    private WindowUtils() {
    }

    static /* synthetic */ String access$000() {
        return TAG;
    }

    @NonNull
    public static Rect getCurrentWindowBounds(@NonNull Context r3) {
        WindowManager r4 = (WindowManager) r3.getSystemService("window");
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return Api30Impl.getCurrentWindowBounds(r4);
    L7:
        return Api17Impl.getCurrentWindowBounds(r4);
    }
}
