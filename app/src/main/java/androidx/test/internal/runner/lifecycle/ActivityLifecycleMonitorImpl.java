package androidx.test.internal.runner.lifecycle;

import android.app.Activity;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import androidx.test.runner.lifecycle.ActivityLifecycleCallback;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitor;
import androidx.test.runner.lifecycle.Stage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ActivityLifecycleMonitorImpl implements ActivityLifecycleMonitor {
    private static final String TAG = "LifecycleMonitor";
    private List<ActivityStatus> activityStatuses;
    private final List<WeakReference<ActivityLifecycleCallback>> callbacks;
    private final boolean declawThreadCheck;

    private static class ActivityStatus {
        private final WeakReference<Activity> activityRef;
        private Stage lifecycleStage;

        ActivityStatus(Activity r3, Stage r4) {
            this.activityRef = new WeakReference((Activity) Checks.checkNotNull(r3));
            this.lifecycleStage = (Stage) Checks.checkNotNull(r4);
        }

        static /* synthetic */ WeakReference access$000(ActivityStatus r3) {
            return r3.activityRef;
        }

        static /* synthetic */ Stage access$100(ActivityStatus r3) {
            return r3.lifecycleStage;
        }

        static /* synthetic */ Stage access$102(ActivityStatus r3, Stage r4) {
            r3.lifecycleStage = r4;
            return r4;
        }
    }

    public ActivityLifecycleMonitorImpl() {
        this(false);
    }

    private void checkMainThread() {
        if (this.declawThreadCheck == false) goto L6;
        return;
    L6:
        if (Thread.currentThread().equals(Looper.getMainLooper().getThread()) == false) goto L9;
        return;
    L9:
        throw new IllegalStateException("Querying activity state off main thread is not allowed.");
    }

    @Override // androidx.test.runner.lifecycle.ActivityLifecycleMonitor
    public void addLifecycleCallback(ActivityLifecycleCallback r5) {
        Checks.checkNotNull(r5);
        List<WeakReference<ActivityLifecycleCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<ActivityLifecycleCallback>> r4 = this.callbacks.iterator();     // Catch: Throwable -> L10
        boolean r6 = true;
    L6:
        if (r4.hasNext() == false) goto L14;
        ActivityLifecycleCallback r7 = r4.next().get();     // Catch: Throwable -> L10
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

    @Override // androidx.test.runner.lifecycle.ActivityLifecycleMonitor
    public Collection<Activity> getActivitiesInStage(Stage r5) {
        checkMainThread();
        Checks.checkNotNull(r5);
        ArrayList r3 = new ArrayList();
        Iterator<ActivityStatus> r4 = this.activityStatuses.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        ActivityStatus r6 = r4.next();
        Activity r7 = (Activity) ActivityStatus.access$000(r6).get();
        if (r7 == null) goto L7;
        if (r5 != ActivityStatus.access$100(r6)) goto L4;
        r3.add(r7);
        goto L4
    L7:
        r4.remove();
        goto L4
    L11:
        return r3;
    }

    @Override // androidx.test.runner.lifecycle.ActivityLifecycleMonitor
    public Stage getLifecycleStageOf(Activity r4) {
        checkMainThread();
        Checks.checkNotNull(r4);
        Iterator<ActivityStatus> r3 = this.activityStatuses.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        ActivityStatus r5 = r3.next();
        Activity r6 = (Activity) ActivityStatus.access$000(r5).get();
        if (r6 == null) goto L7;
        if (r4 != r6) goto L4;
        return ActivityStatus.access$100(r5);
    L7:
        r3.remove();
        goto L4
    L12:
        throw new IllegalArgumentException("Unknown activity: " + r4);
    }

    @Override // androidx.test.runner.lifecycle.ActivityLifecycleMonitor
    public void removeLifecycleCallback(ActivityLifecycleCallback r4) {
        Checks.checkNotNull(r4);
        List<WeakReference<ActivityLifecycleCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<ActivityLifecycleCallback>> r5 = this.callbacks.iterator();     // Catch: Throwable -> L10
    L6:
        if (r5.hasNext() == false) goto L14;
        ActivityLifecycleCallback r6 = r5.next().get();     // Catch: Throwable -> L10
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

    public void signalLifecycleChange(Stage r7, Activity r8) {
        Log.d(TAG, "Lifecycle status change: " + r8 + " in: " + r7);
        Iterator<ActivityStatus> r3 = this.activityStatuses.iterator();
        boolean r4 = true;
    L4:
        if (r3.hasNext() == false) goto L10;
        ActivityStatus r5 = r3.next();
        Activity r6 = (Activity) ActivityStatus.access$000(r5).get();
        if (r6 == null) goto L7;
        if (r8 != r6) goto L4;
        ActivityStatus.access$102(r5, r7);
        r4 = false;
        goto L4
    L7:
        r3.remove();
        goto L4
    L10:
        if (r4 == false) goto L12;
        this.activityStatuses.add(new ActivityStatus(r8, r7));
    L12:
        List<WeakReference<ActivityLifecycleCallback>> r9 = this.callbacks;
        monitor-enter(r9);
        Iterator<WeakReference<ActivityLifecycleCallback>> r10 = this.callbacks.iterator();     // Catch: Throwable -> L21
    L16:
        if (r10.hasNext() == false) goto L27;
        ActivityLifecycleCallback r11 = r10.next().get();     // Catch: Throwable -> L21
        if (r11 == null) goto L19;
        r11.onActivityLifecycleChanged(r8, r7);     // Catch: Throwable -> L21 RuntimeException -> L25
    L25:
        e = move-exception;
        Log.e(TAG, String.format("Callback threw exception! (callback: %s activity: %s stage: %s)", new Object[]{r11, r8, r7}), e);     // Catch: Throwable -> L21
        goto L16
    L19:
        r10.remove();     // Catch: Throwable -> L21
        goto L16
    L27:
        monitor-exit(r9);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public ActivityLifecycleMonitorImpl(boolean r3) {
        this.callbacks = new ArrayList();
        this.activityStatuses = new ArrayList();
        this.declawThreadCheck = r3;
    }
}
