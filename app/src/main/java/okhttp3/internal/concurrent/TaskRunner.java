package okhttp3.internal.concurrent;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0003./0B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010,¨\u00061"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner;", "", "Lokhttp3/internal/concurrent/TaskRunner$Backend;", "backend", "<init>", "(Lokhttp3/internal/concurrent/TaskRunner$Backend;)V", "Lokhttp3/internal/concurrent/Task;", "task", "", "e", "(Lokhttp3/internal/concurrent/Task;)V", "j", "", "delayNanos", "c", "(Lokhttp3/internal/concurrent/Task;J)V", "Lokhttp3/internal/concurrent/TaskQueue;", "taskQueue", CmcdData.STREAMING_FORMAT_HLS, "(Lokhttp3/internal/concurrent/TaskQueue;)V", "d", "()Lokhttp3/internal/concurrent/Task;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lokhttp3/internal/concurrent/TaskQueue;", "f", "()V", "a", "Lokhttp3/internal/concurrent/TaskRunner$Backend;", "g", "()Lokhttp3/internal/concurrent/TaskRunner$Backend;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "nextQueueName", "", "Z", "coordinatorWaiting", "J", "coordinatorWakeUpAt", "", "Ljava/util/List;", "busyQueues", "readyQueues", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "runnable", "Backend", "Companion", "RealBackend", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class TaskRunner {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f96711h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TaskRunner f96712i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f96713j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Backend f96714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f96715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f96716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f96717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f96718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f96719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f96720g;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner$Backend;", "", "", "nanoTime", "()J", "Lokhttp3/internal/concurrent/TaskRunner;", "taskRunner", "", "a", "(Lokhttp3/internal/concurrent/TaskRunner;)V", "nanos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/internal/concurrent/TaskRunner;J)V", "Ljava/lang/Runnable;", "runnable", "execute", "(Ljava/lang/Runnable;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Backend {
        void a(TaskRunner r3);

        void b(TaskRunner r3, long r4);

        void execute(Runnable r3);

        long nanoTime();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner$Companion;", "", "<init>", "()V", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "Lokhttp3/internal/concurrent/TaskRunner;", "INSTANCE", "Lokhttp3/internal/concurrent/TaskRunner;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Logger a() {
            return TaskRunner.a();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u0018"}, d2 = {"Lokhttp3/internal/concurrent/TaskRunner$RealBackend;", "Lokhttp3/internal/concurrent/TaskRunner$Backend;", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "<init>", "(Ljava/util/concurrent/ThreadFactory;)V", "", "nanoTime", "()J", "Lokhttp3/internal/concurrent/TaskRunner;", "taskRunner", "", "a", "(Lokhttp3/internal/concurrent/TaskRunner;)V", "nanos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/internal/concurrent/TaskRunner;J)V", "Ljava/lang/Runnable;", "runnable", "execute", "(Ljava/lang/Runnable;)V", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "executor", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class RealBackend implements Backend {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f96721a;

        public RealBackend(ThreadFactory r10) {
            Intrinsics.h(r10, "threadFactory");
            this.f96721a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), r10);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void a(TaskRunner r3) {
            Intrinsics.h(r3, "taskRunner");
            r3.notify();
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void b(TaskRunner r8, long r9) {
            Intrinsics.h(r8, "taskRunner");
            long r3 = r9 / 1000000;
            long r4 = r9 - (1000000 * r3);
            if (r3 <= 0) goto L5;
        L8:
            r8.wait(r3, (int) r4);
            return;
        L5:
            if (r9 > 0) goto L8;
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public void execute(Runnable r3) {
            Intrinsics.h(r3, "runnable");
            this.f96721a.execute(r3);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.Backend
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    static {
        f96711h = new Companion(null);
        f96712i = new TaskRunner(new RealBackend(Util.N(Util.f96598i + " TaskRunner", true)));
        Logger r3 = Logger.getLogger(TaskRunner.class.getName());
        Intrinsics.g(r3, "getLogger(TaskRunner::class.java.name)");
        f96713j = r3;
    }

    public TaskRunner(Backend r3) {
        Intrinsics.h(r3, "backend");
        this.f96714a = r3;
        this.f96715b = 10000;
        this.f96718e = new ArrayList();
        this.f96719f = new ArrayList();
        this.f96720g = new TaskRunner$runnable$1(this);
    }

    public static final /* synthetic */ Logger a() {
        return f96713j;
    }

    public static final /* synthetic */ void b(TaskRunner r3, Task r4) {
        r3.j(r4);
    }

    private final void c(Task r5, long r6) {
        if (Util.f96597h == true) goto L5;
    L9:
        TaskQueue r3 = r5.d();
        Intrinsics.e(r3);
        if (r3.c() != r5) goto L22;
        boolean r4 = r3.d();
        r3.m(false);
        r3.l(null);
        this.f96718e.remove(r3);
        if (r6 == (-1)) goto L18;
        if (r4 == true) goto L18;
        if (r3.g() == true) goto L18;
        r3.k(r5, r6, true);
    L18:
        if (r3.e().isEmpty() == true) goto L23;
        this.f96719f.add(r3);
        return;
    L23:
        return;
    L22:
        throw new IllegalStateException("Check failed.");
    L5:
        if (Thread.holdsLock(this) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final void e(Task r3) {
        if (Util.f96597h == true) goto L5;
    L9:
        r3.g(-1);
        TaskQueue r4 = r3.d();
        Intrinsics.e(r4);
        r4.e().remove(r3);
        this.f96719f.remove(r4);
        r4.l(r3);
        this.f96718e.add(r4);
        return;
    L5:
        if (Thread.holdsLock(this) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final void j(Task r6) {
        if (Util.f96597h == true) goto L5;
    L9:
        Thread r3 = Thread.currentThread();
        String r4 = r3.getName();
        r3.setName(r6.b());
        long r5 = r6.f();     // Catch: Throwable -> L19
        monitor-enter(this);
        c(r6, r5);     // Catch: Throwable -> L16
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L16
        monitor-exit(this);
        r3.setName(r4);
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        monitor-enter(this);
        c(r6, -1);     // Catch: Throwable -> L26
        Unit r8 = Unit.f86163a;     // Catch: Throwable -> L26
        r3.setName(r4);
        throw th;
    L26:
        th = move-exception;
        throw th;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final Task d() {
        if (Util.f96597h == false) goto L10;
        if (Thread.holdsLock(this) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    L10:
        if (this.f96719f.isEmpty() == true) goto L11;
        long r3 = this.f96714a.nanoTime();
        Iterator r4 = this.f96719f.iterator();
        long r5 = Long.MAX_VALUE;
        Task r6 = null;
    L14:
        if (r4.hasNext() == false) goto L21;
        Task r7 = (Task) ((TaskQueue) r4.next()).e().get(0);
        long r10 = Math.max(0, r7.c() - r3);
        if (r10 > 0) goto L17;
        if (r6 != null) goto L19;
        r6 = r7;
        goto L14
    L19:
        boolean r8 = true;
    L22:
        if (r6 != null) goto L23;
        if (this.f96716c == true) goto L34;
        this.f96716c = true;
        this.f96717d = r3 + r5;
        this.f96714a.b(this, r5);     // Catch: Throwable -> L40 InterruptedException -> L42
    L39:
        this.f96716c = false;
    L42:
        f();     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        this.f96716c = false;
        throw th;
    L34:
        if (r5 >= (this.f96717d - r3)) goto L36;
        this.f96714a.a(this);
    L36:
        return null;
    L23:
        e(r6);
        if (r8 == false) goto L26;
    L29:
        this.f96714a.execute(this.f96720g);
    L30:
        return r6;
    L26:
        if (this.f96716c == true) goto L30;
        if (this.f96719f.isEmpty() == true) goto L30;
    L17:
        r5 = Math.min(r10, r5);
        goto L14
    L21:
        r8 = false;
        goto L22
    L11:
        return null;
    }

    public final void f() {
        int r3 = this.f96718e.size();
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L6;
        ((TaskQueue) this.f96718e.get(r3)).b();
        goto L3
    L6:
        int r4 = this.f96719f.size() - 1;
    L7:
        if ((-1) >= r4) goto L12;
        TaskQueue r5 = (TaskQueue) this.f96719f.get(r4);
        r5.b();
        if (r5.e().isEmpty() == false) goto L11;
        this.f96719f.remove(r4);
    L11:
        r4 = r4 - 1;
        goto L7
    }

    public final Backend g() {
        return this.f96714a;
    }

    public final void h(TaskQueue r3) {
        Intrinsics.h(r3, "taskQueue");
        if (Util.f96597h == false) goto L10;
        if (Thread.holdsLock(this) == true) goto L10;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    L10:
        if (r3.c() != null) goto L16;
        if (r3.e().isEmpty() == true) goto L14;
        Util.c(this.f96719f, r3);
        goto L16
    L14:
        this.f96719f.remove(r3);
    L16:
        if (this.f96716c == false) goto L19;
        this.f96714a.a(this);
        return;
    L19:
        this.f96714a.execute(this.f96720g);
    }

    public final TaskQueue i() {
        monitor-enter(this);
        int r3 = this.f96715b;     // Catch: Throwable -> L7
        this.f96715b = r3 + 1;     // Catch: Throwable -> L7
        monitor-exit(this);
        StringBuilder r4 = new StringBuilder();
        r4.append('Q');
        r4.append(r3);
        return new TaskQueue(this, r4.toString());
    L7:
        th = move-exception;
        throw th;
    }
}
