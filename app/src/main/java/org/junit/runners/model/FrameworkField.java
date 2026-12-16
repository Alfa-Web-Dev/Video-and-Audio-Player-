package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class FrameworkField extends FrameworkMember<FrameworkField> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f99530a;

    @Override // org.junit.runners.model.FrameworkMember
    public Class a() {
        return this.f99530a.getDeclaringClass();
    }

    @Override // org.junit.runners.model.FrameworkMember
    protected int b() {
        return this.f99530a.getModifiers();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public String c() {
        return h().getName();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public Class d() {
        return this.f99530a.getType();
    }

    public Object g(Object r3) {
        return this.f99530a.get(r3);
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation getAnnotation(Class r3) {
        return this.f99530a.getAnnotation(r3);
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation[] getAnnotations() {
        return this.f99530a.getAnnotations();
    }

    public Field h() {
        return this.f99530a;
    }

    public String toString() {
        return this.f99530a.toString();
    }
}
