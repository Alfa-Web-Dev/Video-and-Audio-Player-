package ads_mobile_sdk;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class xv1 implements ki3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f18588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zy f18589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue f18590c;

    public xv1(Executor r3, zy r4) {
        this.f18590c = new PriorityQueue();
        this.f18588a = r3;
        this.f18589b = r4;
    }

    @Override // ads_mobile_sdk.ki3
    public final void a() {
        PriorityQueue r3 = this.f18590c;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f18590c.isEmpty() == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        PriorityQueue r4 = new PriorityQueue();     // Catch: Throwable -> L8
        this.f18589b.getClass();     // Catch: Throwable -> L8
        long r5 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L8
        ji3 r6 = (ji3) this.f18590c.peek();     // Catch: Throwable -> L8
    L11:
        if (r6 == null) goto L15;
        if (r6.f7827b > r5) goto L15;
        r4.add(r6);     // Catch: Throwable -> L8
        ji3 r7 = (ji3) this.f18590c.poll();     // Catch: Throwable -> L8
        r6 = (ji3) this.f18590c.peek();     // Catch: Throwable -> L8
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L8
        Iterator r8 = r4.iterator();
    L18:
        if (r8.hasNext() == false) goto L22;
        ji3 r9 = (ji3) r8.next();
        this.f18588a.execute(r9.f7826a);     // Catch: RuntimeException -> L25
        goto L18
    }

    @Override // ads_mobile_sdk.ki3
    public final void a(Runnable r3, long r4) {
        if (r4 > 0) goto L6;
        this.f18588a.execute(r3);
        return;
    L6:
        this.f18589b.getClass();
        ji3 r5 = new ji3(r3, SystemClock.elapsedRealtime() + r4);
        PriorityQueue r6 = this.f18590c;
        monitor-enter(r6);
        this.f18590c.add(r5);     // Catch: Throwable -> L11
        monitor-exit(r6);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
