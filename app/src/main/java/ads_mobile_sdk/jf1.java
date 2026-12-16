package ads_mobile_sdk;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class jf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wv1 f7730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wv1 f7731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f7732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wv1 f7733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ListenableFuture f7734e;

    public jf1(wv1 r3, wv1 r4, ExecutorService r5, wv1 r6) {
        this.f7734e = null;
        this.f7730a = r3;
        this.f7731b = r4;
        this.f7732c = r5;
        this.f7733d = r6;
    }

    public static /* synthetic */ Void a(List r3) {
        return null;
    }

    public final synchronized ListenableFuture b() {
        monitor-enter(this);
        ListenableFuture r3 = this.f7734e;     // Catch: Throwable -> L11
        if (r3 == null) goto L7;
        monitor-exit(this);
        return r3;
    L7:
        Set r4 = (Set) this.f7731b.get();     // Catch: Throwable -> L11
        ArrayList r5 = new ArrayList(r4.size());     // Catch: Throwable -> L11
        Iterator r6 = r4.iterator();     // Catch: Throwable -> L11
    L9:
        if (r6.hasNext() == false) goto L13;
        r5.add(((if1) r6.next()).a());     // Catch: Throwable -> L11
        goto L9
    L13:
        this.f7734e = ((b34) this.f7733d.get()).a(is0.f7265c, Futures.o(Futures.b(r5), new ti4(), this.f7732c));     // Catch: Throwable -> L11
        Iterator r7 = ((Set) this.f7730a.get()).iterator();     // Catch: Throwable -> L11
    L15:
        if (r7.hasNext() == false) goto L17;
        ((if1) r7.next()).a();     // Catch: Throwable -> L11
        goto L15
    L17:
        ListenableFuture r8 = (ListenableFuture) Preconditions.t(this.f7734e);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r8;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized ListenableFuture a() {
        monitor-enter(this);
        ListenableFuture r3 = (ListenableFuture) Preconditions.t(this.f7734e);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
