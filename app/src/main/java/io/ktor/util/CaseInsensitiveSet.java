package io.ktor.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes7.dex */
@InternalAPI
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000bJ\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lio/ktor/util/CaseInsensitiveSet;", "", "", "element", "", "a", "(Ljava/lang/String;)Z", "f", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "removeAll", "retainAll", "d", "containsAll", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "Lio/ktor/util/CaseInsensitiveMap;", "Lio/ktor/util/CaseInsensitiveMap;", "backingMap", "", "e", "()I", "size", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CaseInsensitiveSet implements Set<String>, KMutableSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaseInsensitiveMap f83841a;

    public boolean a(String r3) {
        Intrinsics.h(r3, "element");
        if (this.f83841a.containsKey(r3) == false) goto L6;
        return false;
    L6:
        this.f83841a.put(r3, Boolean.TRUE);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return a((String) r3);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        Iterator r4 = r3.iterator();
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L8;
        if (a((String) r4.next()) == false) goto L4;
        r5 = true;
        goto L4
    L8:
        return r5;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f83841a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof String) == true) goto L7;
        return false;
    L7:
        return d((String) r3);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83841a.keySet().containsAll(r3);
    }

    public boolean d(String r3) {
        Intrinsics.h(r3, "element");
        return this.f83841a.containsKey(r3);
    }

    public int e() {
        return this.f83841a.size();
    }

    public boolean f(String r3) {
        Intrinsics.h(r3, "element");
        return Intrinsics.c(this.f83841a.remove(r3), Boolean.TRUE);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f83841a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f83841a.keySet().iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object r3) {
        if ((r3 instanceof String) == true) goto L7;
        return false;
    L7:
        return f((String) r3);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83841a.keySet().removeAll(r3);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83841a.keySet().retainAll(r3);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return e();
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
