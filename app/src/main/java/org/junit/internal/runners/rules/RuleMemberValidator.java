package org.junit.internal.runners.rules;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.rules.MethodRule;
import org.junit.rules.TestRule;
import org.junit.runners.model.FrameworkMember;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: classes7.dex */
public class RuleMemberValidator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RuleMemberValidator f99370d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RuleMemberValidator f99371e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final RuleMemberValidator f99372f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final RuleMemberValidator f99373g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f99374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f99375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f99376c;

    /* JADX INFO: renamed from: org.junit.internal.runners.rules.RuleMemberValidator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f99377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f99378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f99379c;

        /* synthetic */ Builder(Class r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ List a(Builder r3) {
            return r3.f99379c;
        }

        static /* synthetic */ Class b(Builder r3) {
            return r3.f99377a;
        }

        static /* synthetic */ boolean c(Builder r3) {
            return r3.f99378b;
        }

        RuleMemberValidator d() {
            return new RuleMemberValidator(this);
        }

        Builder e() {
            this.f99378b = true;
            return this;
        }

        Builder f(RuleValidator r3) {
            this.f99379c.add(r3);
            return this;
        }

        private Builder(Class r3) {
            this.f99377a = r3;
            this.f99378b = false;
            this.f99379c = new ArrayList();
        }
    }

    private static final class DeclaringClassMustBePublic implements RuleValidator {
        private DeclaringClassMustBePublic() {
        }

        private boolean b(FrameworkMember r3) {
            return Modifier.isPublic(r3.a().getModifiers());
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (b(r3) == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must be declared in a public class."));
            return;
        }

        /* synthetic */ DeclaringClassMustBePublic(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class FieldMustBeARule implements RuleValidator {
        private FieldMustBeARule() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (RuleMemberValidator.b(r3) == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must implement MethodRule or TestRule."));
            return;
        }

        /* synthetic */ FieldMustBeARule(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class FieldMustBeATestRule implements RuleValidator {
        private FieldMustBeATestRule() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (RuleMemberValidator.c(r3) == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must implement TestRule."));
            return;
        }

        /* synthetic */ FieldMustBeATestRule(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class MemberMustBeNonStaticOrAlsoClassRule implements RuleValidator {
        private MemberMustBeNonStaticOrAlsoClassRule() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r4, Class r5, List r6) {
            boolean r3 = RuleMemberValidator.a(r4);
            if (r4.getAnnotation(ClassRule.class) == null) goto L5;
            boolean r7 = true;
        L7:
            if (r4.f() == false) goto L16;
            if (r3 == true) goto L11;
            if (r7 == false) goto L11;
            return;
        L11:
            if (RuleMemberValidator.a(r4) == false) goto L13;
            String r8 = "must not be static.";
        L14:
            r6.add(new ValidationError(r4, r5, r8));
            return;
        L13:
            r8 = "must not be static or it must be annotated with @ClassRule.";
            goto L14
        L16:
            return;
        L5:
            r7 = false;
            goto L7
        }

        /* synthetic */ MemberMustBeNonStaticOrAlsoClassRule(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class MemberMustBePublic implements RuleValidator {
        private MemberMustBePublic() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (r3.e() == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must be public."));
            return;
        }

        /* synthetic */ MemberMustBePublic(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class MemberMustBeStatic implements RuleValidator {
        private MemberMustBeStatic() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (r3.f() == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must be static."));
            return;
        }

        /* synthetic */ MemberMustBeStatic(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class MethodMustBeARule implements RuleValidator {
        private MethodMustBeARule() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (RuleMemberValidator.b(r3) == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must return an implementation of MethodRule or TestRule."));
            return;
        }

        /* synthetic */ MethodMustBeARule(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class MethodMustBeATestRule implements RuleValidator {
        private MethodMustBeATestRule() {
        }

        @Override // org.junit.internal.runners.rules.RuleMemberValidator.RuleValidator
        public void a(FrameworkMember r3, Class r4, List r5) {
            if (RuleMemberValidator.c(r3) == true) goto L6;
            r5.add(new ValidationError(r3, r4, "must return an implementation of TestRule."));
            return;
        }

        /* synthetic */ MethodMustBeATestRule(AnonymousClass1 r3) {
            this();
        }
    }

    interface RuleValidator {
        void a(FrameworkMember r3, Class r4, List r5);
    }

    static {
        AnonymousClass1 r3 = null;
        f99370d = d().f(new DeclaringClassMustBePublic(r3)).f(new MemberMustBeStatic(r3)).f(new MemberMustBePublic(r3)).f(new FieldMustBeATestRule(r3)).d();
        f99371e = h().f(new MemberMustBeNonStaticOrAlsoClassRule(r3)).f(new MemberMustBePublic(r3)).f(new FieldMustBeARule(r3)).d();
        f99372f = d().e().f(new DeclaringClassMustBePublic(r3)).f(new MemberMustBeStatic(r3)).f(new MemberMustBePublic(r3)).f(new MethodMustBeATestRule(r3)).d();
        f99373g = h().e().f(new MemberMustBeNonStaticOrAlsoClassRule(r3)).f(new MemberMustBePublic(r3)).f(new MethodMustBeARule(r3)).d();
    }

    RuleMemberValidator(Builder r3) {
        this.f99374a = Builder.b(r3);
        this.f99375b = Builder.c(r3);
        this.f99376c = Builder.a(r3);
    }

    static /* synthetic */ boolean a(FrameworkMember r3) {
        return e(r3);
    }

    static /* synthetic */ boolean b(FrameworkMember r3) {
        return f(r3);
    }

    static /* synthetic */ boolean c(FrameworkMember r3) {
        return g(r3);
    }

    private static Builder d() {
        return new Builder(ClassRule.class, null);
    }

    private static boolean e(FrameworkMember r3) {
        return MethodRule.class.isAssignableFrom(r3.d());
    }

    private static boolean f(FrameworkMember r3) {
        if (e(r3) == false) goto L5;
        return true;
    L5:
        if (g(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private static boolean g(FrameworkMember r3) {
        return TestRule.class.isAssignableFrom(r3.d());
    }

    private static Builder h() {
        return new Builder(Rule.class, null);
    }

    private void j(FrameworkMember r4, List r5) {
        Iterator r3 = this.f99376c.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((RuleValidator) r3.next()).a(r4, this.f99374a, r5);
        goto L4
    }

    public void i(TestClass r3, List r4) {
        if (this.f99375b == false) goto L5;
        List r5 = r3.h(this.f99374a);
    L6:
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        j((FrameworkMember) r6.next(), r4);
        goto L8
    L10:
        return;
    L5:
        r5 = r3.e(this.f99374a);
        goto L6
    }
}
