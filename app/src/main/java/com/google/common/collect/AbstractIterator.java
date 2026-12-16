package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class AbstractIterator<T> extends UnmodifiableIterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f36090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f36091b;

    /* JADX INFO: renamed from: com.google.common.collect.AbstractIterator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36092a = null;

        static {
            int[] r3 = new int[State.values().length];
            f36092a = r3;
            r3[State.f36095c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f36092a[State.f36093a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f36093a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f36094b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f36095c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f36096d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ State[] f36097e = null;

        static {
            f36093a = new State("READY", 0);
            f36094b = new State("NOT_READY", 1);
            f36095c = new State("DONE", 2);
            f36096d = new State("FAILED", 3);
            f36097e = d();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ State[] d() {
            return new State[]{f36093a, f36094b, f36095c, f36096d};
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f36097e.clone();
        }
    }

    protected AbstractIterator() {
        this.f36090a = State.f36094b;
    }

    private boolean d() {
        this.f36090a = State.f36096d;
        this.f36091b = b();
        if (this.f36090a == State.f36095c) goto L6;
        this.f36090a = State.f36093a;
        return true;
    L6:
        return false;
    }

    protected abstract Object b();

    protected final Object c() {
        this.f36090a = State.f36095c;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f36090a == State.f36096d) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        int r4 = AnonymousClass1.f36092a[this.f36090a.ordinal()];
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
        this.f36090a = State.f36094b;
        Object r3 = NullnessCasts.a(this.f36091b);
        this.f36091b = null;
        return r3;
    L7:
        throw new NoSuchElementException();
    }
}
