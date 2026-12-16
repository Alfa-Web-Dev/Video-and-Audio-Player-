package io.ktor.util.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u001d\u0010\u0011\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u001d\u0010\u0012\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\tJ\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001d\u0010\u0014\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"io/ktor/util/collections/ConcurrentSetKt$ConcurrentSet$1", "", "element", "", "add", "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "remove", "removeAll", "retainAll", "contains", "containsAll", "isEmpty", "()Z", "Lio/ktor/util/collections/ConcurrentMap;", "a", "Lio/ktor/util/collections/ConcurrentMap;", "delegate", "", "d", "()I", "size", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConcurrentSetKt$ConcurrentSet$1 implements Set<Object>, KMutableSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f83981a;

    ConcurrentSetKt$ConcurrentSet$1() {
        int r3 = 0;
        this.f83981a = new ConcurrentMap(r3, 1, null);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object r3) {
        Intrinsics.h(r3, "element");
        if (this.f83981a.containsKey(r3) == false) goto L6;
        return false;
    L6:
        this.f83981a.put(r3, Unit.f86163a);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        Collection r4 = r3;
        if (r4.isEmpty() == false) goto L5;
        return true;
    L5:
        Iterator r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        if (add(r5.next()) == true) goto L7;
        return false;
    L12:
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f83981a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return this.f83981a.containsKey(r3);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return r3.containsAll(this.f83981a.keySet());
    }

    public int d() {
        return this.f83981a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f83981a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f83981a.keySet().iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (this.f83981a.remove(r3) == null) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        Collection r4 = r3;
        if (r4.isEmpty() == false) goto L5;
        return true;
    L5:
        Iterator r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        if (remove(r5.next()) == true) goto L7;
        return false;
    L12:
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection r5) {
        Intrinsics.h(r5, "elements");
        LinkedHashSet r3 = new LinkedHashSet();
        Iterator r4 = this.f83981a.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Object r6 = r4.next();
        if (r5.contains(r6) == true) goto L4;
        r3.add(r6);
        goto L4
    L9:
        return removeAll(r3);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return d();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] r3) {
        Intrinsics.h(r3, "array");
        return CollectionToArray.b(this, r3);
    }
}
