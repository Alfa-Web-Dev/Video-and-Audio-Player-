package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FrameworkMethod extends FrameworkMember<FrameworkMethod> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f99531a;

    static /* synthetic */ Method g(FrameworkMethod r3) {
        return r3.f99531a;
    }

    @Override // org.junit.runners.model.FrameworkMember
    public Class a() {
        return this.f99531a.getDeclaringClass();
    }

    @Override // org.junit.runners.model.FrameworkMember
    protected int b() {
        return this.f99531a.getModifiers();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public String c() {
        return this.f99531a.getName();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public Class d() {
        return i();
    }

    public boolean equals(Object r3) {
        if (FrameworkMethod.class.isInstance(r3) == true) goto L7;
        return false;
    L7:
        return ((FrameworkMethod) r3).f99531a.equals(this.f99531a);
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation getAnnotation(Class r3) {
        return this.f99531a.getAnnotation(r3);
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation[] getAnnotations() {
        return this.f99531a.getAnnotations();
    }

    public Method h() {
        return this.f99531a;
    }

    public int hashCode() {
        return this.f99531a.hashCode();
    }

    public Class i() {
        return this.f99531a.getReturnType();
    }

    public Object j(final Object r3, final Object... r4) {
        return new AnonymousClass1(this, r3, r4).a();
    }

    public void k(List r3) {
        new NoGenericTypeParametersValidator(this.f99531a).a(r3);
    }

    public void l(boolean r5, List r6) {
        if (f() == r5) goto L9;
        if (r5 == false) goto L6;
        String r7 = "should";
    L7:
        r6.add(new Exception("Method " + this.f99531a.getName() + "() " + r7 + " be static"));
        goto L9
    L6:
        r7 = "should not";
    L9:
        if (e() == true) goto L12;
        r6.add(new Exception("Method " + this.f99531a.getName() + "() should be public"));
    L12:
        if (this.f99531a.getReturnType() == Void.TYPE) goto L15;
        r6.add(new Exception("Method " + this.f99531a.getName() + "() should be void"));
        return;
    }

    public void m(boolean r3, List r4) {
        l(r3, r4);
        if (this.f99531a.getParameterTypes().length == 0) goto L6;
        r4.add(new Exception("Method " + this.f99531a.getName() + " should have no parameters"));
        return;
    }

    public String toString() {
        return this.f99531a.toString();
    }
}
