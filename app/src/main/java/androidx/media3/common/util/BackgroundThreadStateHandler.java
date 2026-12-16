package androidx.media3.common.util;

import android.os.Looper;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BackgroundThreadStateHandler<T> {
    private final HandlerWrapper backgroundHandler;
    private T backgroundState;
    private final HandlerWrapper foregroundHandler;
    private T foregroundState;
    private final StateChangeListener<T> onStateChanged;
    private int pendingOperations;

    public interface StateChangeListener<T> {
        void onStateChanged(T r3, T r4);
    }

    public BackgroundThreadStateHandler(T r3, Looper r4, Looper r5, Clock r6, StateChangeListener<T> r7) {
        this.backgroundHandler = r6.createHandler(r4, null);
        this.foregroundHandler = r6.createHandler(r5, null);
        this.foregroundState = r3;
        this.backgroundState = r3;
        this.onStateChanged = r7;
    }

    public static /* synthetic */ void a(final BackgroundThreadStateHandler r3, Function r4) {
        final T r5 = (T) r4.apply(r3.backgroundState);
        r3.backgroundState = r5;
        r3.runInForeground(new c(r3, r5));
    }

    public static /* synthetic */ void b(BackgroundThreadStateHandler r3, Object r4) {
        if (r3.pendingOperations != 0) goto L6;
        r3.updateStateInForeground(r4);
        return;
    }

    public static /* synthetic */ void c(BackgroundThreadStateHandler r3, Object r4) {
        int r5 = r3.pendingOperations - 1;
        r3.pendingOperations = r5;
        if (r5 != 0) goto L6;
        r3.updateStateInForeground(r4);
        return;
    }

    private void runInForeground(Runnable r3) {
        if (this.foregroundHandler.getLooper().getThread().isAlive() == true) goto L5;
        return;
    L5:
        this.foregroundHandler.post(r3);
    }

    private void updateStateInForeground(T r3) {
        T r4 = this.foregroundState;
        this.foregroundState = r3;
        if (r4.equals(r3) == true) goto L6;
        this.onStateChanged.onStateChanged(r4, r3);
        return;
    }

    public T get() {
        Looper r3 = Looper.myLooper();
        if (r3 != this.foregroundHandler.getLooper()) goto L7;
        return this.foregroundState;
    L7:
        if (r3 != this.backgroundHandler.getLooper()) goto L9;
        boolean r4 = true;
    L10:
        Preconditions.z(r4);
        return this.backgroundState;
    L9:
        r4 = false;
        goto L10
    }

    public void runInBackground(Runnable r3) {
        if (this.backgroundHandler.getLooper().getThread().isAlive() == true) goto L5;
        return;
    L5:
        this.backgroundHandler.post(r3);
    }

    public void setStateInBackground(final T r3) {
        this.backgroundState = r3;
        runInForeground(new b(this, r3));
    }

    public void updateStateAsync(Function<T, T> r4, final Function<T, T> r5) {
        if (Looper.myLooper() != this.foregroundHandler.getLooper()) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        this.pendingOperations++;
        runInBackground(new a(this, r5));
        updateStateInForeground(r4.apply(this.foregroundState));
        return;
    L5:
        r3 = false;
        goto L6
    }
}
