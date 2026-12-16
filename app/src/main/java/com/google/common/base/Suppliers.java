package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Suppliers {

    @VisibleForTesting
    static class ExpiringMemoizingSupplier<T> implements Supplier<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Supplier f35819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f35820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile transient Object f35821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile transient long f35822d;

        @Override // com.google.common.base.Supplier
        public Object get() {
            long r3 = this.f35822d;
            long r4 = System.nanoTime();
            if (r3 != 0) goto L5;
        L6:
            monitor-enter(this);
        L15:
            th = move-exception;
            throw th;
        L8:
            if (r3 != this.f35822d) goto L17;
            Object r5 = this.f35819a.get();     // Catch: Throwable -> L15
            this.f35821c = r5;     // Catch: Throwable -> L15
            long r6 = r4 + this.f35820b;     // Catch: Throwable -> L15
            if (r6 != 0) goto L12;
            r6 = 1;
        L12:
            this.f35822d = r6;     // Catch: Throwable -> L15
            monitor-exit(this);     // Catch: Throwable -> L15
            return r5;
        L17:
            monitor-exit(this);     // Catch: Throwable -> L15
        L19:
            return NullnessCasts.a(this.f35821c);
        L5:
            if ((r4 - r3) < 0) goto L19;
            goto L6
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.f35819a + ", " + this.f35820b + ", NANOS)";
        }
    }

    @VisibleForTesting
    static class MemoizingSupplier<T> implements Supplier<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Supplier f35823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile transient boolean f35824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Object f35825c;

        MemoizingSupplier(Supplier r3) {
            this.f35823a = (Supplier) Preconditions.t(r3);
        }

        @Override // com.google.common.base.Supplier
        public Object get() {
            if (this.f35824b == true) goto L17;
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L6:
            if (this.f35824b == true) goto L12;
            Object r3 = this.f35823a.get();     // Catch: Throwable -> L10
            this.f35825c = r3;     // Catch: Throwable -> L10
            this.f35824b = true;     // Catch: Throwable -> L10
            monitor-exit(this);     // Catch: Throwable -> L10
            return r3;
        L12:
            monitor-exit(this);     // Catch: Throwable -> L10
        L17:
            return NullnessCasts.a(this.f35825c);
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append("Suppliers.memoize(");
            if (this.f35824b == false) goto L5;
            Object r4 = "<supplier that returned " + this.f35825c + ">";
        L6:
            r3.append(r4);
            r3.append(")");
            return r3.toString();
        L5:
            r4 = this.f35823a;
            goto L6
        }
    }

    @VisibleForTesting
    static class NonSerializableMemoizingSupplier<T> implements Supplier<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Supplier f35826c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Supplier f35827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f35828b;

        static {
            f35826c = new a();
        }

        NonSerializableMemoizingSupplier(Supplier r3) {
            this.f35827a = (Supplier) Preconditions.t(r3);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.Supplier
        public Object get() {
            Supplier r3 = this.f35827a;
            Supplier r4 = f35826c;
            if (r3 == r4) goto L17;
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L6:
            if (this.f35827a == r4) goto L12;
            Object r5 = this.f35827a.get();     // Catch: Throwable -> L10
            this.f35828b = r5;     // Catch: Throwable -> L10
            this.f35827a = r4;     // Catch: Throwable -> L10
            monitor-exit(this);     // Catch: Throwable -> L10
            return r5;
        L12:
            monitor-exit(this);     // Catch: Throwable -> L10
        L17:
            return NullnessCasts.a(this.f35828b);
        }

        public String toString() {
            Object r3 = this.f35827a;
            StringBuilder r4 = new StringBuilder();
            r4.append("Suppliers.memoize(");
            if (r3 != f35826c) goto L5;
            r3 = "<supplier that returned " + this.f35828b + ">";
        L5:
            r4.append(r3);
            r4.append(")");
            return r4.toString();
        }
    }

    private static class SupplierComposition<F, T> implements Supplier<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Function f35829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Supplier f35830b;

        public boolean equals(Object r4) {
            if ((r4 instanceof SupplierComposition) == false) goto L10;
            SupplierComposition r5 = (SupplierComposition) r4;
            if (this.f35829a.equals(r5.f35829a) == false) goto L10;
            if (this.f35830b.equals(r5.f35830b) == false) goto L10;
            return true;
        L10:
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.base.Supplier
        public Object get() {
            return this.f35829a.apply(this.f35830b.get());
        }

        public int hashCode() {
            return Objects.b(new Object[]{this.f35829a, this.f35830b});
        }

        public String toString() {
            return "Suppliers.compose(" + this.f35829a + ", " + this.f35830b + ")";
        }
    }

    private interface SupplierFunction<T> extends Function<Supplier<T>, T> {
    }

    private static final enum SupplierFunctionImpl extends Enum<SupplierFunctionImpl> implements SupplierFunction<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SupplierFunctionImpl f35831a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ SupplierFunctionImpl[] f35832b = null;

        static {
            f35831a = new SupplierFunctionImpl("INSTANCE", 0);
            f35832b = d();
        }

        private SupplierFunctionImpl(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ SupplierFunctionImpl[] d() {
            return new SupplierFunctionImpl[]{f35831a};
        }

        public static SupplierFunctionImpl valueOf(String r3) {
            return (SupplierFunctionImpl) Enum.valueOf(SupplierFunctionImpl.class, r3);
        }

        public static SupplierFunctionImpl[] values() {
            return (SupplierFunctionImpl[]) f35832b.clone();
        }

        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ Object apply(Object r3) {
            return f((Supplier) r3);
        }

        public Object f(Supplier r3) {
            return r3.get();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }

    private static class SupplierOfInstance<T> implements Supplier<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f35833a;

        SupplierOfInstance(Object r3) {
            this.f35833a = r3;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof SupplierOfInstance) == true) goto L5;
            return false;
        L5:
            return Objects.a(this.f35833a, ((SupplierOfInstance) r3).f35833a);
        }

        @Override // com.google.common.base.Supplier
        public Object get() {
            return this.f35833a;
        }

        public int hashCode() {
            return Objects.b(new Object[]{this.f35833a});
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f35833a + ")";
        }
    }

    private static class ThreadSafeSupplier<T> implements Supplier<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Supplier f35834a;

        @Override // com.google.common.base.Supplier
        public Object get() {
            Supplier r3 = this.f35834a;
            monitor-enter(r3);
            Object r4 = this.f35834a.get();     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.f35834a + ")";
        }
    }

    public static Supplier a(Supplier r3) {
        if ((r3 instanceof NonSerializableMemoizingSupplier) == false) goto L5;
        return r3;
    L5:
        if ((r3 instanceof MemoizingSupplier) == false) goto L8;
        return r3;
    L8:
        if ((r3 instanceof Serializable) == false) goto L12;
        return new MemoizingSupplier(r3);
    L12:
        return new NonSerializableMemoizingSupplier(r3);
    }

    public static Supplier b(Object r3) {
        return new SupplierOfInstance(r3);
    }
}
