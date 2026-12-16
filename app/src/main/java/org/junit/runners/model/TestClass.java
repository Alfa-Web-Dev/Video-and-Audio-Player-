package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.junit.Assert;
import org.junit.internal.MethodSorter;

/* JADX INFO: loaded from: classes4.dex */
public class TestClass implements Annotatable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FieldComparator f99539d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final MethodComparator f99540e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f99541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f99542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f99543c;

    /* JADX INFO: renamed from: org.junit.runners.model.TestClass$1, reason: invalid class name */
    class AnonymousClass1 implements MemberValueConsumer<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f99544a;

        @Override // org.junit.runners.model.MemberValueConsumer
        public void a(FrameworkMember r3, Object r4) {
            this.f99544a.add(r4);
        }
    }

    /* JADX INFO: renamed from: org.junit.runners.model.TestClass$2, reason: invalid class name */
    class AnonymousClass2 implements MemberValueConsumer<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f99545a;

        @Override // org.junit.runners.model.MemberValueConsumer
        public void a(FrameworkMember r3, Object r4) {
            this.f99545a.add(r4);
        }
    }

    private static class FieldComparator implements Comparator<Field> {
        private FieldComparator() {
        }

        public int a(Field r3, Field r4) {
            return r3.getName().compareTo(r4.getName());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Field r3, Field r4) {
            return a(r3, r4);
        }

        /* synthetic */ FieldComparator(AnonymousClass1 r3) {
            this();
        }
    }

    private static class MethodComparator implements Comparator<FrameworkMethod> {
        private MethodComparator() {
        }

        public int a(FrameworkMethod r3, FrameworkMethod r4) {
            return MethodSorter.f99316b.compare(r3.h(), r4.h());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(FrameworkMethod r3, FrameworkMethod r4) {
            return a(r3, r4);
        }

        /* synthetic */ MethodComparator(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        AnonymousClass1 r3 = null;
        f99539d = new FieldComparator(r3);
        f99540e = new MethodComparator(r3);
    }

    private List c(Map r3) {
        LinkedHashSet r4 = new LinkedHashSet();
        Iterator r5 = r3.values().iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        r4.addAll((List) r5.next());
        goto L4
    L7:
        return new ArrayList(r4);
    }

    private static List f(Map r3, Class r4, boolean r5) {
        if (r3.containsKey(r4) == true) goto L6;
        if (r5 == false) goto L6;
        r3.put(r4, new ArrayList());
    L6:
        List r6 = (List) r3.get(r4);
        if (r6 == null) goto L9;
        return r6;
    L9:
        return Collections.EMPTY_LIST;
    }

    public void a(Object r4, Class r5, Class r6, MemberValueConsumer r7) {
        Iterator r8 = e(r5).iterator();
    L4:
        if (r8.hasNext() == false) goto L13;
        FrameworkField r3 = (FrameworkField) r8.next();
        Object r9 = r3.g(r4);     // Catch: IllegalAccessException -> L10
        if (r6.isInstance(r9) == false) goto L4;
        r7.a(r3, r6.cast(r9));     // Catch: IllegalAccessException -> L10
    L10:
        e = move-exception;
        throw new RuntimeException("How did getFields return a field we couldn't access?", e);
    }

    public void b(Object r3, Class r4, Class r5, MemberValueConsumer r6) {
        Iterator r7 = h(r4).iterator();
    L4:
        if (r7.hasNext() == false) goto L13;
        FrameworkMethod r8 = (FrameworkMethod) r7.next();
    L10:
        th = move-exception;
        throw new RuntimeException("Exception in " + r8.c(), th);
    L7:
        if (r5.isAssignableFrom(r8.i()) == false) goto L4;
        r6.a(r8, r5.cast(r8.j(r3, new Object[0])));     // Catch: Throwable -> L10
        goto L4
    }

    public List d() {
        return c(this.f99543c);
    }

    public List e(Class r3) {
        return Collections.unmodifiableList(f(this.f99543c, r3, false));
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (getClass() == r5.getClass()) goto L12;
        return false;
    L12:
        if (this.f99541a != ((TestClass) r5).f99541a) goto L14;
        return true;
    L14:
        return false;
    }

    public List g() {
        List r3 = c(this.f99542b);
        Collections.sort(r3, f99540e);
        return r3;
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation getAnnotation(Class r3) {
        Class r4 = this.f99541a;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getAnnotation(r3);
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation[] getAnnotations() {
        Class r3 = this.f99541a;
        if (r3 != null) goto L7;
        return new Annotation[0];
    L7:
        return r3.getAnnotations();
    }

    public List h(Class r3) {
        return Collections.unmodifiableList(f(this.f99542b, r3, false));
    }

    public int hashCode() {
        Class r3 = this.f99541a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public Class i() {
        return this.f99541a;
    }

    public String j() {
        Class r3 = this.f99541a;
        if (r3 != null) goto L7;
        return "null";
    L7:
        return r3.getName();
    }

    public Constructor k() {
        Constructor<?>[] r3 = this.f99541a.getConstructors();
        Assert.a(1, r3.length);
        return r3[0];
    }

    public boolean l() {
        if (this.f99541a.isMemberClass() == true) goto L5;
        return false;
    L5:
        if (Modifier.isStatic(this.f99541a.getModifiers()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean m() {
        return Modifier.isPublic(this.f99541a.getModifiers());
    }
}
