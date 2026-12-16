package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Predicates {

    /* JADX INFO: renamed from: com.google.common.base.Predicates$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class AndPredicate<T> implements Predicate<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f35750a;

        /* synthetic */ AndPredicate(List r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r4) {
            int r3 = 0;
        L4:
            if (r3 >= this.f35750a.size()) goto L9;
            if (((Predicate) this.f35750a.get(r3)).apply(r4) == false) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return false;
        L9:
            return true;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof AndPredicate) == true) goto L5;
            return false;
        L5:
            return this.f35750a.equals(((AndPredicate) r3).f35750a);
        }

        public int hashCode() {
            return this.f35750a.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.a("and", this.f35750a);
        }

        private AndPredicate(List r3) {
            this.f35750a = r3;
        }
    }

    private static class CompositionPredicate<A, B> implements Predicate<A>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Predicate f35751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Function f35752b;

        /* synthetic */ CompositionPredicate(Predicate r3, Function r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return this.f35751a.apply(this.f35752b.apply(r3));
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r4) {
            if ((r4 instanceof CompositionPredicate) == false) goto L10;
            CompositionPredicate r5 = (CompositionPredicate) r4;
            if (this.f35752b.equals(r5.f35752b) == false) goto L10;
            if (this.f35751a.equals(r5.f35751a) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f35752b.hashCode() ^ this.f35751a.hashCode();
        }

        public String toString() {
            return this.f35751a + "(" + this.f35752b + ")";
        }

        private CompositionPredicate(Predicate r3, Function r4) {
            this.f35751a = (Predicate) Preconditions.t(r3);
            this.f35752b = (Function) Preconditions.t(r4);
        }
    }

    @J2ktIncompatible
    @GwtIncompatible
    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            return "Predicates.containsPattern(" + this.f35753a.g() + ")";
        }
    }

    @GwtIncompatible
    @J2ktIncompatible
    private static class ContainsPatternPredicate implements Predicate<CharSequence>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CommonPattern f35753a;

        public boolean a(CharSequence r3) {
            return this.f35753a.f(r3).b();
        }

        @Override // com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return a((CharSequence) r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r4) {
            if ((r4 instanceof ContainsPatternPredicate) == false) goto L10;
            ContainsPatternPredicate r5 = (ContainsPatternPredicate) r4;
            if (Objects.a(this.f35753a.g(), r5.f35753a.g()) == false) goto L10;
            if (this.f35753a.d() != r5.f35753a.d()) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return Objects.b(new Object[]{this.f35753a.g(), Integer.valueOf(this.f35753a.d())});
        }

        public String toString() {
            return "Predicates.contains(" + MoreObjects.c(this.f35753a).d("pattern", this.f35753a.g()).b("pattern.flags", this.f35753a.d()).toString() + ")";
        }
    }

    private static class InPredicate<T> implements Predicate<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection f35754a;

        /* synthetic */ InPredicate(Collection r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return this.f35754a.contains(r3);
        L4:
            return false;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof InPredicate) == true) goto L5;
            return false;
        L5:
            return this.f35754a.equals(((InPredicate) r3).f35754a);
        }

        public int hashCode() {
            return this.f35754a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f35754a + ")";
        }

        private InPredicate(Collection r3) {
            this.f35754a = (Collection) Preconditions.t(r3);
        }
    }

    @GwtIncompatible
    private static class InstanceOfPredicate<T> implements Predicate<T>, Serializable {

        @J2ktIncompatible
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f35755a;

        /* synthetic */ InstanceOfPredicate(Class r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return this.f35755a.isInstance(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof InstanceOfPredicate) == true) goto L5;
        L8:
            return false;
        L5:
            if (this.f35755a != ((InstanceOfPredicate) r3).f35755a) goto L8;
            return true;
        }

        public int hashCode() {
            return this.f35755a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.f35755a.getName() + ")";
        }

        private InstanceOfPredicate(Class r3) {
            this.f35755a = (Class) Preconditions.t(r3);
        }
    }

    private static class IsEqualToPredicate implements Predicate<Object>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f35756a;

        /* synthetic */ IsEqualToPredicate(Object r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return this.f35756a.equals(r3);
        }

        Predicate d() {
            return this;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof IsEqualToPredicate) == true) goto L5;
            return false;
        L5:
            return this.f35756a.equals(((IsEqualToPredicate) r3).f35756a);
        }

        public int hashCode() {
            return this.f35756a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.f35756a + ")";
        }

        private IsEqualToPredicate(Object r3) {
            this.f35756a = r3;
        }
    }

    private static class NotPredicate<T> implements Predicate<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Predicate f35757a;

        NotPredicate(Predicate r3) {
            this.f35757a = (Predicate) Preconditions.t(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return !this.f35757a.apply(r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof NotPredicate) == true) goto L5;
            return false;
        L5:
            return this.f35757a.equals(((NotPredicate) r3).f35757a);
        }

        public int hashCode() {
            return ~this.f35757a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.f35757a + ")";
        }
    }

    static abstract enum ObjectPredicate extends Enum<ObjectPredicate> implements Predicate<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ObjectPredicate f35758a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ObjectPredicate f35759b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ObjectPredicate f35760c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ObjectPredicate f35761d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ ObjectPredicate[] f35762e = null;

        static {
            final String r3 = "ALWAYS_TRUE";
            final int r4 = 0;
            f35758a = new AnonymousClass1(r3, r4);
            final String r5 = "ALWAYS_FALSE";
            final int r6 = 1;
            f35759b = new AnonymousClass2(r5, r6);
            final String r7 = "IS_NULL";
            final int r8 = 2;
            f35760c = new AnonymousClass3(r7, r8);
            final String r9 = "NOT_NULL";
            final int r10 = 3;
            f35761d = new AnonymousClass4(r9, r10);
            f35762e = d();
        }

        private ObjectPredicate(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ObjectPredicate[] d() {
            return new ObjectPredicate[]{f35758a, f35759b, f35760c, f35761d};
        }

        public static ObjectPredicate valueOf(String r3) {
            return (ObjectPredicate) Enum.valueOf(ObjectPredicate.class, r3);
        }

        public static ObjectPredicate[] values() {
            return (ObjectPredicate[]) f35762e.clone();
        }

        Predicate h() {
            return this;
        }

        /* synthetic */ ObjectPredicate(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    private static class OrPredicate<T> implements Predicate<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f35763a;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r4) {
            int r3 = 0;
        L4:
            if (r3 >= this.f35763a.size()) goto L10;
            if (((Predicate) this.f35763a.get(r3)).apply(r4) == true) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof OrPredicate) == true) goto L5;
            return false;
        L5:
            return this.f35763a.equals(((OrPredicate) r3).f35763a);
        }

        public int hashCode() {
            return this.f35763a.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.a("or", this.f35763a);
        }
    }

    @GwtIncompatible
    @J2ktIncompatible
    private static class SubtypeOfPredicate implements Predicate<Class<?>>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f35764a;

        public boolean a(Class r3) {
            return this.f35764a.isAssignableFrom(r3);
        }

        @Override // com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return a((Class) r3);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object r3) {
            if ((r3 instanceof SubtypeOfPredicate) == true) goto L5;
        L8:
            return false;
        L5:
            if (this.f35764a != ((SubtypeOfPredicate) r3).f35764a) goto L8;
            return true;
        }

        public int hashCode() {
            return this.f35764a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.f35764a.getName() + ")";
        }
    }

    static /* synthetic */ String a(String r3, Iterable r4) {
        return k(r3, r4);
    }

    public static Predicate b() {
        return ObjectPredicate.f35758a.h();
    }

    public static Predicate c(Predicate r3, Predicate r4) {
        return new AndPredicate(d((Predicate) Preconditions.t(r3), (Predicate) Preconditions.t(r4)), null);
    }

    private static List d(Predicate r3, Predicate r4) {
        return Arrays.asList(new Predicate[]{r3, r4});
    }

    public static Predicate e(Predicate r3, Function r4) {
        return new CompositionPredicate(r3, r4, null);
    }

    public static Predicate f(Object r3) {
        if (r3 != null) goto L6;
        return i();
    L6:
        return new IsEqualToPredicate(r3, null).d();
    }

    public static Predicate g(Collection r3) {
        return new InPredicate(r3, null);
    }

    public static Predicate h(Class r3) {
        return new InstanceOfPredicate(r3, null);
    }

    public static Predicate i() {
        return ObjectPredicate.f35760c.h();
    }

    public static Predicate j(Predicate r3) {
        return new NotPredicate(r3);
    }

    private static String k(String r3, Iterable r4) {
        StringBuilder r5 = new StringBuilder("Predicates.");
        r5.append(r3);
        r5.append('(');
        Iterator r6 = r4.iterator();
        boolean r7 = true;
    L4:
        if (r6.hasNext() == false) goto L9;
        Object r8 = r6.next();
        if (r7 == true) goto L8;
        r5.append(',');
    L8:
        r5.append(r8);
        r7 = false;
        goto L4
    L9:
        r5.append(')');
        return r5.toString();
    }
}
