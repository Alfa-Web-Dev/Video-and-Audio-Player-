package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: com.google.common.base.Optional$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f35744a;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new C01721(this);
        }
    }

    Optional() {
    }

    public static Optional d() {
        return Absent.m();
    }

    public static Optional i(Object r3) {
        return new Present(Preconditions.t(r3));
    }

    public abstract Object g();

    public abstract boolean h();

    public abstract Object j(Object r3);

    public abstract Object k();
}
