package androidx.test.internal.runner.intent;

import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.runner.intent.IntentCallback;
import androidx.test.runner.intent.IntentMonitor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class IntentMonitorImpl implements IntentMonitor {
    private static final String TAG = "IntentMonitorImpl";
    private final List<WeakReference<IntentCallback>> callbacks;

    public IntentMonitorImpl() {
        this.callbacks = new ArrayList();
    }

    @Override // androidx.test.runner.intent.IntentMonitor
    public void addIntentCallback(@NonNull IntentCallback r5) {
        if (r5 == null) goto L22;
        List<WeakReference<IntentCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<IntentCallback>> r4 = this.callbacks.iterator();     // Catch: Throwable -> L11
        boolean r6 = true;
    L7:
        if (r4.hasNext() == false) goto L15;
        IntentCallback r7 = r4.next().get();     // Catch: Throwable -> L11
        if (r7 == null) goto L10;
        if (r7 != r5) goto L7;
        r6 = false;
        goto L7
    L10:
        r4.remove();     // Catch: Throwable -> L11
        goto L7
    L15:
        if (r6 == false) goto L17;
        this.callbacks.add(new WeakReference(r5));     // Catch: Throwable -> L11
    L17:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L22:
        throw new NullPointerException("callback cannot be null!");
    }

    @Override // androidx.test.runner.intent.IntentMonitor
    public void removeIntentCallback(@NonNull IntentCallback r4) {
        if (r4 == null) goto L20;
        List<WeakReference<IntentCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<IntentCallback>> r5 = this.callbacks.iterator();     // Catch: Throwable -> L11
    L7:
        if (r5.hasNext() == false) goto L15;
        IntentCallback r6 = r5.next().get();     // Catch: Throwable -> L11
        if (r6 == null) goto L10;
        if (r6 != r4) goto L7;
        r5.remove();     // Catch: Throwable -> L11
        goto L7
    L10:
        r5.remove();     // Catch: Throwable -> L11
        goto L7
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L20:
        throw new NullPointerException("callback cannot be null!");
    }

    public void signalIntent(Intent r7) {
        List<WeakReference<IntentCallback>> r3 = this.callbacks;
        monitor-enter(r3);
        Iterator<WeakReference<IntentCallback>> r4 = this.callbacks.iterator();     // Catch: Throwable -> L11
    L6:
        if (r4.hasNext() == false) goto L17;
        IntentCallback r5 = r4.next().get();     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        r5.onIntentSent(new Intent(r7));     // Catch: Throwable -> L11 RuntimeException -> L15
    L15:
        e = move-exception;
        Log.e(TAG, String.format("Callback threw exception! (callback: %s intent: %s)", new Object[]{r5, r7}), e);     // Catch: Throwable -> L11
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
