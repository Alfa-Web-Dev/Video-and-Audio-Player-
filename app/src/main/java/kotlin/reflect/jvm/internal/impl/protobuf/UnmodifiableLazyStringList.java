package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class UnmodifiableLazyStringList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyStringList f89506a;

    public UnmodifiableLazyStringList(LazyStringList r3) {
        this.f89506a = r3;
    }

    static /* synthetic */ LazyStringList a(UnmodifiableLazyStringList r3) {
        return r3.f89506a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public void B0(ByteString r3) {
        throw new UnsupportedOperationException();
    }

    public String d(int r3) {
        return this.f89506a.get(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return d(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public ByteString getByteString(int r3) {
        return this.f89506a.getByteString(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return this.f89506a.getUnderlyingElements();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new AnonymousClass2(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(final int r3) {
        return new AnonymousClass1(this, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f89506a.size();
    }
}
