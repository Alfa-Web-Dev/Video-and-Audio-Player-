package okio;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0016\u0018\u0000 %2\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lokio/AsyncTimeout;", "Lokio/Timeout;", "<init>", "()V", "", "now", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(J)J", "", "x", "", "y", "()Z", "D", "Lokio/Sink;", "sink", "B", "(Lokio/Sink;)Lokio/Sink;", "Lokio/Source;", "source", "C", "(Lokio/Source;)Lokio/Source;", "Ljava/io/IOException;", "cause", "r", "(Ljava/io/IOException;)Ljava/io/IOException;", "z", "", "g", "I", "state", CmcdData.STREAMING_FORMAT_HLS, "Lokio/AsyncTimeout;", "next", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "timeoutAt", "j", "Companion", "Watchdog", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public class AsyncTimeout extends Timeout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Companion f97241j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ReentrantLock f97242k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Condition f97243l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f97244m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f97245n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static AsyncTimeout f97246o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f97247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AsyncTimeout f97248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f97249i;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lokio/AsyncTimeout$Companion;", "", "<init>", "()V", "Lokio/AsyncTimeout;", "node", "", "timeoutNanos", "", "hasDeadline", "", "f", "(Lokio/AsyncTimeout;JZ)V", "g", "(Lokio/AsyncTimeout;)V", "c", "()Lokio/AsyncTimeout;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "d", "()Ljava/util/concurrent/locks/Condition;", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "", "STATE_CANCELED", "I", "STATE_IDLE", "STATE_IN_QUEUE", "STATE_TIMED_OUT", "TIMEOUT_WRITE_SIZE", "head", "Lokio/AsyncTimeout;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ void a(Companion r3, AsyncTimeout r4, long r5, boolean r6) {
            r3.f(r4, r5, r6);
        }

        public static final /* synthetic */ void b(Companion r3, AsyncTimeout r4) {
            r3.g(r4);
        }

        private final void f(AsyncTimeout r5, long r6, boolean r8) {
            if (AsyncTimeout.m() != null) goto L5;
            AsyncTimeout.t(new AsyncTimeout());
            new Watchdog().start();
        L5:
            long r3 = System.nanoTime();
            if (r6 == 0) goto L9;
            if (r8 == false) goto L9;
            AsyncTimeout.w(r5, Math.min(r6, r5.d() - r3) + r3);
        L13:
            long r7 = AsyncTimeout.s(r5, r3);
            AsyncTimeout r9 = AsyncTimeout.m();
            Intrinsics.e(r9);
        L15:
            if (AsyncTimeout.q(r9) == null) goto L20;
            AsyncTimeout r4 = AsyncTimeout.q(r9);
            Intrinsics.e(r4);
            if (r7 < AsyncTimeout.s(r4, r3)) goto L20;
            r9 = AsyncTimeout.q(r9);
            Intrinsics.e(r9);
        L20:
            AsyncTimeout.u(r5, AsyncTimeout.q(r9));
            AsyncTimeout.u(r9, r5);
            if (r9 != AsyncTimeout.m()) goto L28;
            d().signal();
            return;
        L28:
            return;
        L9:
            if (r6 == 0) goto L11;
            AsyncTimeout.w(r5, r6 + r3);
            goto L13
        L11:
            if (r8 == false) goto L25;
            AsyncTimeout.w(r5, r5.d());
            goto L13
        L25:
            throw new AssertionError();
        }

        private final void g(AsyncTimeout r3) {
            AsyncTimeout r4 = AsyncTimeout.m();
        L3:
            if (r4 == null) goto L10;
            if (AsyncTimeout.q(r4) == r3) goto L6;
            r4 = AsyncTimeout.q(r4);
            goto L3
        L6:
            AsyncTimeout.u(r4, AsyncTimeout.q(r3));
            AsyncTimeout.u(r3, null);
            return;
        L10:
            throw new IllegalStateException("node was not found in the queue");
        }

        public final AsyncTimeout c() {
            AsyncTimeout r3 = AsyncTimeout.m();
            Intrinsics.e(r3);
            AsyncTimeout r4 = AsyncTimeout.q(r3);
            if (r4 != null) goto L11;
            long r5 = System.nanoTime();
            d().await(AsyncTimeout.n(), TimeUnit.MILLISECONDS);
            AsyncTimeout r6 = AsyncTimeout.m();
            Intrinsics.e(r6);
            if (AsyncTimeout.q(r6) == null) goto L7;
        L10:
            return null;
        L7:
            if ((System.nanoTime() - r5) < AsyncTimeout.o()) goto L10;
            return AsyncTimeout.m();
        L11:
            long r7 = AsyncTimeout.s(r4, System.nanoTime());
            if (r7 <= 0) goto L15;
            d().await(r7, TimeUnit.NANOSECONDS);
            return null;
        L15:
            AsyncTimeout r8 = AsyncTimeout.m();
            Intrinsics.e(r8);
            AsyncTimeout.u(r8, AsyncTimeout.q(r4));
            AsyncTimeout.u(r4, null);
            AsyncTimeout.v(r4, 2);
            return r4;
        }

        public final Condition d() {
            return AsyncTimeout.l();
        }

        public final ReentrantLock e() {
            return AsyncTimeout.p();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lokio/AsyncTimeout$Watchdog;", "Ljava/lang/Thread;", "()V", "run", "", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Watchdog extends Thread {
        public Watchdog() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L19:
            ReentrantLock r3 = AsyncTimeout.k().e();     // Catch: InterruptedException -> L16
            r3.lock();     // Catch: InterruptedException -> L16
            AsyncTimeout r4 = AsyncTimeout.k().c();     // Catch: Throwable -> L8
            if (r4 != AsyncTimeout.m()) goto L10;
            AsyncTimeout.k();     // Catch: Throwable -> L8
            AsyncTimeout.t(null);     // Catch: Throwable -> L8
            goto L19
        L6:
            r3.unlock();     // Catch: InterruptedException -> L16
            return;
        L10:
            Unit r5 = Unit.f86163a;     // Catch: Throwable -> L8
            r3.unlock();     // Catch: InterruptedException -> L16
            if (r4 == null) goto L19;
            r4.D();     // Catch: InterruptedException -> L16
        L8:
            th = move-exception;
            r3.unlock();     // Catch: InterruptedException -> L16
            throw th;     // Catch: InterruptedException -> L16
        }
    }

    static {
        f97241j = new Companion(null);
        ReentrantLock r3 = new ReentrantLock();
        f97242k = r3;
        Condition r4 = r3.newCondition();
        Intrinsics.g(r4, "newCondition(...)");
        f97243l = r4;
        long r5 = TimeUnit.SECONDS.toMillis(60);
        f97244m = r5;
        f97245n = TimeUnit.MILLISECONDS.toNanos(r5);
    }

    public AsyncTimeout() {
    }

    private final long A(long r3) {
        return this.f97249i - r3;
    }

    public static final /* synthetic */ Companion k() {
        return f97241j;
    }

    public static final /* synthetic */ Condition l() {
        return f97243l;
    }

    public static final /* synthetic */ AsyncTimeout m() {
        return f97246o;
    }

    public static final /* synthetic */ long n() {
        return f97244m;
    }

    public static final /* synthetic */ long o() {
        return f97245n;
    }

    public static final /* synthetic */ ReentrantLock p() {
        return f97242k;
    }

    public static final /* synthetic */ AsyncTimeout q(AsyncTimeout r3) {
        return r3.f97248h;
    }

    public static final /* synthetic */ long s(AsyncTimeout r3, long r4) {
        return r3.A(r4);
    }

    public static final /* synthetic */ void t(AsyncTimeout r3) {
        f97246o = r3;
    }

    public static final /* synthetic */ void u(AsyncTimeout r3, AsyncTimeout r4) {
        r3.f97248h = r4;
    }

    public static final /* synthetic */ void v(AsyncTimeout r3, int r4) {
        r3.f97247g = r4;
    }

    public static final /* synthetic */ void w(AsyncTimeout r3, long r4) {
        r3.f97249i = r4;
    }

    public final Sink B(final Sink r3) {
        Intrinsics.h(r3, "sink");
        return new AsyncTimeout$sink$1(this, r3);
    }

    public final Source C(final Source r3) {
        Intrinsics.h(r3, "source");
        return new AsyncTimeout$source$1(this, r3);
    }

    protected void D() {
    }

    public final IOException r(IOException r3) {
        return z(r3);
    }

    public final void x() {
        long r3 = i();
        boolean r4 = f();
        if (r3 != 0) goto L6;
        if (r4 == true) goto L6;
        return;
    L6:
        ReentrantLock r5 = f97242k;
        r5.lock();
    L12:
        th = move-exception;
        r5.unlock();
        throw th;
    L8:
        if (this.f97247g != 0) goto L15;
        this.f97247g = 1;     // Catch: Throwable -> L12
        Companion.a(f97241j, this, r3, r4);     // Catch: Throwable -> L12
        Unit r6 = Unit.f86163a;     // Catch: Throwable -> L12
        r5.unlock();
        return;
    L15:
        throw new IllegalStateException("Unbalanced enter/exit");     // Catch: Throwable -> L12
    }

    public final boolean y() {
        ReentrantLock r3 = f97242k;
        r3.lock();
        int r4 = this.f97247g;     // Catch: Throwable -> L8
        boolean r5 = false;
        this.f97247g = 0;     // Catch: Throwable -> L8
        if (r4 != 1) goto L11;
        Companion.b(f97241j, this);     // Catch: Throwable -> L8
        r3.unlock();
        return false;
    L11:
        if (r4 != 2) goto L13;
        r5 = true;
    L13:
        r3.unlock();
        return r5;
    L8:
        th = move-exception;
        r3.unlock();
        throw th;
    }

    protected IOException z(IOException r3) {
        InterruptedIOException r4 = new InterruptedIOException("timeout");
        if (r3 == null) goto L5;
        r4.initCause(r3);
    L5:
        return r4;
    }
}
