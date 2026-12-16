package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class UnmodifiableLazyStringList extends AbstractList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LazyStringList f40714a;

    static /* bridge */ /* synthetic */ LazyStringList a(UnmodifiableLazyStringList r3) {
        return r3.f40714a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void V(ByteString r3) {
        throw new UnsupportedOperationException();
    }

    public String d(int r3) {
        return this.f40714a.get(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return d(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public Object getRaw(int r3) {
        return this.f40714a.getRaw(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return this.f40714a.getUnderlyingElements();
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
        return this.f40714a.size();
    }
}
