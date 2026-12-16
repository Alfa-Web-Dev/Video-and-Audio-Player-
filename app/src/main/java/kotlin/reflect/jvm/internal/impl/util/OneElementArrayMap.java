package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class OneElementArrayMap<T> extends ArrayMap<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f90573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90574b;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.util.OneElementArrayMap$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f90575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OneElementArrayMap f90576b;

        AnonymousClass1(OneElementArrayMap r3) {
            this.f90576b = r3;
            this.f90575a = true;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f90575a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f90575a == false) goto L7;
            this.f90575a = false;
            return this.f90576b.getValue();
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public OneElementArrayMap(Object r3, int r4) {
        Intrinsics.h(r3, "value");
        super(null);
        this.f90573a = r3;
        this.f90574b = r4;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public int d() {
        return 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public void e(int r3, Object r4) {
        Intrinsics.h(r4, "value");
        throw new IllegalStateException();
    }

    public final int f() {
        return this.f90574b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public Object get(int r3) {
        if (r3 == this.f90574b) goto L5;
        return null;
    L5:
        return this.f90573a;
    }

    public final Object getValue() {
        return this.f90573a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator iterator() {
        return new AnonymousClass1(this);
    }
}
