package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LazyStringArrayList f40553c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LazyStringList f40554d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f40555b;

    private static class ByteArrayListView extends AbstractList<byte[]> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LazyStringArrayList f40556a;

        public void a(int r3, byte[] r4) {
            LazyStringArrayList.f(this.f40556a, r3, r4);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
            a(r3, (byte[]) r4);
        }

        public byte[] d(int r3) {
            return this.f40556a.getByteArray(r3);
        }

        public byte[] e(int r3) {
            String r4 = this.f40556a.C(r3);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.i(r4);
        }

        public byte[] f(int r3, byte[] r4) {
            Object r5 = LazyStringArrayList.h(this.f40556a, r3, r4);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.i(r5);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object remove(int r3) {
            return e(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (byte[]) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f40556a.size();
        }
    }

    private static class ByteStringListView extends AbstractList<ByteString> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LazyStringArrayList f40557a;

        public void a(int r3, ByteString r4) {
            LazyStringArrayList.e(this.f40557a, r3, r4);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
            a(r3, (ByteString) r4);
        }

        public ByteString d(int r3) {
            return this.f40557a.z(r3);
        }

        public ByteString e(int r3) {
            String r4 = this.f40557a.C(r3);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.k(r4);
        }

        public ByteString f(int r3, ByteString r4) {
            Object r5 = LazyStringArrayList.g(this.f40557a, r3, r4);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.k(r5);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object remove(int r3) {
            return e(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (ByteString) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f40557a.size();
        }
    }

    static {
        f40553c = new LazyStringArrayList(false);
        f40554d = x();
    }

    private LazyStringArrayList(boolean r3) {
        super(r3);
        this.f40555b = Collections.EMPTY_LIST;
    }

    private Object F(int r3, ByteString r4) {
        d();
        return this.f40555b.set(r3, r4);
    }

    private Object G(int r3, byte[] r4) {
        d();
        return this.f40555b.set(r3, r4);
    }

    static /* bridge */ /* synthetic */ void e(LazyStringArrayList r3, int r4, ByteString r5) {
        r3.l(r4, r5);
    }

    static /* bridge */ /* synthetic */ void f(LazyStringArrayList r3, int r4, byte[] r5) {
        r3.p(r4, r5);
    }

    static /* bridge */ /* synthetic */ Object g(LazyStringArrayList r3, int r4, ByteString r5) {
        return r3.F(r4, r5);
    }

    static /* bridge */ /* synthetic */ Object h(LazyStringArrayList r3, int r4, byte[] r5) {
        return r3.G(r4, r5);
    }

    static /* bridge */ /* synthetic */ byte[] i(Object r3) {
        return u(r3);
    }

    static /* bridge */ /* synthetic */ ByteString k(Object r3) {
        return v(r3);
    }

    private void l(int r3, ByteString r4) {
        d();
        this.f40555b.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    private void p(int r3, byte[] r4) {
        d();
        this.f40555b.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    private static byte[] u(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return (byte[]) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return Internal.j((String) r3);
    L11:
        return ((ByteString) r3).Q();
    }

    private static ByteString v(Object r3) {
        if ((r3 instanceof ByteString) == false) goto L7;
        return (ByteString) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return ByteString.w((String) r3);
    L11:
        return ByteString.u((byte[]) r3);
    }

    private static String w(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        if ((r3 instanceof ByteString) == false) goto L11;
        return ((ByteString) r3).W();
    L11:
        return Internal.k((byte[]) r3);
    }

    public static LazyStringArrayList x() {
        return f40553c;
    }

    public LazyStringArrayList A(int r3) {
        if (r3 < size()) goto L7;
        ArrayList r4 = new ArrayList(r3);
        r4.addAll(this.f40555b);
        return new LazyStringArrayList(r4);
    L7:
        throw new IllegalArgumentException();
    }

    public String C(int r3) {
        d();
        Object r4 = this.f40555b.remove(r3);
        ((AbstractList) this).modCount++;
        return w(r4);
    }

    public String E(int r3, String r4) {
        d();
        return w(this.f40555b.set(r3, r4));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void V(ByteString r3) {
        d();
        this.f40555b.add(r3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        o(r3, (String) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r3) {
        return addAll(size(), r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        d();
        this.f40555b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object r3) {
        return super.equals(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return y(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] getByteArray(int r3) {
        Object r4 = this.f40555b.get(r3);
        byte[] r5 = u(r4);
        if (r5 == r4) goto L5;
        this.f40555b.set(r3, r5);
    L5:
        return r5;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public Object getRaw(int r3) {
        return this.f40555b.get(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f40555b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return A(r3);
    }

    public void o(int r3, String r4) {
        d();
        this.f40555b.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return C(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection r3) {
        return super.removeAll(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection r3) {
        return super.retainAll(r3);
    }

    public boolean s(String r3) {
        d();
        this.f40555b.add(r3);
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return E(r3, (String) r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40555b.size();
    }

    public String y(int r3) {
        Object r4 = this.f40555b.get(r3);
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        if ((r4 instanceof ByteString) == false) goto L12;
        ByteString r5 = (ByteString) r4;
        String r6 = r5.W();
        if (r5.E() == false) goto L11;
        this.f40555b.set(r3, r6);
    L11:
        return r6;
    L12:
        byte[] r7 = (byte[]) r4;
        String r8 = Internal.k(r7);
        if (Internal.g(r7) == false) goto L15;
        this.f40555b.set(r3, r8);
    L15:
        return r8;
    }

    public ByteString z(int r3) {
        Object r4 = this.f40555b.get(r3);
        ByteString r5 = v(r4);
        if (r5 == r4) goto L5;
        this.f40555b.set(r3, r5);
    L5:
        return r5;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return s((String) r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection r4) {
        d();
        if ((r4 instanceof LazyStringList) == false) goto L5;
        r4 = ((LazyStringList) r4).getUnderlyingElements();
    L5:
        boolean r5 = this.f40555b.addAll(r3, r4);
        ((AbstractList) this).modCount++;
        return r5;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object r3) {
        return super.remove(r3);
    }

    private LazyStringArrayList(ArrayList r3) {
        this.f40555b = r3;
    }
}
