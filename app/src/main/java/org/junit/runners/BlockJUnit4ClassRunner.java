package org.junit.runners;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;
import org.junit.internal.runners.rules.RuleMemberValidator;
import org.junit.internal.runners.statements.ExpectException;
import org.junit.internal.runners.statements.Fail;
import org.junit.internal.runners.statements.FailOnTimeout;
import org.junit.internal.runners.statements.InvokeMethod;
import org.junit.internal.runners.statements.RunAfters;
import org.junit.internal.runners.statements.RunBefores;
import org.junit.rules.MethodRule;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.FrameworkMember;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.MemberValueConsumer;
import org.junit.runners.model.Statement;
import org.junit.runners.model.TestClass;
import org.junit.validator.PublicClassValidator;
import org.junit.validator.TestClassValidator;

/* JADX INFO: loaded from: classes4.dex */
public class BlockJUnit4ClassRunner extends ParentRunner<FrameworkMethod> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static TestClassValidator f99490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal f99491h = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConcurrentMap f99492f;

    private static class RuleCollector<T> implements MemberValueConsumer<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f99497a;

        private RuleCollector() {
            this.f99497a = new ArrayList();
        }

        @Override // org.junit.runners.model.MemberValueConsumer
        public void a(FrameworkMember r3, Object r4) {
            Rule r5 = (Rule) r3.getAnnotation(Rule.class);
            if (r5 == null) goto L7;
            RuleContainer r6 = (RuleContainer) BlockJUnit4ClassRunner.B().get();
            if (r6 == null) goto L7;
            r6.e(r4, r5.order());
        L7:
            this.f99497a.add(r4);
        }

        /* synthetic */ RuleCollector(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        f99490g = new PublicClassValidator();
        f99491h = new ThreadLocal();
    }

    protected BlockJUnit4ClassRunner(TestClass r3) {
        super(r3);
        this.f99492f = new ConcurrentHashMap();
    }

    static /* synthetic */ ThreadLocal B() {
        return f99491h;
    }

    private Class G(Test r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.expected() != Test.None.class) goto L7;
        return null;
    L7:
        return r3.expected();
    }

    private long I(Test r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.timeout();
    }

    private boolean J() {
        if (n().i().getConstructors().length != 1) goto L5;
        return true;
    L5:
        return false;
    }

    private void U(List r3) {
        RuleMemberValidator.f99373g.i(n(), r3);
    }

    private void X(List r3) {
        if (n().i() == null) goto L6;
        r3.addAll(f99490g.a(n()));
        return;
    }

    private Statement d0(FrameworkMethod r6, Object r7, Statement r8) {
        RuleContainer r3 = new RuleContainer();
        f99491h.set(r3);
        List r4 = H(r7);     // Catch: Throwable -> L11
        Iterator r5 = O(r7).iterator();     // Catch: Throwable -> L11
    L5:
        if (r5.hasNext() == false) goto L14;
        MethodRule r9 = (MethodRule) r5.next();     // Catch: Throwable -> L11
        if ((r9 instanceof TestRule) == false) goto L13;
        if (r4.contains(r9) == true) goto L5;
    L13:
        r3.a(r9);     // Catch: Throwable -> L11
        goto L5
    L14:
        Iterator r10 = r4.iterator();     // Catch: Throwable -> L11
    L15:
        if (r10.hasNext() == false) goto L19;
        r3.b((TestRule) r10.next());     // Catch: Throwable -> L11
        goto L15
    L19:
        f99491h.remove();
        return r3.c(r6, F(r6), r7, r8);
    L11:
        th = move-exception;
        f99491h.remove();
        throw th;
    }

    protected List C() {
        return n().h(Test.class);
    }

    protected Object D() {
        return n().k().newInstance(null);
    }

    protected Object E(FrameworkMethod r3) {
        return D();
    }

    protected Description F(FrameworkMethod r4) {
        Description r3 = (Description) this.f99492f.get(r4);
        if (r3 != null) goto L6;
        Description r5 = Description.j(n().i(), Q(r4), r4.getAnnotations());
        this.f99492f.putIfAbsent(r4, r5);
        return r5;
    L6:
        return r3;
    }

    protected List H(Object r5) {
        RuleCollector r3 = new RuleCollector(null);
        n().b(r5, Rule.class, TestRule.class, r3);
        n().a(r5, Rule.class, TestRule.class, r3);
        return r3.f99497a;
    }

    protected boolean K(FrameworkMethod r3) {
        if (r3.getAnnotation(Ignore.class) == null) goto L6;
        return true;
    L6:
        return false;
    }

    protected Statement L(final FrameworkMethod r3) {
        Object r4 = new AnonymousClass2(this, r3).a();     // Catch: Throwable -> L5
        return A(d0(r3, r4, a0(r3, r4, b0(r3, r4, c0(r3, r4, N(r3, r4, M(r3, r4)))))));
    L5:
        th = move-exception;
        return new Fail(th);
    }

    protected Statement M(FrameworkMethod r3, Object r4) {
        return new InvokeMethod(r3, r4);
    }

    protected Statement N(FrameworkMethod r3, Object r4, Statement r5) {
        Class r6 = G((Test) r3.getAnnotation(Test.class));
        if (r6 != null) goto L5;
        return r5;
    L5:
        return new ExpectException(r5, r6);
    }

    protected List O(Object r5) {
        RuleCollector r3 = new RuleCollector(null);
        n().b(r5, Rule.class, MethodRule.class, r3);
        n().a(r5, Rule.class, MethodRule.class, r3);
        return r3.f99497a;
    }

    protected void P(final FrameworkMethod r3, RunNotifier r4) {
        Description r5 = F(r3);
        if (K(r3) == false) goto L6;
        r4.h(r5);
        return;
    L6:
        r(new AnonymousClass1(this, r3), r5, r4);
    }

    protected String Q(FrameworkMethod r3) {
        return r3.c();
    }

    protected void R(List r3) {
        W(r3);
        Z(r3);
    }

    protected void S(List r3) {
        RuleMemberValidator.f99371e.i(n(), r3);
    }

    protected void T(List r3) {
        w(After.class, false, r3);
        w(Before.class, false, r3);
        Y(r3);
        if (C().isEmpty() == false) goto L6;
        r3.add(new Exception("No runnable methods"));
        return;
    }

    protected void V(List r3) {
        if (n().l() == false) goto L6;
        r3.add(new Exception("The inner class " + n().j() + " is not static."));
        return;
    }

    protected void W(List r3) {
        if (J() == true) goto L6;
        r3.add(new Exception("Test class should have exactly one public constructor"));
        return;
    }

    protected void Y(List r3) {
        w(Test.class, false, r3);
    }

    protected void Z(List r3) {
        if (n().l() == false) goto L5;
        return;
    L5:
        if (J() == true) goto L7;
        return;
    L7:
        if (n().k().getParameterTypes().length == 0) goto L12;
        r3.add(new Exception("Test class should have exactly one public zero-argument constructor"));
        return;
    }

    protected Statement a0(FrameworkMethod r3, Object r4, Statement r5) {
        List r6 = n().h(After.class);
        if (r6.isEmpty() == false) goto L6;
        return r5;
    L6:
        return new RunAfters(r5, r6, r4);
    }

    protected Statement b0(FrameworkMethod r3, Object r4, Statement r5) {
        List r6 = n().h(Before.class);
        if (r6.isEmpty() == false) goto L6;
        return r5;
    L6:
        return new RunBefores(r5, r6, r4);
    }

    protected Statement c0(FrameworkMethod r3, Object r4, Statement r5) {
        long r6 = I((Test) r3.getAnnotation(Test.class));
        if (r6 > 0) goto L6;
        return r5;
    L6:
        return FailOnTimeout.b().f(r6, TimeUnit.MILLISECONDS).d(r5);
    }

    @Override // org.junit.runners.ParentRunner
    protected void g(List r3) {
        super.g(r3);
        X(r3);
        V(r3);
        R(r3);
        T(r3);
        S(r3);
        U(r3);
    }

    @Override // org.junit.runners.ParentRunner
    protected /* bridge */ /* synthetic */ Description i(Object r3) {
        return F((FrameworkMethod) r3);
    }

    @Override // org.junit.runners.ParentRunner
    protected List j() {
        return C();
    }

    @Override // org.junit.runners.ParentRunner
    protected /* bridge */ /* synthetic */ boolean o(Object r3) {
        return K((FrameworkMethod) r3);
    }

    @Override // org.junit.runners.ParentRunner
    protected /* bridge */ /* synthetic */ void p(Object r3, RunNotifier r4) {
        P((FrameworkMethod) r3, r4);
    }
}
