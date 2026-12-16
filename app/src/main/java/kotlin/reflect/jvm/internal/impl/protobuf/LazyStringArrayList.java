package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class LazyStringArrayList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LazyStringList f89462b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f89463a;

    static {
        f89462b = new LazyStringArrayList().getUnmodifiableView();
    }

    public LazyStringArrayList() {
        this.f89463a = new ArrayList();
    }

    private static ByteString d(Object r3) {
        if ((r3 instanceof ByteString) == false) goto L7;
        return (ByteString) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return ByteString.h((String) r3);
    L11:
        return ByteString.f((byte[]) r3);
    }

    private static String e(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        if ((r3 instanceof ByteString) == false) goto L11;
        return ((ByteString) r3).C();
    L11:
        return Internal.b((byte[]) r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public void B0(ByteString r3) {
        this.f89463a.add(r3);
        ((AbstractList) this).modCount++;
    }

    public void a(int r3, String r4) {
        this.f89463a.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        a(r3, (String) r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r3) {
        return addAll(size(), r3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f89463a.clear();
        ((AbstractList) this).modCount++;
    }

    public String f(int r3) {
        Object r4 = this.f89463a.get(r3);
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        if ((r4 instanceof ByteString) == false) goto L12;
        ByteString r5 = (ByteString) r4;
        String r6 = r5.C();
        if (r5.p() == false) goto L11;
        this.f89463a.set(r3, r6);
    L11:
        return r6;
    L12:
        byte[] r7 = (byte[]) r4;
        String r8 = Internal.b(r7);
        if (Internal.a(r7) == false) goto L15;
        this.f89463a.set(r3, r8);
    L15:
        return r8;
    }

    public String g(int r3) {
        Object r4 = this.f89463a.remove(r3);
        ((AbstractList) this).modCount++;
        return e(r4);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return f(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public ByteString getByteString(int r3) {
        Object r4 = this.f89463a.get(r3);
        ByteString r5 = d(r4);
        if (r5 == r4) goto L5;
        this.f89463a.set(r3, r5);
    L5:
        return r5;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f89463a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return new UnmodifiableLazyStringList(this);
    }

    public String h(int r3, String r4) {
        return e(this.f89463a.set(r3, r4));
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return g(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return h(r3, (String) r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f89463a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection r4) {
        if ((r4 instanceof LazyStringList) == false) goto L5;
        r4 = ((LazyStringList) r4).getUnderlyingElements();
    L5:
        boolean r5 = this.f89463a.addAll(r3, r4);
        ((AbstractList) this).modCount++;
        return r5;
    }

    public LazyStringArrayList(LazyStringList r3) {
        this.f89463a = new ArrayList(r3.size());
        addAll(r3);
    }
}
