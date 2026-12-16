package androidx.emoji2.text;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.browser.customtabs.f;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class ConcurrencyHelpers {
    private static final int FONT_LOAD_TIMEOUT_SECONDS = 15;

    @RequiresApi(28)
    static class Handler28Impl {
        private Handler28Impl() {
        }

        @DoNotInline
        public static Handler createAsync(Looper r3) {
            return b.a(r3);
        }
    }

    private ConcurrencyHelpers() {
    }

    public static /* synthetic */ Thread a(String r3, Runnable r4) {
        Thread r5 = new Thread(r4, r3);
        r5.setPriority(10);
        return r5;
    }

    @NonNull
    @Deprecated
    static Executor convertHandlerToExecutor(@NonNull Handler r3) {
        Objects.requireNonNull(r3);
        return new f(r3);
    }

    static ThreadPoolExecutor createBackgroundPriorityExecutor(@NonNull final String r8) {
        ThreadFactory r7 = new a(r8);
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), r7);
        r3.allowCoreThreadTimeOut(true);
        return r3;
    }

    static Handler mainHandlerAsync() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Handler28Impl.createAsync(Looper.getMainLooper());
    L7:
        return new Handler(Looper.getMainLooper());
    }
}
