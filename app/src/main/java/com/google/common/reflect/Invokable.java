package com.google.common.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public abstract class Invokable<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f37915c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibleObject f37916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Member f37917b;

    static class ConstructorInvokable<T> extends Invokable<T, T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Constructor f37918d;

        private boolean d() {
            Class<T> r3 = this.f37918d.getDeclaringClass();
            if (r3.getEnclosingConstructor() == null) goto L5;
            return true;
        L5:
            Method r4 = r3.getEnclosingMethod();
            if (r4 == null) goto L10;
            return !Modifier.isStatic(r4.getModifiers());
        L10:
            if (r3.getEnclosingClass() != null) goto L12;
            return false;
        L12:
            if (Modifier.isStatic(r3.getModifiers()) == true) goto L16;
            return true;
        L16:
            return false;
        }

        Type[] c() {
            Type[] r3 = this.f37918d.getGenericParameterTypes();
            if (r3.length > 0) goto L5;
            return r3;
        L5:
            if (d() == false) goto L13;
            Class<?>[] r4 = this.f37918d.getParameterTypes();
            if (r3.length == r4.length) goto L9;
            return r3;
        L9:
            if (r4[0] == getDeclaringClass().getEnclosingClass()) goto L11;
            return r3;
        L11:
            return (Type[]) Arrays.copyOfRange(r3, 1, r3.length);
        L13:
            return r3;
        }
    }

    static class MethodInvokable<T> extends Invokable<T, Object> {
    }

    static {
        f37915c = b();
    }

    private static boolean b() {
        Class.forName("java.lang.reflect.AnnotatedType");     // Catch: ClassNotFoundException -> L5
        return true;
    L5:
        return false;
    }

    public TypeToken a() {
        return TypeToken.s(getDeclaringClass());
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Invokable) == false) goto L10;
        Invokable r5 = (Invokable) r4;
        if (a().equals(r5.a()) == false) goto L10;
        if (this.f37917b.equals(r5.f37917b) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation getAnnotation(Class r3) {
        return this.f37916a.getAnnotation(r3);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f37916a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f37916a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class getDeclaringClass() {
        return this.f37917b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f37917b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f37917b.getName();
    }

    public int hashCode() {
        return this.f37917b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class r3) {
        return this.f37916a.isAnnotationPresent(r3);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f37917b.isSynthetic();
    }

    public String toString() {
        return this.f37917b.toString();
    }
}
