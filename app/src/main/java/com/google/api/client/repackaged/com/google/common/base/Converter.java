package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@GwtCompatible
public abstract class Converter<A, B> implements Function<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35382a;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Converter$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f35383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Converter f35384b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new C01671(this);
        }
    }

    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Converter f35387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Converter f35388c;

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        Object b(Object r3) {
            return this.f35387b.b(this.f35388c.b(r3));
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        Object c(Object r3) {
            return this.f35388c.c(this.f35387b.c(r3));
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object d(Object r3) {
            throw new AssertionError();
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter, com.google.api.client.repackaged.com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof ConverterComposition) == false) goto L10;
            ConverterComposition r5 = (ConverterComposition) r4;
            if (this.f35387b.equals(r5.f35387b) == false) goto L10;
            if (this.f35388c.equals(r5.f35388c) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object f(Object r3) {
            throw new AssertionError();
        }

        public int hashCode() {
            return (this.f35387b.hashCode() * 31) + this.f35388c.hashCode();
        }

        public String toString() {
            return this.f35387b + ".andThen(" + this.f35388c + ")";
        }
    }

    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function f35389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Function f35390c;

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object d(Object r3) {
            return this.f35390c.apply(r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter, com.google.api.client.repackaged.com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof FunctionBasedConverter) == false) goto L10;
            FunctionBasedConverter r5 = (FunctionBasedConverter) r4;
            if (this.f35389b.equals(r5.f35389b) == false) goto L10;
            if (this.f35390c.equals(r5.f35390c) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object f(Object r3) {
            return this.f35389b.apply(r3);
        }

        public int hashCode() {
            return (this.f35389b.hashCode() * 31) + this.f35390c.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.f35389b + ", " + this.f35390c + ")";
        }
    }

    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final IdentityConverter f35391b = null;
        private static final long serialVersionUID = 0;

        static {
            f35391b = new IdentityConverter();
        }

        private IdentityConverter() {
        }

        private Object readResolve() {
            return f35391b;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object d(Object r3) {
            return r3;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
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
        final Converter f35392b;

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        Object b(Object r3) {
            return this.f35392b.c(r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        Object c(Object r3) {
            return this.f35392b.b(r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object d(Object r3) {
            throw new AssertionError();
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter, com.google.api.client.repackaged.com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof ReverseConverter) == true) goto L5;
            return false;
        L5:
            return this.f35392b.equals(((ReverseConverter) r3).f35392b);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected Object f(Object r3) {
            throw new AssertionError();
        }

        public int hashCode() {
            return ~this.f35392b.hashCode();
        }

        public String toString() {
            return this.f35392b + ".reverse()";
        }
    }

    protected Converter() {
        this(true);
    }

    public final Object a(Object r3) {
        return c(r3);
    }

    @Override // com.google.api.client.repackaged.com.google.common.base.Function
    public final Object apply(Object r3) {
        return a(r3);
    }

    Object b(Object r3) {
        if (this.f35382a == false) goto L10;
        if (r3 != null) goto L8;
        return null;
    L8:
        return Preconditions.e(d(r3));
    L10:
        return d(r3);
    }

    Object c(Object r3) {
        if (this.f35382a == false) goto L10;
        if (r3 != null) goto L8;
        return null;
    L8:
        return Preconditions.e(f(r3));
    L10:
        return f(r3);
    }

    protected abstract Object d(Object r3);

    @Override // com.google.api.client.repackaged.com.google.common.base.Function
    public boolean equals(Object r3) {
        return super.equals(r3);
    }

    protected abstract Object f(Object r3);

    Converter(boolean r3) {
        this.f35382a = r3;
    }
}
