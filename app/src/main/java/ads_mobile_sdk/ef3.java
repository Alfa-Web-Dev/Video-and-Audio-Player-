package ads_mobile_sdk;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class ef3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f3681a;

    public ef3() {
        this.f3681a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        TaskCompletionSource r3 = this.f3681a;
        if (r3 == null) goto L11;
        r3.trySetException(e);
        return;
    }

    public ef3(TaskCompletionSource r3) {
        this.f3681a = r3;
    }
}
