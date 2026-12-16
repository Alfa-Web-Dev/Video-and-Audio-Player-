package org.junit.experimental.theories.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.junit.Assume;
import org.junit.experimental.theories.DataPoint;
import org.junit.experimental.theories.DataPoints;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.experimental.theories.ParameterSupplier;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.runners.model.FrameworkField;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: classes6.dex */
public class AllMembersSupplier extends ParameterSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TestClass f99300a;

    /* JADX INFO: renamed from: org.junit.experimental.theories.internal.AllMembersSupplier$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class MethodParameterValue extends PotentialAssignment {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FrameworkMethod f99301a;

        /* synthetic */ MethodParameterValue(FrameworkMethod r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // org.junit.experimental.theories.PotentialAssignment
        public String b() {
            return this.f99301a.c();
        }

        @Override // org.junit.experimental.theories.PotentialAssignment
        public Object c() {
            boolean r3 = false;
            return this.f99301a.j(null, new Object[0]);
        L5:
            th = move-exception;
            DataPoint r4 = (DataPoint) this.f99301a.getAnnotation(DataPoint.class);
            if (r4 != null) goto L9;
        L10:
            r3 = true;
        L11:
            Assume.c(r3);
            throw new PotentialAssignment.CouldNotGenerateValueException(th);
        L9:
            if (AllMembersSupplier.b(r4.ignoredExceptions(), th) == true) goto L11;
        L14:
            throw new RuntimeException("unexpected: getMethods returned an inaccessible method");
        L16:
            throw new RuntimeException("unexpected: argument length is checked");
        }

        private MethodParameterValue(FrameworkMethod r3) {
            this.f99301a = r3;
        }
    }

    public AllMembersSupplier(TestClass r3) {
        this.f99300a = r3;
    }

    static /* synthetic */ boolean b(Class[] r3, Object r4) {
        return o(r3, r4);
    }

    private void c(ParameterSignature r5, String r6, List r7, Object r8) {
        int r3 = 0;
    L4:
        if (r3 >= Array.getLength(r8)) goto L9;
        Object r4 = Array.get(r8, r3);
        if (r5.c(r4) == false) goto L8;
        r7.add(PotentialAssignment.a(r6 + "[" + r3 + "]", r4));
    L8:
        r3 = r3 + 1;
        goto L4
    }

    private void d(Class r3, ParameterSignature r4, String r5, List r6, Object r7) {
        if (r3.isArray() == false) goto L7;
        c(r4, r5, r6, r7);
        return;
    L7:
        if (Iterable.class.isAssignableFrom(r3) == false) goto L10;
        e(r4, r5, r6, (Iterable) r7);
        return;
    }

    private void e(ParameterSignature r5, String r6, List r7, Iterable r8) {
        Iterator r9 = r8.iterator();
        int r3 = 0;
    L4:
        if (r9.hasNext() == false) goto L9;
        Object r4 = r9.next();
        if (r5.c(r4) == false) goto L8;
        r7.add(PotentialAssignment.a(r6 + "[" + r3 + "]", r4));
    L8:
        r3 = r3 + 1;
        goto L4
    }

    private void f(ParameterSignature r9, List r10) {
        Iterator r3 = j(r9).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Field r4 = (Field) r3.next();
        d(r4.getType(), r9, r4.getName(), r10, n(r4));
        goto L4
    }

    private void g(ParameterSignature r9, List r10) {
        Iterator r3 = k(r9).iterator();
    L4:
        if (r3.hasNext() == false) goto L29;
        FrameworkMethod r4 = (FrameworkMethod) r3.next();
        Class r5 = r4.i();
        if (r5.isArray() == false) goto L10;
        if (r9.d(r5.getComponentType()) == false) goto L10;
    L23:
        ParameterSignature r6 = r9;
        List r7 = r10;
        d(r5, r6, r4.c(), r7, r4.j(null, new Object[0]));     // Catch: Throwable -> L13
    L21:
        r9 = r6;
        r10 = r7;
    L13:
        th = move-exception;
        DataPoints r11 = (DataPoints) r4.getAnnotation(DataPoints.class);
        if (r11 != null) goto L17;
        throw th;
    L17:
        if (o(r11.ignoredExceptions(), th) == false) goto L28;
        return;
    L28:
        throw th;
    L10:
        if (Iterable.class.isAssignableFrom(r5) == true) goto L23;
        r6 = r9;
        r7 = r10;
        goto L21
    }

    private void h(ParameterSignature r5, List r6) {
        Iterator r3 = l(r5).iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Field r4 = (Field) r3.next();
        Object r7 = n(r4);
        if (r5.c(r7) == false) goto L4;
        r6.add(PotentialAssignment.a(r4.getName(), r7));
        goto L4
    }

    private void i(ParameterSignature r5, List r6) {
        Iterator r3 = m(r5).iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        FrameworkMethod r4 = (FrameworkMethod) r3.next();
        if (r5.b(r4.d()) == false) goto L4;
        r6.add(new MethodParameterValue(r4, null));
        goto L4
    }

    private Object n(Field r3) {
        return r3.get(null);
    L6:
        throw new RuntimeException("unexpected: getFields returned an inaccessible field");
    L8:
        throw new RuntimeException("unexpected: field from getClass doesn't exist on object");
    }

    private static boolean o(Class[] r5, Object r6) {
        int r3 = r5.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (r5[r4].isAssignableFrom(r6.getClass()) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // org.junit.experimental.theories.ParameterSupplier
    public List a(ParameterSignature r3) {
        ArrayList r4 = new ArrayList();
        h(r3, r4);
        f(r3, r4);
        i(r3, r4);
        g(r3, r4);
        return r4;
    }

    protected Collection j(ParameterSignature r3) {
        List r4 = this.f99300a.e(DataPoints.class);
        ArrayList r5 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(((FrameworkField) r6.next()).h());
        goto L4
    L6:
        return r5;
    }

    protected Collection k(ParameterSignature r3) {
        return this.f99300a.h(DataPoints.class);
    }

    protected Collection l(ParameterSignature r3) {
        List r4 = this.f99300a.e(DataPoint.class);
        ArrayList r5 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(((FrameworkField) r6.next()).h());
        goto L4
    L6:
        return r5;
    }

    protected Collection m(ParameterSignature r3) {
        return this.f99300a.h(DataPoint.class);
    }
}
