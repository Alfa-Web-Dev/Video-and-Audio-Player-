package com.mbridge.msdk.tracker.network;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class f implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f57028a;

    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f57029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f57030b;

        a(f r3, Handler r4) {
            this.f57030b = r3;
            this.f57029a = r4;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r3) {
            this.f57029a.post(r3);
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f57031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v f57032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f57033c;

        public b(t r3, v r4, Runnable r5) {
            this.f57031a = r3;
            this.f57032b = r4;
            this.f57033c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f57031a.v() == false) goto L7;
            this.f57031a.c("canceled-at-delivery");
            return;
        L7:
            if (this.f57032b.a() == false) goto L9;
            this.f57031a.a(this.f57032b.f57149a);
        L11:
            if (this.f57032b.f57152d == false) goto L13;
            this.f57031a.a("intermediate-response");
        L14:
            Runnable r3 = this.f57033c;
            if (r3 == null) goto L18;
            r3.run();
            return;
        L18:
            return;
        L13:
            this.f57031a.c("done");
            goto L14
        L9:
            this.f57031a.b(this.f57032b.f57151c);
            goto L11
        }
    }

    public f(Handler r3) {
        this.f57028a = new a(this, r3);
    }

    @Override // com.mbridge.msdk.tracker.network.w
    public void a(t<?> r3, v<?> r4) {
        a(r3, r4, null);
    }

    public void a(t<?> r3, v<?> r4, Runnable r5) {
        r3.w();
        r3.a("post-response");
        this.f57028a.execute(new b(r3, r4, r5));
    }

    public f(Executor r3) {
        this.f57028a = r3;
    }

    @Override // com.mbridge.msdk.tracker.network.w
    public void a(t<?> r4, b0 r5) {
        r4.a("post-error");
        v r6 = v.a(r5);
        this.f57028a.execute(new b(r4, r6, null));
    }
}
