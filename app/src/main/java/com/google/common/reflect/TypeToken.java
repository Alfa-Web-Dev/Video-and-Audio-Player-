package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public abstract class TypeToken<T> extends TypeCapture<T> implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f37938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient TypeResolver f37939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient TypeResolver f37940c;

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$1, reason: invalid class name */
    class AnonymousClass1 extends Invokable.MethodInvokable<Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TypeToken f37941d;

        @Override // com.google.common.reflect.Invokable
        public TypeToken a() {
            return this.f37941d;
        }

        @Override // com.google.common.reflect.Invokable
        public String toString() {
            return a() + "." + super.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$2, reason: invalid class name */
    class AnonymousClass2 extends Invokable.ConstructorInvokable<Object> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TypeToken f37942e;

        @Override // com.google.common.reflect.Invokable
        public TypeToken a() {
            return this.f37942e;
        }

        @Override // com.google.common.reflect.Invokable.ConstructorInvokable
        Type[] c() {
            return TypeToken.f(this.f37942e).l(super.c());
        }

        @Override // com.google.common.reflect.Invokable
        public String toString() {
            return a() + "(" + Joiner.g(", ").join(c()) + ")";
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$3, reason: invalid class name */
    class AnonymousClass3 extends TypeVisitor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TypeToken f37943b;

        @Override // com.google.common.reflect.TypeVisitor
        void c(GenericArrayType r3) {
            a(new Type[]{r3.getGenericComponentType()});
        }

        @Override // com.google.common.reflect.TypeVisitor
        void d(ParameterizedType r3) {
            a(r3.getActualTypeArguments());
            a(new Type[]{r3.getOwnerType()});
        }

        @Override // com.google.common.reflect.TypeVisitor
        void e(TypeVariable r3) {
            throw new IllegalArgumentException(TypeToken.h(this.f37943b) + "contains a type variable and is not safe for the operation");
        }

        @Override // com.google.common.reflect.TypeVisitor
        void f(WildcardType r3) {
            a(r3.getLowerBounds());
            a(r3.getUpperBounds());
        }
    }

    private static class Bounds {
    }

    private final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private transient ImmutableSet f37945e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ TypeToken f37946f;

        private ClassSet(TypeToken r3) {
            this.f37946f = r3;
            super(r3);
        }

        private Object readResolve() {
            return this.f37946f.r().a1();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet
        protected Set Y0() {
            ImmutableSet r3 = this.f37945e;
            if (r3 != null) goto L6;
            ImmutableSet r4 = FluentIterable.i(TypeCollector.f37950a.a().d(this.f37946f)).f(TypeFilter.f37955a).o();
            this.f37945e = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet a1() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet b1() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set c1() {
            return ImmutableSet.y(TypeCollector.f37951b.a().c(TypeToken.g(this.f37946f)));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        /* synthetic */ ClassSet(TypeToken r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    private final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient TypeSet f37947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private transient ImmutableSet f37948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ TypeToken f37949g;

        InterfaceSet(TypeToken r3, TypeSet r4) {
            this.f37949g = r3;
            super(r3);
            this.f37947e = r4;
        }

        private Object readResolve() {
            return this.f37949g.r().b1();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet
        protected Set Y0() {
            ImmutableSet r3 = this.f37948f;
            if (r3 != null) goto L6;
            ImmutableSet r4 = FluentIterable.i(this.f37947e).f(TypeFilter.f37956b).o();
            this.f37948f = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet a1() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet b1() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set c1() {
            return FluentIterable.i(TypeCollector.f37951b.c(TypeToken.g(this.f37949g))).f(new b()).o();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    private static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        SimpleTypeToken(Type r3) {
            super(r3, null);
        }
    }

    private static abstract class TypeCollector<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final TypeCollector f37950a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final TypeCollector f37951b = null;

        private static class ForwardingTypeCollector<K> extends TypeCollector<K> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final TypeCollector f37954c;

            ForwardingTypeCollector(TypeCollector r3) {
                super(null);
                this.f37954c = r3;
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            Iterable e(Object r3) {
                return this.f37954c.e(r3);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            Class f(Object r3) {
                return this.f37954c.f(r3);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            Object g(Object r3) {
                return this.f37954c.g(r3);
            }
        }

        static {
            f37950a = new AnonymousClass1();
            f37951b = new AnonymousClass2();
        }

        private TypeCollector() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private int b(Object r4, Map r5) {
            Integer r3 = (Integer) r5.get(r4);
            if (r3 != null) goto L5;
            boolean r6 = f(r4).isInterface();
            Iterator<T> r7 = e(r4).iterator();
            int r8 = r6;
        L8:
            if (r7.hasNext() == false) goto L10;
            r8 = Math.max(r8, b(r7.next(), r5));
            goto L8
        L10:
            Object r9 = g(r4);
            int r10 = r8;
            if (r9 == null) goto L13;
            r10 = Math.max(r8, b(r9, r5));
        L13:
            int r11 = r10 + 1;
            r5.put(r4, Integer.valueOf(r11));
            return r11;
        L5:
            return r3.intValue();
        }

        private static ImmutableList h(final Map r3, final Comparator r4) {
            return new AnonymousClass4(r4, r3).c(r3.keySet());
        }

        final TypeCollector a() {
            return new AnonymousClass3(this, this);
        }

        ImmutableList c(Iterable r3) {
            HashMap r4 = Maps.B();
            Iterator<T> r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            b(r5.next(), r4);
            goto L4
        L7:
            return h(r4, Ordering.g().m());
        }

        final ImmutableList d(Object r3) {
            return c(ImmutableList.G(r3));
        }

        abstract Iterable e(Object r3);

        abstract Class f(Object r3);

        abstract Object g(Object r3);

        /* synthetic */ TypeCollector(AnonymousClass1 r3) {
            this();
        }
    }

    private static abstract enum TypeFilter extends Enum<TypeFilter> implements Predicate<TypeToken<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TypeFilter f37955a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeFilter f37956b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ TypeFilter[] f37957c = null;

        static {
            final String r3 = "IGNORE_TYPE_VARIABLE_OR_WILDCARD";
            final int r4 = 0;
            f37955a = new AnonymousClass1(r3, r4);
            final String r5 = "INTERFACE_ONLY";
            final int r6 = 1;
            f37956b = new AnonymousClass2(r5, r6);
            f37957c = d();
        }

        private TypeFilter(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ TypeFilter[] d() {
            return new TypeFilter[]{f37955a, f37956b};
        }

        public static TypeFilter valueOf(String r3) {
            return (TypeFilter) Enum.valueOf(TypeFilter.class, r3);
        }

        public static TypeFilter[] values() {
            return (TypeFilter[]) f37957c.clone();
        }

        /* synthetic */ TypeFilter(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    public class TypeSet extends ForwardingSet<TypeToken<? super T>> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient ImmutableSet f37958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TypeToken f37959d;

        TypeSet(TypeToken r3) {
            this.f37959d = r3;
        }

        @Override // com.google.common.collect.ForwardingSet
        protected Set Y0() {
            ImmutableSet r3 = this.f37958c;
            if (r3 != null) goto L6;
            ImmutableSet r4 = FluentIterable.i(TypeCollector.f37950a.d(this.f37959d)).f(TypeFilter.f37955a).o();
            this.f37958c = r4;
            return r4;
        L6:
            return r3;
        }

        public TypeSet a1() {
            return new ClassSet(this.f37959d, null);
        }

        public TypeSet b1() {
            return new InterfaceSet(this.f37959d, this);
        }

        public Set c1() {
            return ImmutableSet.y(TypeCollector.f37951b.c(TypeToken.g(this.f37959d)));
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    /* synthetic */ TypeToken(Type r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ TypeResolver f(TypeToken r3) {
        return r3.o();
    }

    static /* synthetic */ ImmutableSet g(TypeToken r3) {
        return r3.q();
    }

    static /* synthetic */ Type h(TypeToken r3) {
        return r3.f37938a;
    }

    private TypeToken i(Type r3) {
        TypeToken r4 = t(r3);
        if (r4.p().isInterface() == false) goto L6;
        return null;
    L6:
        return r4;
    }

    private ImmutableList j(Type[] r6) {
        ImmutableList.Builder r3 = ImmutableList.u();
        int r4 = r6.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        TypeToken r7 = t(r6[r5]);
        if (r7.p().isInterface() == false) goto L7;
        r3.i(r7);
    L7:
        r5 = r5 + 1;
        goto L3
    L9:
        return r3.m();
    }

    private TypeResolver k() {
        TypeResolver r3 = this.f37940c;
        if (r3 != null) goto L6;
        TypeResolver r4 = TypeResolver.d(this.f37938a);
        this.f37940c = r4;
        return r4;
    L6:
        return r3;
    }

    private TypeResolver o() {
        TypeResolver r3 = this.f37939b;
        if (r3 != null) goto L6;
        TypeResolver r4 = TypeResolver.f(this.f37938a);
        this.f37939b = r4;
        return r4;
    L6:
        return r3;
    }

    private ImmutableSet q() {
        final ImmutableSet.Builder r3 = ImmutableSet.u();
        new AnonymousClass4(this, r3).a(new Type[]{this.f37938a});
        return r3.n();
    }

    public static TypeToken s(Class r3) {
        return new SimpleTypeToken(r3);
    }

    public static TypeToken t(Type r3) {
        return new SimpleTypeToken(r3);
    }

    private TypeToken u(Type r3) {
        TypeToken r4 = t(k().j(r3));
        r4.f37940c = this.f37940c;
        r4.f37939b = this.f37939b;
        return r4;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof TypeToken) == true) goto L5;
        return false;
    L5:
        return this.f37938a.equals(((TypeToken) r3).f37938a);
    }

    public int hashCode() {
        return this.f37938a.hashCode();
    }

    final ImmutableList m() {
        Type r3 = this.f37938a;
        if ((r3 instanceof TypeVariable) == false) goto L7;
        return j(((TypeVariable) r3).getBounds());
    L7:
        if ((r3 instanceof WildcardType) == true) goto L9;
        ImmutableList.Builder r4 = ImmutableList.u();
        Type[] r5 = p().getGenericInterfaces();
        int r6 = r5.length;
        int r7 = 0;
    L11:
        if (r7 >= r6) goto L14;
        r4.i(u(r5[r7]));
        r7 = r7 + 1;
        goto L11
    L14:
        return r4.m();
    L9:
        return j(((WildcardType) r3).getUpperBounds());
    }

    final TypeToken n() {
        Type r3 = this.f37938a;
        if ((r3 instanceof TypeVariable) == false) goto L7;
        return i(((TypeVariable) r3).getBounds()[0]);
    L7:
        if ((r3 instanceof WildcardType) == true) goto L9;
        Type r4 = p().getGenericSuperclass();
        if (r4 != null) goto L15;
        return null;
    L15:
        return u(r4);
    L9:
        return i(((WildcardType) r3).getUpperBounds()[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Class p() {
        return (Class) q().o().next();
    }

    public final TypeSet r() {
        return new TypeSet(this);
    }

    public String toString() {
        return Types.s(this.f37938a);
    }

    protected Object writeReplace() {
        return t(new TypeResolver().j(this.f37938a));
    }

    private TypeToken(Type r3) {
        this.f37938a = (Type) Preconditions.t(r3);
    }
}
