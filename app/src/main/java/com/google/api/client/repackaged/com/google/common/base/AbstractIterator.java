package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
abstract class AbstractIterator<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f35341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f35342b;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.AbstractIterator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35343a = null;

        static {
            int[] r3 = new int[State.values().length];
            f35343a = r3;
            r3[State.f35346c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f35343a[State.f35344a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f35344a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f35345b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f35346c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f35347d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ State[] f35348e = null;

        static {
            State r3 = new State("READY", 0);
            f35344a = r3;
            State r4 = new State("NOT_READY", 1);
            f35345b = r4;
            State r5 = new State("DONE", 2);
            f35346c = r5;
            State r6 = new State("FAILED", 3);
            f35347d = r6;
            f35348e = new State[]{r3, r4, r5, r6};
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f35348e.clone();
        }
    }

    protected AbstractIterator() {
        this.f35341a = State.f35345b;
    }

    private boolean d() {
        this.f35341a = State.f35347d;
        this.f35342b = b();
        if (this.f35341a == State.f35346c) goto L6;
        this.f35341a = State.f35344a;
        return true;
    L6:
        return false;
    }

    protected abstract Object b();

    protected final Object c() {
        this.f35341a = State.f35346c;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f35341a == State.f35347d) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.j(r3);
        int r4 = AnonymousClass1.f35343a[this.f35341a.ordinal()];
        if (r4 != 1) goto L9;
        return false;
    L9:
        if (r4 != 2) goto L11;
        return true;
    L11:
        return d();
    L5:
        r3 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.f35341a = State.f35345b;
        Object r3 = this.f35342b;
        this.f35342b = null;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
