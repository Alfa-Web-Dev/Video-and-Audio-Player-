package org.objectweb.asm.tree;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public class InsnList implements Iterable<AbstractInsnNode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f99627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractInsnNode f99628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractInsnNode f99629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    AbstractInsnNode[] f99630d;

    private final class InsnListIterator implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AbstractInsnNode f99631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        AbstractInsnNode f99632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AbstractInsnNode f99633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InsnList f99634d;

        InsnListIterator(InsnList r3, int r4) {
            this.f99634d = r3;
            if (r4 < 0) goto L16;
            if (r4 > r3.size()) goto L16;
            if (r4 != r3.size()) goto L10;
            this.f99631a = null;
            this.f99632b = r3.e();
            return;
        L10:
            AbstractInsnNode r5 = r3.d();
            int r6 = 0;
        L11:
            if (r6 >= r4) goto L13;
            r5 = r5.f99625b;
            r6 = r6 + 1;
            goto L11
        L13:
            this.f99631a = r5;
            this.f99632b = r5.f99624a;
            return;
        L16:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.ListIterator
        public void add(Object r4) {
            AbstractInsnNode r3 = this.f99631a;
            if (r3 == null) goto L5;
            this.f99634d.h(r3, (AbstractInsnNode) r4);
        L9:
            this.f99632b = (AbstractInsnNode) r4;
            this.f99633c = null;
            return;
        L5:
            AbstractInsnNode r5 = this.f99632b;
            if (r5 == null) goto L8;
            this.f99634d.g(r5, (AbstractInsnNode) r4);
            goto L9
        L8:
            this.f99634d.a((AbstractInsnNode) r4);
            goto L9
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.f99631a == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.f99632b == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            AbstractInsnNode r3 = this.f99631a;
            if (r3 == null) goto L7;
            this.f99632b = r3;
            this.f99631a = r3.f99625b;
            this.f99633c = r3;
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            if (this.f99631a == null) goto L5;
            InsnList r3 = this.f99634d;
            if (r3.f99630d != null) goto L10;
            r3.f99630d = r3.p();
        L10:
            return this.f99631a.f99626c;
        L5:
            return this.f99634d.size();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            AbstractInsnNode r3 = this.f99632b;
            if (r3 == null) goto L7;
            this.f99631a = r3;
            this.f99632b = r3.f99624a;
            this.f99633c = r3;
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            if (this.f99632b != null) goto L6;
            return -1;
        L6:
            InsnList r3 = this.f99634d;
            if (r3.f99630d != null) goto L10;
            r3.f99630d = r3.p();
        L10:
            return this.f99632b.f99626c;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            AbstractInsnNode r3 = this.f99633c;
            if (r3 == null) goto L11;
            AbstractInsnNode r4 = this.f99631a;
            if (r3 != r4) goto L7;
            this.f99631a = r4.f99625b;
        L8:
            this.f99634d.l(r3);
            this.f99633c = null;
            return;
        L7:
            this.f99632b = this.f99632b.f99624a;
            goto L8
        L11:
            throw new IllegalStateException();
        }

        @Override // java.util.ListIterator
        public void set(Object r3) {
            AbstractInsnNode r4 = this.f99633c;
            if (r4 == null) goto L11;
            AbstractInsnNode r5 = (AbstractInsnNode) r3;
            this.f99634d.o(r4, r5);
            if (this.f99633c != this.f99632b) goto L8;
            this.f99632b = r5;
            return;
        L8:
            this.f99631a = r5;
            return;
        L11:
            throw new IllegalStateException();
        }
    }

    public void a(AbstractInsnNode r3) {
        this.f99627a++;
        AbstractInsnNode r4 = this.f99629c;
        if (r4 != null) goto L5;
        this.f99628b = r3;
        this.f99629c = r3;
    L6:
        this.f99629c = r3;
        this.f99630d = null;
        r3.f99626c = 0;
        return;
    L5:
        r4.f99625b = r3;
        r3.f99624a = r4;
        goto L6
    }

    public AbstractInsnNode d() {
        return this.f99628b;
    }

    public AbstractInsnNode e() {
        return this.f99629c;
    }

    public int f(AbstractInsnNode r3) {
        if (this.f99630d != null) goto L6;
        this.f99630d = p();
    L6:
        return r3.f99626c;
    }

    public void g(AbstractInsnNode r3, AbstractInsnNode r4) {
        this.f99627a++;
        AbstractInsnNode r5 = r3.f99625b;
        if (r5 != null) goto L5;
        this.f99629c = r4;
    L6:
        r3.f99625b = r4;
        r4.f99625b = r5;
        r4.f99624a = r3;
        this.f99630d = null;
        r4.f99626c = 0;
        return;
    L5:
        r5.f99624a = r4;
        goto L6
    }

    public void h(AbstractInsnNode r3, AbstractInsnNode r4) {
        this.f99627a++;
        AbstractInsnNode r5 = r3.f99624a;
        if (r5 != null) goto L5;
        this.f99628b = r4;
    L6:
        r3.f99624a = r4;
        r4.f99625b = r3;
        r4.f99624a = r5;
        this.f99630d = null;
        r4.f99626c = 0;
        return;
    L5:
        r5.f99625b = r4;
        goto L6
    }

    public ListIterator i() {
        return k(0);
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<AbstractInsnNode> iterator() {
        return i();
    }

    public ListIterator k(int r3) {
        return new InsnListIterator(this, r3);
    }

    public void l(AbstractInsnNode r4) {
        this.f99627a--;
        AbstractInsnNode r3 = r4.f99625b;
        AbstractInsnNode r5 = r4.f99624a;
        if (r3 != null) goto L7;
        if (r5 != null) goto L6;
        this.f99628b = null;
        this.f99629c = null;
    L10:
        this.f99630d = null;
        r4.f99626c = -1;
        r4.f99624a = null;
        r4.f99625b = null;
        return;
    L6:
        r5.f99625b = null;
        this.f99629c = r5;
        goto L10
    L7:
        if (r5 != null) goto L9;
        this.f99628b = r3;
        r3.f99624a = null;
        goto L10
    L9:
        r5.f99625b = r3;
        r3.f99624a = r5;
        goto L10
    }

    public void o(AbstractInsnNode r3, AbstractInsnNode r4) {
        AbstractInsnNode r5 = r3.f99625b;
        r4.f99625b = r5;
        if (r5 == null) goto L5;
        r5.f99624a = r4;
    L6:
        AbstractInsnNode r6 = r3.f99624a;
        r4.f99624a = r6;
        if (r6 == null) goto L9;
        r6.f99625b = r4;
    L10:
        AbstractInsnNode[] r7 = this.f99630d;
        if (r7 == null) goto L13;
        int r8 = r3.f99626c;
        r7[r8] = r4;
        r4.f99626c = r8;
    L14:
        r3.f99626c = -1;
        r3.f99624a = null;
        r3.f99625b = null;
        return;
    L13:
        r4.f99626c = 0;
        goto L14
    L9:
        this.f99628b = r4;
        goto L10
    L5:
        this.f99629c = r4;
        goto L6
    }

    public AbstractInsnNode[] p() {
        AbstractInsnNode r3 = this.f99628b;
        AbstractInsnNode[] r4 = new AbstractInsnNode[this.f99627a];
        int r5 = 0;
    L3:
        if (r3 == null) goto L5;
        r4[r5] = r3;
        r3.f99626c = r5;
        r3 = r3.f99625b;
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public int size() {
        return this.f99627a;
    }
}
