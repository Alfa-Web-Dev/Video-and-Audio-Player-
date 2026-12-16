package ads_mobile_sdk;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;

/* JADX INFO: loaded from: classes.dex */
public final class b34 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cx1 f879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zy f880b;

    public b34(zy r3, cx1 r4) {
        this.f879a = r4;
        this.f880b = r3;
    }

    public final ListenableFuture a(is0 r4, ListenableFuture r5) {
        y14 r3 = new y14(r4, this.f880b, this.f879a);
        r3.b();
        Futures.a(r5, new a34(r3), MoreExecutors.a());
        return r5;
    }

    public final void b(is0 r8) {
        cx1 r3 = this.f879a;
        ex1 r4 = (ex1) r3;
        r4.a(r8.f7354a, -1, null, null);
    }

    public final y14 a(is0 r4) {
        return new y14(r4, this.f880b, this.f879a);
    }

    public final void a(is0 r4, Runnable r5) {
        y14 r3 = new y14(r4, this.f880b, this.f879a);
        r3.b();     // Catch: Throwable -> L6
        r5.run();     // Catch: Throwable -> L6
        r3.a();
        return;
    L6:
        th = move-exception;
        r3.a(th);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r3.a();
        throw th;
    }
}
