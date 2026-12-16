package org.junit.experimental.theories.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.experimental.theories.ParameterSupplier;
import org.junit.experimental.theories.ParametersSuppliedBy;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: classes6.dex */
public class Assignments {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f99303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TestClass f99304c;

    private Assignments(List r3, List r4, TestClass r5) {
        this.f99303b = r4;
        this.f99302a = r3;
        this.f99304c = r5;
    }

    public static Assignments a(Method r3, TestClass r4) {
        List r5 = ParameterSignature.n(r4.k());
        r5.addAll(ParameterSignature.l(r3));
        return new Assignments(new ArrayList(), r5, r4);
    }

    private ParameterSupplier c(Class r9) {
        Constructor<?>[] r3 = r9.getConstructors();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L12;
        Constructor<?> r6 = r3[r5];
        Class<?>[] r7 = r6.getParameterTypes();
        if (r7.length != 1) goto L10;
        if (r7[0].equals(TestClass.class) == false) goto L10;
        return (ParameterSupplier) r6.newInstance(new Object[]{this.f99304c});
    L10:
        r5 = r5 + 1;
        goto L3
    L12:
        return (ParameterSupplier) r9.newInstance();
    }

    private List d(ParameterSignature r3) {
        Class r4 = r3.i();
        if (r4.isEnum() == false) goto L7;
        return new EnumSupplier(r4).a(r3);
    L7:
        if (r4.equals(Boolean.class) == true) goto L14;
        if (r4.equals(Boolean.TYPE) == true) goto L14;
        return Collections.EMPTY_LIST;
    L14:
        return new BooleanSupplier().a(r3);
    }

    private int h() {
        return ParameterSignature.n(this.f99304c.k()).size();
    }

    private ParameterSupplier j(ParameterSignature r3) {
        ParametersSuppliedBy r4 = (ParametersSuppliedBy) r3.e(ParametersSuppliedBy.class);
        if (r4 == null) goto L7;
        return c(r4.value());
    L7:
        return new AllMembersSupplier(this.f99304c);
    }

    public Assignments b(PotentialAssignment r5) {
        ArrayList r3 = new ArrayList(this.f99302a);
        r3.add(r5);
        List r4 = this.f99303b;
        return new Assignments(r3, r4.subList(1, r4.size()), this.f99304c);
    }

    public Object[] e(int r5, int r6) {
        Object[] r3 = new Object[r6 - r5];
        int r4 = r5;
    L3:
        if (r4 >= r6) goto L5;
        r3[r4 - r5] = ((PotentialAssignment) this.f99302a.get(r4)).c();
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    public Object[] f(boolean r4) {
        int r5 = this.f99302a.size();
        Object[] r3 = new Object[r5];
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = ((PotentialAssignment) this.f99302a.get(r6)).b();
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public Object[] g() {
        return e(0, h());
    }

    public Object[] i() {
        return e(h(), this.f99302a.size());
    }

    public boolean k() {
        return this.f99303b.isEmpty();
    }

    public ParameterSignature l() {
        return (ParameterSignature) this.f99303b.get(0);
    }

    public List m() {
        ParameterSignature r3 = l();
        List r4 = j(r3).a(r3);
        if (r4.isEmpty() == true) goto L5;
        return r4;
    L5:
        return d(r3);
    }
}
