package kotlin.reflect.jvm.internal.impl.platform;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
public class TargetPlatform implements Collection<SimplePlatform>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f89387a;

    public boolean a(SimplePlatform r3) {
        Intrinsics.h(r3, "element");
        return this.f89387a.contains(r3);
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(SimplePlatform r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends SimplePlatform> r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof SimplePlatform) == true) goto L7;
        return false;
    L7:
        return a((SimplePlatform) r3);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f89387a.containsAll(r3);
    }

    public final Set d() {
        return this.f89387a;
    }

    public int e() {
        return this.f89387a.size();
    }

    @Override // java.util.Collection
    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof TargetPlatform) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f89387a, ((TargetPlatform) r4).f89387a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f89387a.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f89387a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f89387a.iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super SimplePlatform> r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return e();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    public String toString() {
        return PlatformUtilKt.a(this);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] r3) {
        Intrinsics.h(r3, "array");
        return CollectionToArray.b(this, r3);
    }
}
