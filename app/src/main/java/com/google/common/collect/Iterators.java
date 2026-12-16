package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Iterators {

    /* JADX INFO: renamed from: com.google.common.collect.Iterators$10, reason: invalid class name */
    class AnonymousClass10 extends UnmodifiableIterator<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Enumeration f36567a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36567a.hasMoreElements();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f36567a.nextElement();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterators$11, reason: invalid class name */
    class AnonymousClass11 implements Enumeration<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f36568a;

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f36568a.hasNext();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return this.f36568a.next();
        }
    }

    private static final class ArrayItr<T> extends AbstractIndexedListIterator<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final UnmodifiableListIterator f36585e = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f36586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f36587d;

        static {
            f36585e = new ArrayItr(new Object[0], 0, 0, 0);
        }

        ArrayItr(Object[] r3, int r4, int r5, int r6) {
            super(r5, r6);
            this.f36586c = r3;
            this.f36587d = r4;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        protected Object a(int r3) {
            return this.f36586c[this.f36587d + r3];
        }
    }

    private static class ConcatenatedIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator f36588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f36589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f36590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Deque f36591d;

        ConcatenatedIterator(Iterator r3) {
            this.f36589b = Iterators.m();
            this.f36590c = (Iterator) Preconditions.t(r3);
        }

        private Iterator b() {
        L2:
            Iterator r3 = this.f36590c;
            if (r3 != null) goto L5;
        L9:
            Deque r4 = this.f36591d;
            if (r4 == null) goto L14;
            if (r4.isEmpty() == true) goto L19;
            this.f36590c = (Iterator) this.f36591d.removeFirst();
            goto L2
        L19:
            return null;
        L14:
            return null;
        L5:
            if (r3.hasNext() == false) goto L9;
            return this.f36590c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
        L3:
            if (((Iterator) Preconditions.t(this.f36589b)).hasNext() == true) goto L19;
            Iterator r3 = b();
            this.f36590c = r3;
            if (r3 == null) goto L6;
            Iterator r4 = (Iterator) r3.next();
            this.f36589b = r4;
            if ((r4 instanceof ConcatenatedIterator) == false) goto L3;
            ConcatenatedIterator r5 = (ConcatenatedIterator) r4;
            this.f36589b = r5.f36589b;
            if (this.f36591d != null) goto L13;
            this.f36591d = new ArrayDeque();
        L13:
            this.f36591d.addFirst(this.f36590c);
            if (r5.f36591d != null) goto L16;
        L18:
            this.f36590c = r5.f36590c;
        L16:
            if (r5.f36591d.isEmpty() == true) goto L18;
            this.f36591d.addFirst((Iterator) r5.f36591d.removeLast());
            goto L16
        L6:
            return false;
        L19:
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext() == false) goto L7;
            Iterator r3 = this.f36589b;
            this.f36588a = r3;
            return r3.next();
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator r3 = this.f36588a;
            if (r3 == null) goto L7;
            r3.remove();
            this.f36588a = null;
            return;
        L7:
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
    }

    private static final enum EmptyModifiableIterator extends Enum<EmptyModifiableIterator> implements Iterator<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EmptyModifiableIterator f36592a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ EmptyModifiableIterator[] f36593b = null;

        static {
            f36592a = new EmptyModifiableIterator("INSTANCE", 0);
            f36593b = d();
        }

        private EmptyModifiableIterator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ EmptyModifiableIterator[] d() {
            return new EmptyModifiableIterator[]{f36592a};
        }

        public static EmptyModifiableIterator valueOf(String r3) {
            return (EmptyModifiableIterator) Enum.valueOf(EmptyModifiableIterator.class, r3);
        }

        public static EmptyModifiableIterator[] values() {
            return (EmptyModifiableIterator[]) f36593b.clone();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(false);
        }
    }

    private static class MergingIterator<T> extends UnmodifiableIterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue f36594a;

        public MergingIterator(Iterable r3, final Comparator r4) {
            this.f36594a = new PriorityQueue(2, new d(r4));
            Iterator<T> r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            Iterator r6 = (Iterator) r5.next();
            if (r6.hasNext() == false) goto L4;
            this.f36594a.add(Iterators.E(r6));
            goto L4
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ int a(Comparator r3, PeekingIterator r4, PeekingIterator r5) {
            return r3.compare(r4.peek(), r5.peek());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f36594a.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            PeekingIterator r3 = (PeekingIterator) this.f36594a.remove();
            Object r4 = r3.next();
            if (r3.hasNext() == false) goto L5;
            this.f36594a.add(r3);
        L5:
            return r4;
        }
    }

    private static class PeekingImpl<E> implements PeekingIterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f36595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f36596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f36597c;

        public PeekingImpl(Iterator r3) {
            this.f36595a = (Iterator) Preconditions.t(r3);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f36596b == false) goto L5;
            return true;
        L5:
            if (this.f36595a.hasNext() == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public Object next() {
            if (this.f36596b == false) goto L5;
            Object r3 = NullnessCasts.a(this.f36597c);
            this.f36596b = false;
            this.f36597c = null;
            return r3;
        L5:
            return this.f36595a.next();
        }

        @Override // com.google.common.collect.PeekingIterator
        public Object peek() {
            if (this.f36596b == true) goto L6;
            this.f36597c = this.f36595a.next();
            this.f36596b = true;
        L6:
            return NullnessCasts.a(this.f36597c);
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.A(!this.f36596b, "Can't remove after you've peeked at next");
            this.f36595a.remove();
        }
    }

    public static UnmodifiableIterator A(Iterable r3, Comparator r4) {
        Preconditions.u(r3, "iterators");
        Preconditions.u(r4, "comparator");
        return new MergingIterator(r3, r4);
    }

    public static UnmodifiableIterator B(Iterator r3, int r4) {
        return D(r3, r4, true);
    }

    public static UnmodifiableIterator C(Iterator r3, int r4) {
        return D(r3, r4, false);
    }

    private static UnmodifiableIterator D(final Iterator r3, final int r4, final boolean r5) {
        Preconditions.t(r3);
        if (r4 <= 0) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.d(r6);
        return new AnonymousClass4(r3, r4, r5);
    L5:
        r6 = false;
        goto L6
    }

    public static PeekingIterator E(Iterator r3) {
        if ((r3 instanceof PeekingImpl) == false) goto L7;
        return (PeekingImpl) r3;
    L7:
        return new PeekingImpl(r3);
    }

    static Object F(Iterator r3) {
        if (r3.hasNext() == false) goto L6;
        Object r4 = r3.next();
        r3.remove();
        return r4;
    L6:
        return null;
    }

    public static boolean G(Iterator r3, Collection r4) {
        Preconditions.t(r4);
        boolean r5 = false;
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r4.contains(r3.next()) == false) goto L4;
        r3.remove();
        r5 = true;
        goto L4
    L8:
        return r5;
    }

    public static boolean H(Iterator r3, Predicate r4) {
        Preconditions.t(r4);
        boolean r5 = false;
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r4.apply(r3.next()) == false) goto L4;
        r3.remove();
        r5 = true;
        goto L4
    L8:
        return r5;
    }

    public static boolean I(Iterator r3, Collection r4) {
        Preconditions.t(r4);
        boolean r5 = false;
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r4.contains(r3.next()) == true) goto L4;
        r3.remove();
        r5 = true;
        goto L4
    L8:
        return r5;
    }

    public static UnmodifiableIterator J(final Object r3) {
        return new AnonymousClass9(r3);
    }

    public static int K(Iterator r4) {
        long r3 = 0;
    L4:
        if (r4.hasNext() == false) goto L7;
        r4.next();
        r3 = r3 + 1;
        goto L4
    L7:
        return Ints.o(r3);
    }

    public static String L(Iterator r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append('[');
        boolean r5 = true;
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r5 == true) goto L7;
        r4.append(", ");
    L7:
        r4.append(r3.next());
        r5 = false;
        goto L4
    L8:
        r4.append(']');
        return r4.toString();
    }

    public static Iterator M(final Iterator r3, final Function r4) {
        Preconditions.t(r4);
        return new AnonymousClass6(r3, r4);
    }

    public static UnmodifiableIterator N(final Iterator r3) {
        Preconditions.t(r3);
        if ((r3 instanceof UnmodifiableIterator) == false) goto L7;
        return (UnmodifiableIterator) r3;
    L7:
        return new AnonymousClass1(r3);
    }

    public static boolean a(Collection r3, Iterator r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 | r3.add(r4.next());
        goto L4
    L6:
        return r5;
    }

    public static int b(Iterator r3, int r4) {
        Preconditions.t(r3);
        int r5 = 0;
        if (r4 < 0) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.e(r6, "numberToAdvance must be nonnegative");
    L7:
        if (r5 >= r4) goto L11;
        if (r3.hasNext() == false) goto L11;
        r3.next();
        r5 = r5 + 1;
    L11:
        return r5;
    L5:
        r6 = false;
        goto L6
    }

    public static boolean c(Iterator r3, Predicate r4) {
        if (y(r3, r4) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    static ListIterator d(Iterator r3) {
        return (ListIterator) r3;
    }

    static void e(Iterator r3) {
        Preconditions.t(r3);
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next();
        r3.remove();
        goto L4
    }

    public static Iterator f(Iterator r3) {
        return new ConcatenatedIterator(r3);
    }

    public static Iterator g(Iterator r3, Iterator r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        return f(h(new Iterator[]{r3, r4}));
    }

    private static Iterator h(final Iterator... r3) {
        return new AnonymousClass3(r3);
    }

    public static Iterator i(final Iterator r3) {
        Preconditions.t(r3);
        return new AnonymousClass8(r3);
    }

    public static boolean j(Iterator r3, Object r4) {
        if (r4 != null) goto L10;
    L5:
        if (r3.hasNext() == false) goto L14;
        if (r3.next() != null) goto L5;
        return true;
    L14:
        return false;
    L10:
        if (r3.hasNext() == false) goto L22;
        if (r4.equals(r3.next()) == false) goto L10;
        return true;
    L22:
        return false;
    }

    public static Iterator k(final Iterable r3) {
        Preconditions.t(r3);
        return new AnonymousClass2(r3);
    }

    public static boolean l(Iterator r3, Iterator r4) {
    L3:
        if (r3.hasNext() == false) goto L11;
        if (r4.hasNext() == false) goto L6;
        if (Objects.a(r3.next(), r4.next()) == true) goto L3;
        return false;
    L6:
        return false;
    L11:
        return !r4.hasNext();
    }

    static UnmodifiableIterator m() {
        return n();
    }

    static UnmodifiableListIterator n() {
        return ArrayItr.f36585e;
    }

    static Iterator o() {
        return EmptyModifiableIterator.f36592a;
    }

    public static UnmodifiableIterator p(final Iterator r3, final Predicate r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        return new AnonymousClass5(r3, r4);
    }

    public static Object q(Iterator r3, Predicate r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
    L4:
        if (r3.hasNext() == false) goto L9;
        Object r5 = r3.next();
        if (r4.apply(r5) == false) goto L4;
        return r5;
    L9:
        throw new NoSuchElementException();
    }

    public static Object r(Iterator r3, Predicate r4, Object r5) {
        Preconditions.t(r3);
        Preconditions.t(r4);
    L4:
        if (r3.hasNext() == false) goto L8;
        Object r6 = r3.next();
        if (r4.apply(r6) == false) goto L4;
        return r6;
    L8:
        return r5;
    }

    public static UnmodifiableIterator s(Object... r3) {
        return t(r3, 0, r3.length, 0);
    }

    static UnmodifiableListIterator t(Object[] r3, int r4, int r5, int r6) {
        if (r5 < 0) goto L4;
        boolean r7 = true;
    L5:
        Preconditions.d(r7);
        Preconditions.y(r4, r4 + r5, r3.length);
        Preconditions.w(r6, r5);
        if (r5 != 0) goto L10;
        return n();
    L10:
        return new ArrayItr(r3, r4, r5, r6);
    L4:
        r7 = false;
        goto L5
    }

    public static Object u(Iterator r3) {
    L2:
        Object r4 = r3.next();
        if (r3.hasNext() == true) goto L2;
        return r4;
    }

    public static Object v(Iterator r3, Object r4) {
        if (r3.hasNext() == true) goto L5;
        return r4;
    L5:
        return u(r3);
    }

    public static Object w(Iterator r3, Object r4) {
        if (r3.hasNext() == true) goto L5;
        return r4;
    L5:
        return r3.next();
    }

    public static Object x(Iterator r3) {
        Object r4 = r3.next();
        if (r3.hasNext() == true) goto L5;
        return r4;
    L5:
        StringBuilder r5 = new StringBuilder();
        r5.append("expected one element but was: <");
        r5.append(r4);
        int r6 = 0;
    L7:
        if (r6 >= 4) goto L12;
        if (r3.hasNext() == false) goto L12;
        r5.append(", ");
        r5.append(r3.next());
        r6 = r6 + 1;
    L12:
        if (r3.hasNext() == false) goto L14;
        r5.append(", ...");
    L14:
        r5.append('>');
        throw new IllegalArgumentException(r5.toString());
    }

    public static int y(Iterator r3, Predicate r4) {
        Preconditions.u(r4, "predicate");
        int r5 = 0;
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r4.apply(r3.next()) == true) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return -1;
    }

    public static Iterator z(final Iterator r3, final int r4) {
        Preconditions.t(r3);
        if (r4 < 0) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.e(r5, "limit is negative");
        return new AnonymousClass7(r4, r3);
    L5:
        r5 = false;
        goto L6
    }
}
