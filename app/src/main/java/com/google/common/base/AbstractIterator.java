package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractIterator<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f35632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f35633b;

    /* JADX INFO: renamed from: com.google.common.base.AbstractIterator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35634a = null;

        static {
            int[] r3 = new int[State.values().length];
            f35634a = r3;
            r3[State.f35637c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f35634a[State.f35635a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f35635a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f35636b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f35637c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f35638d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ State[] f35639e = null;

        static {
            f35635a = new State("READY", 0);
            f35636b = new State("NOT_READY", 1);
            f35637c = new State("DONE", 2);
            f35638d = new State("FAILED", 3);
            f35639e = d();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ State[] d() {
            return new State[]{f35635a, f35636b, f35637c, f35638d};
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f35639e.clone();
        }
    }

    protected AbstractIterator() {
        this.f35632a = State.f35636b;
    }

    private boolean d() {
        this.f35632a = State.f35638d;
        this.f35633b = b();
        if (this.f35632a == State.f35637c) goto L6;
        this.f35632a = State.f35635a;
        return true;
    L6:
        return false;
    }

    protected abstract Object b();

    protected final Object c() {
        this.f35632a = State.f35637c;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f35632a == State.f35638d) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        int r4 = AnonymousClass1.f35634a[this.f35632a.ordinal()];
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
        this.f35632a = State.f35636b;
        Object r3 = NullnessCasts.a(this.f35633b);
        this.f35633b = null;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
