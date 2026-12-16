package androidx.test.internal.runner.lifecycle;

import android.app.Application;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import androidx.test.runner.lifecycle.ApplicationLifecycleCallback;
import androidx.test.runner.lifecycle.ApplicationLifecycleMonitor;
import androidx.test.runner.lifecycle.ApplicationStage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ApplicationLifecycleMonitorImpl implements ApplicationLifecycleMonitor {
    private static final String TAG = "ApplicationLifecycleMonitorImpl";
    private final List<WeakReference<ApplicationLifecycleCallback>> callbacks;

    public ApplicationLifecycleMonitorImpl() {
        this.callbacks = new ArrayList();
    }

    @Override // androidx.test.runner.lifecycle.ApplicationLifecycleMonitor
    public void addLifecycleCallback(ApplicationLifecycleCallback r5) {
        Checks.checkNotNull(r5);
        List<WeakReference<ApplicationLifecycleCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<ApplicationLifecycleCallback>> r4 = this.callbacks.iterator();     // Catch: Throwable -> L10
        boolean r6 = true;
    L6:
        if (r4.hasNext() == false) goto L14;
        ApplicationLifecycleCallback r7 = r4.next().get();     // Catch: Throwable -> L10
        if (r7 == null) goto L9;
        if (r7 != r5) goto L6;
        r6 = false;
        goto L6
    L9:
        r4.remove();     // Catch: Throwable -> L10
        goto L6
    L14:
        if (r6 == false) goto L16;
        this.callbacks.add(new WeakReference(r5));     // Catch: Throwable -> L10
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // androidx.test.runner.lifecycle.ApplicationLifecycleMonitor
    public void removeLifecycleCallback(ApplicationLifecycleCallback r4) {
        Checks.checkNotNull(r4);
        List<WeakReference<ApplicationLifecycleCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<ApplicationLifecycleCallback>> r5 = this.callbacks.iterator();     // Catch: Throwable -> L10
    L6:
        if (r5.hasNext() == false) goto L14;
        ApplicationLifecycleCallback r6 = r5.next().get();     // Catch: Throwable -> L10
        if (r6 == null) goto L9;
        if (r6 != r4) goto L6;
        r5.remove();     // Catch: Throwable -> L10
        goto L6
    L9:
        r5.remove();     // Catch: Throwable -> L10
        goto L6
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void signalLifecycleChange(Application r7, ApplicationStage r8) {
        List<WeakReference<ApplicationLifecycleCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<ApplicationLifecycleCallback>> r4 = this.callbacks.iterator();     // Catch: Throwable -> L11
    L6:
        if (r4.hasNext() == false) goto L17;
        ApplicationLifecycleCallback r5 = r4.next().get();     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        r5.onApplicationLifecycleChanged(r7, r8);     // Catch: Throwable -> L11 RuntimeException -> L15
    L15:
        e = move-exception;
        Log.e(TAG, String.format("Callback threw exception! (callback: %s stage: %s)", new Object[]{r5, r8}), e);     // Catch: Throwable -> L11
        goto L6
    L9:
        r4.remove();     // Catch: Throwable -> L11
        goto L6
    L17:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
