package okio;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#¨\u0006&"}, d2 = {"Lokio/Timeout;", "", "<init>", "()V", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", CmcdData.STREAMING_FORMAT_HLS, "(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "", "f", "()Z", "d", "deadlineNanoTime", "e", "(J)Lokio/Timeout;", "c", "()Lokio/Timeout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "g", "Ljava/util/concurrent/locks/Condition;", "condition", "a", "(Ljava/util/concurrent/locks/Condition;)V", "monitor", "j", "(Ljava/lang/Object;)V", "Z", "hasDeadline", "J", "timeoutNanos", "Ljava/lang/Object;", "cancelMark", "Companion", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public class Timeout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f97394e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Timeout f97395f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f97396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f97397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f97398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f97399d;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokio/Timeout$Companion;", "", "<init>", "()V", "", "aNanos", "bNanos", "a", "(JJ)J", "Lokio/Timeout;", ListAdTypeShortCode.NONE, "Lokio/Timeout;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final long a(long r4, long r6) {
            if (r4 != 0) goto L6;
        L11:
            return r6;
        L6:
            if (r6 != 0) goto L9;
        L10:
            return r4;
        L9:
            if (r4 >= r6) goto L11;
            goto L10
        }

        private Companion() {
        }
    }

    static {
        f97394e = new Companion(null);
        f97395f = new Timeout$Companion$NONE$1();
    }

    public Timeout() {
    }

    public void a(Condition r10) {
        Intrinsics.h(r10, "condition");
        boolean r3 = f();     // Catch: InterruptedException -> L28
        long r4 = i();     // Catch: InterruptedException -> L28
        if (r3 == false) goto L6;
    L9:
        if (r3 == true) goto L11;
    L13:
        if (r3 == true) goto L15;
    L17:
        if (r4 <= 0) goto L27;
        Object r5 = this.f97399d;     // Catch: InterruptedException -> L28
        if (r10.awaitNanos(r4) <= 0) goto L22;
        return;
    L22:
        if (this.f97399d == r5) goto L25;
        return;
    L25:
        throw new InterruptedIOException("timeout");     // Catch: InterruptedException -> L28
    L27:
        throw new InterruptedIOException("timeout");     // Catch: InterruptedException -> L28
    L15:
        r4 = d() - System.nanoTime();
        goto L17
    L11:
        if (r4 == 0) goto L13;
        r4 = Math.min(r4, d() - System.nanoTime());     // Catch: InterruptedException -> L28
        goto L17
    L6:
        if (r4 != 0) goto L9;
        r10.await();     // Catch: InterruptedException -> L28
        return;
    L28:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException("interrupted");
    }

    public Timeout b() {
        this.f97396a = false;
        return this;
    }

    public Timeout c() {
        this.f97398c = 0;
        return this;
    }

    public long d() {
        if (this.f97396a == false) goto L7;
        return this.f97397b;
    L7:
        throw new IllegalStateException("No deadline");
    }

    public Timeout e(long r3) {
        this.f97396a = true;
        this.f97397b = r3;
        return this;
    }

    public boolean f() {
        return this.f97396a;
    }

    public void g() {
        if (Thread.currentThread().isInterrupted() == true) goto L13;
        if (this.f97396a == true) goto L7;
        return;
    L7:
        if ((this.f97397b - System.nanoTime()) <= 0) goto L10;
        return;
    L10:
        throw new InterruptedIOException("deadline reached");
    L13:
        throw new InterruptedIOException("interrupted");
    }

    public Timeout h(long r3, TimeUnit r5) {
        Intrinsics.h(r5, "unit");
        if (r3 < 0) goto L7;
        this.f97398c = r5.toNanos(r3);
        return this;
    L7:
        throw new IllegalArgumentException(("timeout < 0: " + r3).toString());
    }

    public long i() {
        return this.f97398c;
    }

    public void j(Object r12) {
        Intrinsics.h(r12, "monitor");
        boolean r3 = f();     // Catch: InterruptedException -> L29
        long r4 = i();     // Catch: InterruptedException -> L29
        if (r3 == false) goto L6;
    L9:
        long r5 = System.nanoTime();     // Catch: InterruptedException -> L29
        if (r3 == true) goto L12;
    L14:
        if (r3 == true) goto L16;
    L18:
        if (r4 <= 0) goto L28;
        Object r6 = this.f97399d;     // Catch: InterruptedException -> L29
        long r9 = r4 / 1000000;     // Catch: InterruptedException -> L29
        r12.wait(r9, (int) (r4 - (1000000 * r9)));     // Catch: InterruptedException -> L29
        if ((System.nanoTime() - r5) >= r4) goto L23;
        return;
    L23:
        if (this.f97399d == r6) goto L26;
        return;
    L26:
        throw new InterruptedIOException("timeout");     // Catch: InterruptedException -> L29
    L28:
        throw new InterruptedIOException("timeout");     // Catch: InterruptedException -> L29
    L16:
        r4 = d() - r5;
        goto L18
    L12:
        if (r4 == 0) goto L14;
        r4 = Math.min(r4, d() - r5);     // Catch: InterruptedException -> L29
        goto L18
    L6:
        if (r4 != 0) goto L9;
        r12.wait();     // Catch: InterruptedException -> L29
        return;
    L29:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException("interrupted");
    }
}
