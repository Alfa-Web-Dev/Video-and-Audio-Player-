package org.jacoco.agent.rt.internal_8ff85ea.asm.tree;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public class InsnList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractInsnNode f98785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractInsnNode f98786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    AbstractInsnNode[] f98787d;

    private final class InsnListIterator implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AbstractInsnNode f98788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        AbstractInsnNode f98789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AbstractInsnNode f98790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InsnList f98791d;

        @Override // java.util.ListIterator
        public void add(Object r4) {
            AbstractInsnNode r3 = this.f98788a;
            if (r3 == null) goto L5;
            this.f98791d.d(r3, (AbstractInsnNode) r4);
        L9:
            this.f98789b = (AbstractInsnNode) r4;
            this.f98790c = null;
            return;
        L5:
            AbstractInsnNode r5 = this.f98789b;
            if (r5 == null) goto L8;
            this.f98791d.c(r5, (AbstractInsnNode) r4);
            goto L9
        L8:
            this.f98791d.a((AbstractInsnNode) r4);
            goto L9
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.f98788a == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.f98789b == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            AbstractInsnNode r3 = this.f98788a;
            if (r3 == null) goto L7;
            this.f98789b = r3;
            this.f98788a = r3.f98782b;
            this.f98790c = r3;
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            if (this.f98788a == null) goto L5;
            InsnList r3 = this.f98791d;
            if (r3.f98787d != null) goto L10;
            r3.f98787d = r3.h();
        L10:
            return this.f98788a.f98783c;
        L5:
            return this.f98791d.g();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            AbstractInsnNode r3 = this.f98789b;
            this.f98788a = r3;
            this.f98789b = r3.f98781a;
            this.f98790c = r3;
            return r3;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            if (this.f98789b != null) goto L6;
            return -1;
        L6:
            InsnList r3 = this.f98791d;
            if (r3.f98787d != null) goto L10;
            r3.f98787d = r3.h();
        L10:
            return this.f98789b.f98783c;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            AbstractInsnNode r3 = this.f98790c;
            if (r3 == null) goto L11;
            AbstractInsnNode r4 = this.f98788a;
            if (r3 != r4) goto L7;
            this.f98788a = r4.f98782b;
        L8:
            this.f98791d.e(r3);
            this.f98790c = null;
            return;
        L7:
            this.f98789b = this.f98789b.f98781a;
            goto L8
        L11:
            throw new IllegalStateException();
        }

        @Override // java.util.ListIterator
        public void set(Object r3) {
            AbstractInsnNode r4 = this.f98790c;
            if (r4 == null) goto L11;
            AbstractInsnNode r5 = (AbstractInsnNode) r3;
            this.f98791d.f(r4, r5);
            if (this.f98790c != this.f98789b) goto L8;
            this.f98789b = r5;
            return;
        L8:
            this.f98788a = r5;
            return;
        L11:
            throw new IllegalStateException();
        }
    }

    public void a(AbstractInsnNode r3) {
        this.f98784a++;
        AbstractInsnNode r4 = this.f98786c;
        if (r4 != null) goto L5;
        this.f98785b = r3;
        this.f98786c = r3;
    L6:
        this.f98786c = r3;
        this.f98787d = null;
        r3.f98783c = 0;
        return;
    L5:
        r4.f98782b = r3;
        r3.f98781a = r4;
        goto L6
    }

    public int b(AbstractInsnNode r3) {
        if (this.f98787d != null) goto L6;
        this.f98787d = h();
    L6:
        return r3.f98783c;
    }

    public void c(AbstractInsnNode r3, AbstractInsnNode r4) {
        this.f98784a++;
        AbstractInsnNode r5 = r3.f98782b;
        if (r5 != null) goto L5;
        this.f98786c = r4;
    L6:
        r3.f98782b = r4;
        r4.f98782b = r5;
        r4.f98781a = r3;
        this.f98787d = null;
        r4.f98783c = 0;
        return;
    L5:
        r5.f98781a = r4;
        goto L6
    }

    public void d(AbstractInsnNode r3, AbstractInsnNode r4) {
        this.f98784a++;
        AbstractInsnNode r5 = r3.f98781a;
        if (r5 != null) goto L5;
        this.f98785b = r4;
    L6:
        r3.f98781a = r4;
        r4.f98782b = r3;
        r4.f98781a = r5;
        this.f98787d = null;
        r4.f98783c = 0;
        return;
    L5:
        r5.f98782b = r4;
        goto L6
    }

    public void e(AbstractInsnNode r4) {
        this.f98784a--;
        AbstractInsnNode r3 = r4.f98782b;
        AbstractInsnNode r5 = r4.f98781a;
        if (r3 != null) goto L7;
        if (r5 != null) goto L6;
        this.f98785b = null;
        this.f98786c = null;
    L10:
        this.f98787d = null;
        r4.f98783c = -1;
        r4.f98781a = null;
        r4.f98782b = null;
        return;
    L6:
        r5.f98782b = null;
        this.f98786c = r5;
        goto L10
    L7:
        if (r5 != null) goto L9;
        this.f98785b = r3;
        r3.f98781a = null;
        goto L10
    L9:
        r5.f98782b = r3;
        r3.f98781a = r5;
        goto L10
    }

    public void f(AbstractInsnNode r3, AbstractInsnNode r4) {
        AbstractInsnNode r5 = r3.f98782b;
        r4.f98782b = r5;
        if (r5 == null) goto L5;
        r5.f98781a = r4;
    L6:
        AbstractInsnNode r6 = r3.f98781a;
        r4.f98781a = r6;
        if (r6 == null) goto L9;
        r6.f98782b = r4;
    L10:
        AbstractInsnNode[] r7 = this.f98787d;
        if (r7 == null) goto L13;
        int r8 = r3.f98783c;
        r7[r8] = r4;
        r4.f98783c = r8;
    L14:
        r3.f98783c = -1;
        r3.f98781a = null;
        r3.f98782b = null;
        return;
    L13:
        r4.f98783c = 0;
        goto L14
    L9:
        this.f98785b = r4;
        goto L10
    L5:
        this.f98786c = r4;
        goto L6
    }

    public int g() {
        return this.f98784a;
    }

    public AbstractInsnNode[] h() {
        AbstractInsnNode r3 = this.f98785b;
        AbstractInsnNode[] r4 = new AbstractInsnNode[this.f98784a];
        int r5 = 0;
    L3:
        if (r3 == null) goto L5;
        r4[r5] = r3;
        r3.f98783c = r5;
        r3 = r3.f98782b;
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }
}
