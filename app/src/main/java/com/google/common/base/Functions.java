package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Functions {

    /* JADX INFO: renamed from: com.google.common.base.Functions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ConstantFunction<E> implements Function<Object, E>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f35713a;

        @Override // com.google.common.base.Function
        public Object apply(Object r3) {
            return this.f35713a;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof ConstantFunction) == true) goto L5;
            return false;
        L5:
            return Objects.a(this.f35713a, ((ConstantFunction) r3).f35713a);
        }

        public int hashCode() {
            Object r3 = this.f35713a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "Functions.constant(" + this.f35713a + ")";
        }
    }

    private static class ForMapWithDefault<K, V> implements Function<K, V>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f35714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f35715b;

        @Override // com.google.common.base.Function
        public Object apply(Object r3) {
            Object r4 = this.f35714a.get(r3);
            if (r4 != null) goto L10;
            if (this.f35714a.containsKey(r3) == true) goto L10;
            return this.f35715b;
        L10:
            return NullnessCasts.a(r4);
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof ForMapWithDefault) == false) goto L10;
            ForMapWithDefault r5 = (ForMapWithDefault) r4;
            if (this.f35714a.equals(r5.f35714a) == false) goto L10;
            if (Objects.a(this.f35715b, r5.f35715b) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return Objects.b(new Object[]{this.f35714a, this.f35715b});
        }

        public String toString() {
            return "Functions.forMap(" + this.f35714a + ", defaultValue=" + this.f35715b + ")";
        }
    }

    private static class FunctionComposition<A, B, C> implements Function<A, C>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Function f35716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function f35717b;

        @Override // com.google.common.base.Function
        public Object apply(Object r3) {
            return this.f35716a.apply(this.f35717b.apply(r3));
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof FunctionComposition) == false) goto L10;
            FunctionComposition r5 = (FunctionComposition) r4;
            if (this.f35717b.equals(r5.f35717b) == false) goto L10;
            if (this.f35716a.equals(r5.f35716a) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f35717b.hashCode() ^ this.f35716a.hashCode();
        }

        public String toString() {
            return this.f35716a + "(" + this.f35717b + ")";
        }
    }

    private static class FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f35718a;

        @Override // com.google.common.base.Function
        public Object apply(Object r4) {
            Object r3 = this.f35718a.get(r4);
            if (r3 == null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            Preconditions.l(r5, "Key '%s' not present in map", r4);
            return NullnessCasts.a(r3);
        L5:
            if (this.f35718a.containsKey(r4) == true) goto L8;
            r5 = false;
            goto L9
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof FunctionForMapNoDefault) == true) goto L5;
            return false;
        L5:
            return this.f35718a.equals(((FunctionForMapNoDefault) r3).f35718a);
        }

        public int hashCode() {
            return this.f35718a.hashCode();
        }

        public String toString() {
            return "Functions.forMap(" + this.f35718a + ")";
        }
    }

    private static final enum IdentityFunction extends Enum<IdentityFunction> implements Function<Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final IdentityFunction f35719a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ IdentityFunction[] f35720b = null;

        static {
            f35719a = new IdentityFunction("INSTANCE", 0);
            f35720b = d();
        }

        private IdentityFunction(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ IdentityFunction[] d() {
            return new IdentityFunction[]{f35719a};
        }

        public static IdentityFunction valueOf(String r3) {
            return (IdentityFunction) Enum.valueOf(IdentityFunction.class, r3);
        }

        public static IdentityFunction[] values() {
            return (IdentityFunction[]) f35720b.clone();
        }

        @Override // com.google.common.base.Function
        public Object apply(Object r3) {
            return r3;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    private static class PredicateFunction<T> implements Function<T, Boolean>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Predicate f35721a;

        public Boolean a(Object r3) {
            return Boolean.valueOf(this.f35721a.apply(r3));
        }

        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ Boolean apply(Object r3) {
            return a(r3);
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof PredicateFunction) == true) goto L5;
            return false;
        L5:
            return this.f35721a.equals(((PredicateFunction) r3).f35721a);
        }

        public int hashCode() {
            return this.f35721a.hashCode();
        }

        public String toString() {
            return "Functions.forPredicate(" + this.f35721a + ")";
        }
    }

    private static class SupplierFunction<F, T> implements Function<F, T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Supplier f35722a;

        @Override // com.google.common.base.Function
        public Object apply(Object r3) {
            return this.f35722a.get();
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof SupplierFunction) == true) goto L5;
            return false;
        L5:
            return this.f35722a.equals(((SupplierFunction) r3).f35722a);
        }

        public int hashCode() {
            return this.f35722a.hashCode();
        }

        public String toString() {
            return "Functions.forSupplier(" + this.f35722a + ")";
        }
    }

    private static final enum ToStringFunction extends Enum<ToStringFunction> implements Function<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ToStringFunction f35723a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ ToStringFunction[] f35724b = null;

        static {
            f35723a = new ToStringFunction("INSTANCE", 0);
            f35724b = d();
        }

        private ToStringFunction(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ToStringFunction[] d() {
            return new ToStringFunction[]{f35723a};
        }

        public static ToStringFunction valueOf(String r3) {
            return (ToStringFunction) Enum.valueOf(ToStringFunction.class, r3);
        }

        public static ToStringFunction[] values() {
            return (ToStringFunction[]) f35724b.clone();
        }

        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ String apply(Object r3) {
            return f(r3);
        }

        public String f(Object r3) {
            Preconditions.t(r3);
            return r3.toString();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }
    }
}
