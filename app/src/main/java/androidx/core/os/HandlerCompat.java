package androidx.core.os;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerCompat {
    private static final String TAG = "HandlerCompat";

    @RequiresApi(28)
    private static class Api28Impl {
        private Api28Impl() {
        }

        public static Handler createAsync(Looper r3) {
            return Handler.createAsync(r3);
        }

        public static boolean postDelayed(Handler r3, Runnable r4, Object r5, long r6) {
            return r3.postDelayed(r4, r5, r6);
        }

        public static Handler createAsync(Looper r3, Handler.Callback r4) {
            return Handler.createAsync(r3, r4);
        }
    }

    @RequiresApi(29)
    private static class Api29Impl {
        private Api29Impl() {
        }

        public static boolean hasCallbacks(Handler r3, Runnable r4) {
            return r3.hasCallbacks(r4);
        }
    }

    private HandlerCompat() {
    }

    @NonNull
    public static Handler createAsync(@NonNull Looper r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r4, null, Boolean.TRUE});
    L12:
        e = e;
    L25:
        Log.w(TAG, "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
        return new Handler(r4);
    L10:
        e = e;
    L8:
        e = e;
    L14:
        e = move-exception;
        Throwable r5 = e.getCause();
        if ((r5 instanceof RuntimeException) == true) goto L24;
        if ((r5 instanceof Error) == false) goto L22;
        throw ((Error) r5);
    L22:
        throw new RuntimeException(r5);
    L24:
        throw ((RuntimeException) r5);
    L5:
        return Api28Impl.createAsync(r4);
    }

    public static boolean hasCallbacks(@NonNull Handler r3, @NonNull Runnable r4) {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return ((Boolean) Handler.class.getMethod("hasCallbacks", new Class[]{Runnable.class}).invoke(r3, new Object[]{r4})).booleanValue();
    L12:
        e = e;
    L14:
        throw new UnsupportedOperationException("Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception.", e);
    L10:
        e = e;
    L8:
        e = e;
    L15:
        e = move-exception;
        Throwable r5 = e.getCause();
        if ((r5 instanceof RuntimeException) == true) goto L25;
        if ((r5 instanceof Error) == false) goto L23;
        throw ((Error) r5);
    L23:
        throw new RuntimeException(r5);
    L25:
        throw ((RuntimeException) r5);
    L5:
        return Api29Impl.hasCallbacks(r3, r4);
    }

    public static boolean postDelayed(@NonNull Handler r3, @NonNull Runnable r4, @Nullable Object r5, long r6) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        Message r7 = Message.obtain(r3, r4);
        r7.obj = r5;
        return r3.sendMessageDelayed(r7, r6);
    L5:
        return Api28Impl.postDelayed(r3, r4, r5, r6);
    }

    @NonNull
    public static Handler createAsync(@NonNull Looper r4, @NonNull Handler.Callback r5) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r4, r5, Boolean.TRUE});
    L12:
        e = e;
    L25:
        Log.w(TAG, "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
        return new Handler(r4, r5);
    L10:
        e = e;
    L8:
        e = e;
    L14:
        e = move-exception;
        Throwable r6 = e.getCause();
        if ((r6 instanceof RuntimeException) == true) goto L24;
        if ((r6 instanceof Error) == false) goto L22;
        throw ((Error) r6);
    L22:
        throw new RuntimeException(r6);
    L24:
        throw ((RuntimeException) r6);
    L5:
        return Api28Impl.createAsync(r4, r5);
    }
}
