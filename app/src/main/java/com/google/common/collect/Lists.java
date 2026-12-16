package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Lists {

    /* JADX INFO: renamed from: com.google.common.collect.Lists$1, reason: invalid class name */
    class AnonymousClass1 extends RandomAccessListWrapper<Object> {
        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int r3) {
            return this.f36658a.listIterator(r3);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Lists$2, reason: invalid class name */
    class AnonymousClass2 extends AbstractListWrapper<Object> {
        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int r3) {
            return this.f36658a.listIterator(r3);
        }
    }

    private static class AbstractListWrapper<E> extends AbstractList<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f36658a;

        @Override // java.util.AbstractList, java.util.List
        public void add(int r3, Object r4) {
            this.f36658a.add(r3, r4);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int r3, Collection r4) {
            return this.f36658a.addAll(r3, r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r3) {
            return this.f36658a.contains(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            return this.f36658a.get(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int r3) {
            return this.f36658a.remove(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int r3, Object r4) {
            return this.f36658a.set(r3, r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36658a.size();
        }
    }

    private static final class CharSequenceAsList extends AbstractList<Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f36659a;

        public Character d(int r3) {
            Preconditions.r(r3, size());
            return Character.valueOf(this.f36659a.charAt(r3));
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36659a.length();
        }
    }

    private static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {

        @J2ktIncompatible
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object[] f36661b;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            Preconditions.r(r3, size());
            if (r3 != 0) goto L7;
            return this.f36660a;
        L7:
            return this.f36661b[r3 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.i(this.f36661b.length, 1);
        }
    }

    private static class Partition<T> extends AbstractList<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f36662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f36663b;

        public List d(int r3) {
            Preconditions.r(r3, size());
            int r4 = this.f36663b;
            int r5 = r3 * r4;
            int r6 = Math.min(r4 + r5, this.f36662a.size());
            return this.f36662a.subList(r5, r6);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f36662a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.d(this.f36662a.size(), this.f36663b, RoundingMode.CEILING);
        }
    }

    private static class RandomAccessListWrapper<E> extends AbstractListWrapper<E> implements RandomAccess {
    }

    private static class RandomAccessPartition<T> extends Partition<T> implements RandomAccess {
    }

    private static class RandomAccessReverseList<T> extends ReverseList<T> implements RandomAccess {
        RandomAccessReverseList(List r3) {
            super(r3);
        }
    }

    private static class ReverseList<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f36664a;

        ReverseList(List r3) {
            this.f36664a = (List) Preconditions.t(r3);
        }

        static /* synthetic */ int a(ReverseList r3, int r4) {
            return r3.f(r4);
        }

        private int e(int r3) {
            int r4 = size();
            Preconditions.r(r3, r4);
            return (r4 - 1) - r3;
        }

        private int f(int r3) {
            int r4 = size();
            Preconditions.w(r3, r4);
            return r4 - r3;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int r3, Object r4) {
            this.f36664a.add(f(r3), r4);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f36664a.clear();
        }

        List d() {
            return this.f36664a;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            return this.f36664a.get(e(r3));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int r3) {
            int r4 = f(r3);
            final ListIterator r5 = this.f36664a.listIterator(r4);
            return new AnonymousClass1(this, r5);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int r3) {
            return this.f36664a.remove(e(r3));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int r3, int r4) {
            subList(r3, r4).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int r3, Object r4) {
            return this.f36664a.set(e(r3), r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36664a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r3, int r4) {
            Preconditions.y(r3, r4, size());
            return Lists.reverse(this.f36664a.subList(f(r4), f(r3)));
        }
    }

    private static final class StringAsImmutableList extends ImmutableList<Character> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f36668c;

        StringAsImmutableList(String r3) {
            this.f36668c = r3;
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList X(int r3, int r4) {
            Preconditions.y(r3, r4, size());
            return Lists.b(this.f36668c.substring(r3, r4));
        }

        public Character Z(int r3) {
            Preconditions.r(r3, size());
            return Character.valueOf(this.f36668c.charAt(r3));
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return Z(r3);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object r3) {
            if ((r3 instanceof Character) == true) goto L5;
            return -1;
        L5:
            return this.f36668c.indexOf(((Character) r3).charValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean k() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object r3) {
            if ((r3 instanceof Character) == true) goto L5;
            return -1;
        L5:
            return this.f36668c.lastIndexOf(((Character) r3).charValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36668c.length();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r3, int r4) {
            return X(r3, r4);
        }
    }

    private static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f36669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Function f36670b;

        TransformingRandomAccessList(List r3, Function r4) {
            this.f36669a = (List) Preconditions.t(r3);
            this.f36670b = (Function) Preconditions.t(r4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            return this.f36670b.apply(this.f36669a.get(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f36669a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int r3) {
            final ListIterator r4 = this.f36669a.listIterator(r3);
            return new AnonymousClass1(this, r4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractList, java.util.List
        public Object remove(int r3) {
            return this.f36670b.apply(this.f36669a.remove(r3));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int r3, int r4) {
            this.f36669a.subList(r3, r4).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36669a.size();
        }
    }

    private static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f36672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Function f36673b;

        TransformingSequentialList(List r3, Function r4) {
            this.f36672a = (List) Preconditions.t(r3);
            this.f36673b = (Function) Preconditions.t(r4);
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int r3) {
            final ListIterator r4 = this.f36672a.listIterator(r3);
            return new AnonymousClass1(this, r4);
        }

        @Override // java.util.AbstractList
        protected void removeRange(int r3, int r4) {
            this.f36672a.subList(r3, r4).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36672a.size();
        }
    }

    private static class TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {

        @J2ktIncompatible
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f36676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object[] f36677c;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            if (r3 == 0) goto L10;
            if (r3 == 1) goto L8;
            Preconditions.r(r3, size());
            return this.f36677c[r3 - 2];
        L8:
            return this.f36676b;
        L10:
            return this.f36675a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.i(this.f36677c.length, 2);
        }
    }

    static List a(Iterable r3) {
        return (List) r3;
    }

    public static ImmutableList b(String r3) {
        return new StringAsImmutableList((String) Preconditions.t(r3));
    }

    static int c(int r4) {
        CollectPreconditions.b(r4, "arraySize");
        return Ints.o((((long) r4) + 5) + ((long) (r4 / 10)));
    }

    static boolean d(List r6, Object r7) {
        if (r7 != Preconditions.t(r6)) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L8;
        return false;
    L8:
        List r8 = (List) r7;
        int r3 = r6.size();
        if (r3 == r8.size()) goto L12;
        return false;
    L12:
        if ((r6 instanceof RandomAccess) == false) goto L23;
        if ((r8 instanceof RandomAccess) == false) goto L23;
        int r4 = 0;
    L16:
        if (r4 >= r3) goto L21;
        if (Objects.a(r6.get(r4), r8.get(r4)) == false) goto L19;
        r4 = r4 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L23:
        return Iterators.l(r6.iterator(), r8.iterator());
    }

    static int e(List r3, Object r4) {
        if ((r3 instanceof RandomAccess) == true) goto L5;
        ListIterator r5 = r3.listIterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        if (Objects.a(r4, r5.next()) == false) goto L8;
        return r5.previousIndex();
    L13:
        return -1;
    L5:
        return f(r3, r4);
    }

    private static int f(List r3, Object r4) {
        int r5 = r3.size();
        int r6 = 0;
        if (r4 != null) goto L9;
    L4:
        if (r6 >= r5) goto L14;
        if (r3.get(r6) == null) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        return r6;
    L14:
        return -1;
    L9:
        if (r6 >= r5) goto L20;
        if (r4.equals(r3.get(r6)) == true) goto L12;
        r6 = r6 + 1;
        goto L9
    L12:
        return r6;
    L20:
        return -1;
    }

    static int g(List r3, Object r4) {
        if ((r3 instanceof RandomAccess) == true) goto L5;
        ListIterator r5 = r3.listIterator(r3.size());
    L8:
        if (r5.hasPrevious() == false) goto L13;
        if (Objects.a(r4, r5.previous()) == false) goto L8;
        return r5.nextIndex();
    L13:
        return -1;
    L5:
        return h(r3, r4);
    }

    private static int h(List r3, Object r4) {
        if (r4 != null) goto L9;
        int r5 = r3.size() - 1;
    L4:
        if (r5 < 0) goto L15;
        if (r3.get(r5) == null) goto L7;
        r5 = r5 - 1;
        goto L4
    L7:
        return r5;
    L15:
        return -1;
    L9:
        int r6 = r3.size() - 1;
    L10:
        if (r6 < 0) goto L21;
        if (r4.equals(r3.get(r6)) == true) goto L13;
        r6 = r6 - 1;
        goto L10
    L13:
        return r6;
    L21:
        return -1;
    }

    public static ArrayList i() {
        return new ArrayList();
    }

    public static ArrayList j(Iterable r3) {
        Preconditions.t(r3);
        if ((r3 instanceof Collection) == false) goto L7;
        return new ArrayList((Collection) r3);
    L7:
        return k(r3.iterator());
    }

    public static ArrayList k(Iterator r3) {
        ArrayList r4 = i();
        Iterators.a(r4, r3);
        return r4;
    }

    public static ArrayList l(Object... r3) {
        Preconditions.t(r3);
        ArrayList r4 = new ArrayList(c(r3.length));
        Collections.addAll(r4, r3);
        return r4;
    }

    public static ArrayList m(int r3) {
        CollectPreconditions.b(r3, "initialArraySize");
        return new ArrayList(r3);
    }

    public static ArrayList n(int r3) {
        return new ArrayList(c(r3));
    }

    public static List o(List r3, Function r4) {
        if ((r3 instanceof RandomAccess) == false) goto L7;
        return new TransformingRandomAccessList(r3, r4);
    L7:
        return new TransformingSequentialList(r3, r4);
    }

    public static <T> List<T> reverse(List<T> r3) {
        if ((r3 instanceof ImmutableList) == false) goto L7;
        return ((ImmutableList) r3).T();
    L7:
        if ((r3 instanceof ReverseList) == false) goto L11;
        return ((ReverseList) r3).d();
    L11:
        if ((r3 instanceof RandomAccess) == false) goto L15;
        return new RandomAccessReverseList(r3);
    L15:
        return new ReverseList(r3);
    }
}
