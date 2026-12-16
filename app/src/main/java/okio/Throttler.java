package okio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lokio/Throttler;", "", "", "c", "(J)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "byteCount", "d", "now", "a", "(JJ)J", "J", "allocatedUntil", "bytesPerSecond", "waitByteCount", "maxByteCount", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "f", "Ljava/util/concurrent/locks/Condition;", "getCondition", "()Ljava/util/concurrent/locks/Condition;", "condition", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Throttler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f97386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f97387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f97388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f97389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReentrantLock f97390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Condition f97391f;

    private final long b(long r3) {
        return (r3 * 1000000000) / this.f97387b;
    }

    private final long c(long r3) {
        return (r3 * this.f97387b) / 1000000000;
    }

    public final long a(long r10, long r12) {
        if (this.f97387b != 0) goto L5;
        return r12;
    L5:
        long r3 = Math.max(this.f97386a - r10, 0);
        long r4 = this.f97389d - c(r3);
        if (r4 < r12) goto L9;
        this.f97386a = (r10 + r3) + b(r12);
        return r12;
    L9:
        long r6 = this.f97388c;
        if (r4 < r6) goto L13;
        this.f97386a = r10 + b(this.f97389d);
        return r4;
    L13:
        long r13 = Math.min(r6, r12);
        long r5 = r3 + b(r13 - this.f97389d);
        if (r5 != 0) goto L18;
        this.f97386a = r10 + b(this.f97389d);
        return r13;
    L18:
        return -r5;
    }

    public final long d(long r7) {
        if (r7 <= 0) goto L16;
        ReentrantLock r3 = this.f97390e;
        r3.lock();
    L17:
        long r4 = a(System.nanoTime(), r7);     // Catch: Throwable -> L12
        if (r4 >= 0) goto L8;
        this.f97391f.awaitNanos(-r4);     // Catch: Throwable -> L12
        goto L17
    L8:
        r3.unlock();
        return r4;
    L12:
        th = move-exception;
        r3.unlock();
        throw th;
    L16:
        throw new IllegalArgumentException("Failed requirement.");
    }
}
