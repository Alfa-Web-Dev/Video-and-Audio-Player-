package androidx.webkit;

import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import androidx.webkit.internal.TracingControllerImpl;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@AnyThread
public abstract class TracingController {

    private static class LAZY_HOLDER {
        static final TracingController INSTANCE = null;

        static {
            INSTANCE = new TracingControllerImpl();
        }

        private LAZY_HOLDER() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public TracingController() {
    }

    public static TracingController getInstance() {
        return LAZY_HOLDER.INSTANCE;
    }

    public abstract boolean isTracing();

    public abstract void start(TracingConfig r3);

    public abstract boolean stop(OutputStream r3, Executor r4);
}
