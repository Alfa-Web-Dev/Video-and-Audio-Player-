package kotlin.ranges;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.internal.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lkotlin/ranges/UIntProgressionIterator;", "", "Lkotlin/UInt;", "first", "last", "", "step", "<init>", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hasNext", "()Z", "c", "()I", "a", "I", "finalElement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class UIntProgressionIterator implements Iterator<UInt>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f86725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86726d;

    public /* synthetic */ UIntProgressionIterator(int r3, int r4, int r5, DefaultConstructorMarker r6) {
        this(r3, r4, r5);
    }

    public int c() {
        int r3 = this.f86726d;
        if (r3 == this.f86723a) goto L5;
        this.f86726d = UInt.b(this.f86725c + r3);
        return r3;
    L5:
        if (this.f86724b == false) goto L9;
        this.f86724b = false;
        return r3;
    L9:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f86724b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ UInt next() {
        return UInt.a(c());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private UIntProgressionIterator(int r4, int r5, int r6) {
        this.f86723a = r5;
        boolean r3 = false;
        int r7 = a.a(r4, r5);
        if (r6 <= 0) goto L6;
        if (r7 > 0) goto L8;
    L5:
        r3 = true;
    L8:
        this.f86724b = r3;
        this.f86725c = UInt.b(r6);
        if (this.f86724b == true) goto L12;
        r4 = r5;
    L12:
        this.f86726d = r4;
        return;
    L6:
        if (r7 < 0) goto L8;
        goto L8
    }
}
