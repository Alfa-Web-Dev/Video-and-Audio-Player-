package kotlin.ranges;

import androidx.collection.a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lkotlin/ranges/ULongProgressionIterator;", "", "Lkotlin/ULong;", "first", "last", "", "step", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hasNext", "()Z", "c", "()J", "a", "J", "finalElement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class ULongProgressionIterator implements Iterator<ULong>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f86736d;

    public /* synthetic */ ULongProgressionIterator(long r3, long r4, long r5, DefaultConstructorMarker r7) {
        this(r3, r4, r5);
    }

    public long c() {
        long r3 = this.f86736d;
        if (r3 == this.f86733a) goto L5;
        this.f86736d = ULong.b(this.f86735c + r3);
        return r3;
    L5:
        if (this.f86734b == false) goto L9;
        this.f86734b = false;
        return r3;
    L9:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f86734b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ ULong next() {
        return ULong.a(c());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private ULongProgressionIterator(long r4, long r6, long r8) {
        this.f86733a = r6;
        boolean r3 = false;
        if (r8 <= 0) goto L8;
        if (a.a(r4, r6) > 0) goto L10;
    L6:
        r3 = true;
    L10:
        this.f86734b = r3;
        this.f86735c = ULong.b(r8);
        if (this.f86734b == true) goto L14;
        r4 = r6;
    L14:
        this.f86736d = r4;
        return;
    L8:
        if (a.a(r4, r6) < 0) goto L10;
        goto L10
    }
}
