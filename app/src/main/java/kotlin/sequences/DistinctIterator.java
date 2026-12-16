package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0010j\b\u0012\u0004\u0012\u00028\u0001`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlin/sequences/DistinctIterator;", "T", "K", "Lkotlin/collections/AbstractIterator;", "", "source", "Lkotlin/Function1;", "keySelector", "<init>", "(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V", "", "c", "()V", "Ljava/util/Iterator;", "d", "Lkotlin/jvm/functions/Function1;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "e", "Ljava/util/HashSet;", "observed", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class DistinctIterator<T, K> extends AbstractIterator<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Iterator f90657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f90658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet f90659e;

    public DistinctIterator(Iterator r3, Function1 r4) {
        Intrinsics.h(r3, "source");
        Intrinsics.h(r4, "keySelector");
        this.f90657c = r3;
        this.f90658d = r4;
        this.f90659e = new HashSet();
    }

    @Override // kotlin.collections.AbstractIterator
    protected void c() {
    L3:
        if (this.f90657c.hasNext() == false) goto L8;
        Object r3 = this.f90657c.next();
        Object r4 = this.f90658d.invoke(r3);
        if (this.f90659e.add(r4) == false) goto L3;
        e(r3);
        return;
    L8:
        d();
    }
}
