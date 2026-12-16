package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Equivalence<T> {

    /* JADX INFO: renamed from: com.google.common.base.Equivalence$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Equals extends Equivalence<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Equals f35699a = null;
        private static final long serialVersionUID = 1;

        static {
            f35699a = new Equals();
        }

        Equals() {
        }

        private Object readResolve() {
            return f35699a;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean a(Object r3, Object r4) {
            return r3.equals(r4);
        }

        @Override // com.google.common.base.Equivalence
        protected int b(Object r3) {
            return r3.hashCode();
        }
    }

    private static final class EquivalentToPredicate<T> implements Predicate<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Equivalence f35700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f35701b;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return this.f35700a.f(r3, this.f35701b);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof EquivalentToPredicate) == false) goto L12;
            EquivalentToPredicate r6 = (EquivalentToPredicate) r5;
            if (this.f35700a.equals(r6.f35700a) == false) goto L12;
            if (Objects.a(this.f35701b, r6.f35701b) == false) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return Objects.b(new Object[]{this.f35700a, this.f35701b});
        }

        public String toString() {
            return this.f35700a + ".equivalentTo(" + this.f35701b + ")";
        }
    }

    static final class Identity extends Equivalence<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Identity f35702a = null;
        private static final long serialVersionUID = 1;

        static {
            f35702a = new Identity();
        }

        Identity() {
        }

        private Object readResolve() {
            return f35702a;
        }

        @Override // com.google.common.base.Equivalence
        protected boolean a(Object r3, Object r4) {
            return false;
        }

        @Override // com.google.common.base.Equivalence
        protected int b(Object r3) {
            return System.identityHashCode(r3);
        }
    }

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Equivalence f35703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f35704b;

        public boolean equals(Object r3) {
            if (r3 != this) goto L6;
            return true;
        L6:
            if ((r3 instanceof Wrapper) == false) goto L11;
            Wrapper r4 = (Wrapper) r3;
            if (this.f35703a.equals(r4.f35703a) == true) goto L10;
            return false;
        L10:
            return this.f35703a.f(this.f35704b, r4.f35704b);
        L11:
            return false;
        }

        public int hashCode() {
            return this.f35703a.g(this.f35704b);
        }

        public String toString() {
            return this.f35703a + ".wrap(" + this.f35704b + ")";
        }
    }

    protected Equivalence() {
    }

    public static Equivalence d() {
        return Equals.f35699a;
    }

    public static Equivalence h() {
        return Identity.f35702a;
    }

    protected abstract boolean a(Object r3, Object r4);

    protected abstract int b(Object r3);

    public final boolean f(Object r3, Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (r3 == null) goto L10;
        if (r4 != null) goto L9;
        return false;
    L9:
        return a(r3, r4);
    L10:
        return false;
    }

    public final int g(Object r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return b(r3);
    }
}
