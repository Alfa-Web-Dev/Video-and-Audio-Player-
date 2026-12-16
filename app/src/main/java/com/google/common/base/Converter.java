package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Converter<A, B> implements Function<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35684a;

    /* JADX INFO: renamed from: com.google.common.base.Converter$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f35685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Converter f35686b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new C01711(this);
        }
    }

    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Converter f35689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Converter f35690c;

        @Override // com.google.common.base.Converter
        Object b(Object r3) {
            return this.f35689b.b(this.f35690c.b(r3));
        }

        @Override // com.google.common.base.Converter
        Object c(Object r3) {
            return this.f35690c.c(this.f35689b.c(r3));
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object r3) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof ConverterComposition) == false) goto L10;
            ConverterComposition r5 = (ConverterComposition) r4;
            if (this.f35689b.equals(r5.f35689b) == false) goto L10;
            if (this.f35690c.equals(r5.f35690c) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.Converter
        protected Object f(Object r3) {
            throw new AssertionError();
        }

        public int hashCode() {
            return (this.f35689b.hashCode() * 31) + this.f35690c.hashCode();
        }

        public String toString() {
            return this.f35689b + ".andThen(" + this.f35690c + ")";
        }
    }

    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function f35691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Function f35692c;

        @Override // com.google.common.base.Converter
        protected Object d(Object r3) {
            return this.f35692c.apply(r3);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof FunctionBasedConverter) == false) goto L10;
            FunctionBasedConverter r5 = (FunctionBasedConverter) r4;
            if (this.f35691b.equals(r5.f35691b) == false) goto L10;
            if (this.f35692c.equals(r5.f35692c) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.Converter
        protected Object f(Object r3) {
            return this.f35691b.apply(r3);
        }

        public int hashCode() {
            return (this.f35691b.hashCode() * 31) + this.f35692c.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.f35691b + ", " + this.f35692c + ")";
        }
    }

    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final IdentityConverter f35693b = null;
        private static final long serialVersionUID = 0;

        static {
            f35693b = new IdentityConverter();
        }

        private IdentityConverter() {
        }

        private Object readResolve() {
            return f35693b;
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object r3) {
            return r3;
        }

        @Override // com.google.common.base.Converter
        protected Object f(Object r3) {
            return r3;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    private static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Converter f35694b;

        @Override // com.google.common.base.Converter
        Object b(Object r3) {
            return this.f35694b.c(r3);
        }

        @Override // com.google.common.base.Converter
        Object c(Object r3) {
            return this.f35694b.b(r3);
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object r3) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof ReverseConverter) == true) goto L5;
            return false;
        L5:
            return this.f35694b.equals(((ReverseConverter) r3).f35694b);
        }

        @Override // com.google.common.base.Converter
        protected Object f(Object r3) {
            throw new AssertionError();
        }

        public int hashCode() {
            return ~this.f35694b.hashCode();
        }

        public String toString() {
            return this.f35694b + ".reverse()";
        }
    }

    protected Converter() {
        this(true);
    }

    private Object g(Object r3) {
        return d(NullnessCasts.a(r3));
    }

    private Object h(Object r3) {
        return f(NullnessCasts.a(r3));
    }

    public final Object a(Object r3) {
        return c(r3);
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object r3) {
        return a(r3);
    }

    Object b(Object r3) {
        if (this.f35684a == false) goto L10;
        if (r3 != null) goto L8;
        return null;
    L8:
        return Preconditions.t(d(r3));
    L10:
        return g(r3);
    }

    Object c(Object r3) {
        if (this.f35684a == false) goto L10;
        if (r3 != null) goto L8;
        return null;
    L8:
        return Preconditions.t(f(r3));
    L10:
        return h(r3);
    }

    protected abstract Object d(Object r3);

    @Override // com.google.common.base.Function
    public boolean equals(Object r3) {
        return super.equals(r3);
    }

    protected abstract Object f(Object r3);

    Converter(boolean r3) {
        this.f35684a = r3;
    }
}
