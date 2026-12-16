package ads_mobile_sdk;

import java.util.ArrayDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class xg2 implements ug2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f18321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f18322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wg2 f18323c;

    public xg2() {
        this.f18322b = new ArrayDeque();
        this.f18323c = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.f18321a = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, r7);
    }

    public final void a() {
        wg2 r3 = (wg2) this.f18322b.poll();
        this.f18323c = r3;
        if (r3 == null) goto L6;
        r3.a(this.f18321a);
        return;
    }

    public final void a(wg2 r3) {
        r3.f17676a = this;
        this.f18322b.add(r3);
        if (this.f18323c != null) goto L6;
        a();
        return;
    }
}
