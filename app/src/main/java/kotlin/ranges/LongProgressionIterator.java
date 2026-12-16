package kotlin.ranges;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.LongIterator;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lkotlin/ranges/LongProgressionIterator;", "Lkotlin/collections/LongIterator;", "", "first", "last", "step", "<init>", "(JJJ)V", "", "hasNext", "()Z", "nextLong", "()J", "a", "J", "getStep", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "finalElement", "c", "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LongProgressionIterator extends LongIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f86710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f86712d;

    public LongProgressionIterator(long r3, long r5, long r7) {
        this.f86709a = r7;
        this.f86710b = r5;
        boolean r8 = false;
        if (r7 <= 0) goto L8;
        if (r3 > r5) goto L10;
    L6:
        r8 = true;
    L10:
        this.f86711c = r8;
        if (r8 == true) goto L14;
        r3 = r5;
    L14:
        this.f86712d = r3;
        return;
    L8:
        if (r3 < r5) goto L10;
        goto L10
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f86711c;
    }

    @Override // kotlin.collections.LongIterator
    public long nextLong() {
        long r3 = this.f86712d;
        if (r3 == this.f86710b) goto L5;
        this.f86712d = this.f86709a + r3;
        return r3;
    L5:
        if (this.f86711c == false) goto L9;
        this.f86711c = false;
        return r3;
    L9:
        throw new NoSuchElementException();
    }
}
