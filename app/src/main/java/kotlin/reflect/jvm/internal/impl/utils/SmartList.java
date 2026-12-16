package kotlin.reflect.jvm.internal.impl.utils;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f90642b;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.utils.SmartList$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class EmptyIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EmptyIterator f90643a = null;

        static {
            f90643a = new EmptyIterator();
        }

        private EmptyIterator() {
        }

        public static EmptyIterator b() {
            return f90643a;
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
            throw new IllegalStateException();
        }
    }

    private class SingletonIterator extends SingletonIteratorBase<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SmartList f90645c;

        public SingletonIterator(SmartList r3) {
            this.f90645c = r3;
            super(null);
            this.f90644b = SmartList.e(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.SingletonIteratorBase
        protected void b() {
            if (SmartList.g(this.f90645c) != this.f90644b) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException("ModCount: " + SmartList.h(this.f90645c) + "; expected: " + this.f90644b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.SingletonIteratorBase
        protected Object c() {
            return SmartList.f(this.f90645c);
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            this.f90645c.clear();
        }
    }

    private static abstract class SingletonIteratorBase<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f90646a;

        private SingletonIteratorBase() {
        }

        protected abstract void b();

        protected abstract Object c();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f90646a;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f90646a == true) goto L7;
            this.f90646a = true;
            b();
            return c();
        L7:
            throw new NoSuchElementException();
        }

        /* synthetic */ SingletonIteratorBase(AnonymousClass1 r3) {
            this();
        }
    }

    public SmartList() {
    }

    private static /* synthetic */ void d(int r10) {
        if (r10 == 2) goto L9;
        if (r10 == 3) goto L9;
        if (r10 == 5) goto L9;
        if (r10 == 6) goto L9;
        if (r10 == 7) goto L9;
        String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L10:
        if (r10 == 2) goto L16;
        if (r10 == 3) goto L16;
        if (r10 == 5) goto L16;
        if (r10 == 6) goto L16;
        if (r10 == 7) goto L16;
        int r6 = 3;
    L17:
        Object[] r7 = new Object[r6];
        switch(r10) {
            case 2: goto L21;
            case 3: goto L21;
            case 4: goto L20;
            case 5: goto L21;
            case 6: goto L21;
            case 7: goto L21;
            default: goto L19;
        };
    L19:
        r7[0] = "elements";
    L23:
        if (r10 == 2) goto L30;
        if (r10 == 3) goto L30;
        if (r10 == 5) goto L29;
        if (r10 == 6) goto L29;
        if (r10 == 7) goto L29;
        r7[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
    L31:
        switch(r10) {
            case 2: goto L34;
            case 3: goto L34;
            case 4: goto L33;
            case 5: goto L34;
            case 6: goto L34;
            case 7: goto L34;
            default: goto L32;
        };
    L32:
        r7[2] = "<init>";
        goto L34
    L33:
        r7[2] = "toArray";
    L34:
        String r8 = String.format(r5, r7);
        if (r10 == 2) goto L42;
        if (r10 == 3) goto L42;
        if (r10 == 5) goto L42;
        if (r10 == 6) goto L42;
        if (r10 == 7) goto L42;
        throw new IllegalArgumentException(r8);
    L42:
        throw new IllegalStateException(r8);
    L29:
        r7[1] = "toArray";
    L30:
        r7[1] = "iterator";
        goto L31
    L20:
        r7[0] = "a";
        goto L23
    L21:
        r7[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
    L16:
        r6 = 2;
    L9:
        r5 = "@NotNull method %s.%s must not return null";
        goto L10
    }

    static /* synthetic */ int e(SmartList r3) {
        return ((AbstractList) r3).modCount;
    }

    static /* synthetic */ Object f(SmartList r3) {
        return r3.f90642b;
    }

    static /* synthetic */ int g(SmartList r3) {
        return ((AbstractList) r3).modCount;
    }

    static /* synthetic */ int h(SmartList r3) {
        return ((AbstractList) r3).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r6) {
        int r3 = this.f90641a;
        if (r3 != 0) goto L5;
        this.f90642b = r6;
    L14:
        this.f90641a++;
        ((AbstractList) this).modCount++;
        return true;
    L5:
        if (r3 != 1) goto L7;
        this.f90642b = new Object[]{this.f90642b, r6};
        goto L14
    L7:
        Object[] r4 = (Object[]) this.f90642b;
        int r5 = r4.length;
        if (r3 < r5) goto L13;
        int r7 = ((r5 * 3) / 2) + 1;
        int r8 = r3 + 1;
        if (r7 >= r8) goto L12;
        r7 = r8;
    L12:
        Object[] r9 = new Object[r7];
        this.f90642b = r9;
        System.arraycopy(r4, 0, r9, 0, r5);
        r4 = r9;
    L13:
        r4[this.f90641a] = r6;
        goto L14
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f90642b = null;
        this.f90641a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int r4) {
        if (r4 < 0) goto L12;
        int r3 = this.f90641a;
        if (r4 >= r3) goto L12;
        if (r3 != 1) goto L10;
        return this.f90642b;
    L10:
        return ((Object[]) this.f90642b)[r4];
    L12:
        throw new IndexOutOfBoundsException("Index: " + r4 + ", Size: " + this.f90641a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        int r3 = this.f90641a;
        if (r3 != 0) goto L9;
        EmptyIterator r4 = EmptyIterator.b();
        if (r4 != null) goto L7;
        d(2);
    L7:
        return r4;
    L9:
        if (r3 == 1) goto L11;
        Iterator<E> r5 = super.iterator();
        if (r5 != null) goto L15;
        d(3);
    L15:
        return r5;
    L11:
        return new SingletonIterator(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int r7) {
        if (r7 < 0) goto L19;
        int r3 = this.f90641a;
        if (r7 >= r3) goto L19;
        if (r3 != 1) goto L8;
        Object r8 = this.f90642b;
        this.f90642b = null;
    L16:
        this.f90641a--;
        ((AbstractList) this).modCount++;
        return r8;
    L8:
        Object[] r4 = (Object[]) this.f90642b;
        Object r5 = r4[r7];
        if (r3 != 2) goto L11;
        this.f90642b = r4[1 - r7];
    L15:
        r8 = r5;
        goto L16
    L11:
        int r6 = (r3 - r7) - 1;
        if (r6 <= 0) goto L14;
        System.arraycopy(r4, r7 + 1, r4, r7, r6);
    L14:
        r4[this.f90641a - 1] = null;
    L19:
        throw new IndexOutOfBoundsException("Index: " + r7 + ", Size: " + this.f90641a);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        if (r3 < 0) goto L12;
        int r5 = this.f90641a;
        if (r3 >= r5) goto L12;
        if (r5 != 1) goto L9;
        Object r6 = this.f90642b;
        this.f90642b = r4;
        return r6;
    L9:
        Object[] r7 = (Object[]) this.f90642b;
        Object r8 = r7[r3];
        r7[r3] = r4;
        return r8;
    L12:
        throw new IndexOutOfBoundsException("Index: " + r3 + ", Size: " + this.f90641a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f90641a;
    }

    @Override // java.util.List
    public void sort(Comparator r4) {
        int r3 = this.f90641a;
        if (r3 < 2) goto L6;
        Arrays.sort((Object[]) this.f90642b, 0, r3, r4);
        return;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] r5) {
        if (r5 != null) goto L4;
        d(4);
    L4:
        int r3 = r5.length;
        int r4 = this.f90641a;
        if (r4 != 1) goto L10;
        if (r3 == 0) goto L8;
        r5[0] = this.f90642b;
    L17:
        int r6 = this.f90641a;
        if (r3 <= r6) goto L20;
        r5[r6] = null;
    L20:
        return r5;
    L8:
        Object[] r7 = (Object[]) Array.newInstance(r5.getClass().getComponentType(), 1);
        r7[0] = this.f90642b;
        return r7;
    L10:
        if (r3 >= r4) goto L15;
        Object[] r8 = Arrays.copyOf((Object[]) this.f90642b, r4, r5.getClass());
        if (r8 != null) goto L14;
        d(6);
    L14:
        return r8;
    L15:
        if (r4 == 0) goto L17;
        System.arraycopy(this.f90642b, 0, r5, 0, r4);
        goto L17
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r6, Object r7) {
        if (r6 < 0) goto L19;
        int r3 = this.f90641a;
        if (r6 > r3) goto L19;
        if (r3 != 0) goto L8;
        this.f90642b = r7;
    L16:
        this.f90641a++;
        ((AbstractList) this).modCount++;
        return;
    L8:
        if (r3 != 1) goto L11;
        if (r6 != 0) goto L11;
        this.f90642b = new Object[]{r7, this.f90642b};
    L11:
        Object[] r4 = new Object[r3 + 1];
        if (r3 != 1) goto L14;
        r4[0] = this.f90642b;
    L15:
        r4[r6] = r7;
        this.f90642b = r4;
        goto L16
    L14:
        Object[] r5 = (Object[]) this.f90642b;
        System.arraycopy(r5, 0, r4, 0, r6);
        System.arraycopy(r5, r6, r4, r6 + 1, this.f90641a - r6);
    L19:
        throw new IndexOutOfBoundsException("Index: " + r6 + ", Size: " + this.f90641a);
    }
}
