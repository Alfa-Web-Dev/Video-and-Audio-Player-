package kotlin.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0010\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0010\u0010\u0004R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlin/collections/AbstractIterator;", "T", "", "<init>", "()V", "", "f", "()Z", "hasNext", "next", "()Ljava/lang/Object;", "", "c", "value", "e", "(Ljava/lang/Object;)V", "d", "", "a", "I", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "nextValue", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractIterator<T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f86190b;

    public AbstractIterator() {
    }

    private final boolean f() {
        this.f86189a = 3;
        c();
        if (this.f86189a != 1) goto L5;
        return true;
    L5:
        return false;
    }

    protected abstract void c();

    protected final void d() {
        this.f86189a = 2;
    }

    protected final void e(Object r3) {
        this.f86190b = r3;
        this.f86189a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int r3 = this.f86189a;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L7;
        return true;
    L7:
        if (r3 != 2) goto L11;
        return false;
    L11:
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    L14:
        return f();
    }

    @Override // java.util.Iterator
    public Object next() {
        int r3 = this.f86189a;
        if (r3 != 1) goto L7;
        this.f86189a = 0;
        return this.f86190b;
    L7:
        if (r3 == 2) goto L13;
        if (f() == false) goto L13;
        this.f86189a = 0;
        return this.f86190b;
    L13:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
