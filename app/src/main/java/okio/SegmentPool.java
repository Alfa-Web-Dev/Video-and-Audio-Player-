package okio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lokio/SegmentPool;", "", "<init>", "()V", "Lokio/Segment;", "c", "()Lokio/Segment;", "segment", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokio/Segment;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "a", "()Ljava/util/concurrent/atomic/AtomicReference;", "", "I", "getMAX_SIZE", "()I", "MAX_SIZE", "Lokio/Segment;", "LOCK", "d", "HASH_BUCKET_COUNT", "", "e", "[Ljava/util/concurrent/atomic/AtomicReference;", "hashBuckets", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SegmentPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SegmentPool f97378a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f97379b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Segment f97380c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f97381d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f97382e = null;

    static {
        f97378a = new SegmentPool();
        f97379b = 65536;
        int r3 = 0;
        f97380c = new Segment(new byte[0], 0, 0, false, false);
        int r4 = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f97381d = r4;
        AtomicReference[] r5 = new AtomicReference[r4];
    L3:
        if (r3 >= r4) goto L5;
        r5[r3] = new AtomicReference();
        r3 = r3 + 1;
        goto L3
    L5:
        f97382e = r5;
    }

    private SegmentPool() {
    }

    private final AtomicReference a() {
        int r3 = (int) (Thread.currentThread().getId() & (((long) f97381d) - 1));
        return f97382e[r3];
    }

    public static final void b(Segment r5) {
        Intrinsics.h(r5, "segment");
        if (r5.f97376f != null) goto L23;
        if (r5.f97377g != null) goto L23;
        if (r5.f97374d == true) goto L24;
        AtomicReference r3 = f97378a.a();
        Segment r4 = f97380c;
        Segment r6 = (Segment) r3.getAndSet(r4);
        if (r6 != r4) goto L13;
        return;
    L13:
        if (r6 == null) goto L15;
        int r7 = r6.f97373c;
    L17:
        if (r7 < f97379b) goto L20;
        r3.set(r6);
        return;
    L20:
        r5.f97376f = r6;
        r5.f97372b = 0;
        r5.f97373c = r7 + 8192;
        r3.set(r5);
        return;
    L15:
        r7 = 0;
        goto L17
    L24:
        return;
    L23:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final Segment c() {
        AtomicReference r3 = f97378a.a();
        Segment r4 = f97380c;
        Segment r5 = (Segment) r3.getAndSet(r4);
        if (r5 != r4) goto L7;
        return new Segment();
    L7:
        if (r5 != null) goto L10;
        r3.set(null);
        return new Segment();
    L10:
        r3.set(r5.f97376f);
        r5.f97376f = null;
        r5.f97373c = 0;
        return r5;
    }
}
