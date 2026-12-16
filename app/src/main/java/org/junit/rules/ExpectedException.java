package org.junit.rules;

import org.hamcrest.StringDescription;
import org.junit.Assert;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class ExpectedException implements TestRule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExpectedExceptionMatcherBuilder f99406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f99407b;

    private class ExpectedExceptionStatement extends Statement {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Statement f99408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExpectedException f99409b;

        public ExpectedExceptionStatement(ExpectedException r3, Statement r4) {
            this.f99409b = r3;
            this.f99408a = r4;
        }

        @Override // org.junit.runners.model.Statement
        public void evaluate() {
            this.f99408a.evaluate();     // Catch: Throwable -> L7
            if (this.f99409b.e() == false) goto L12;
            ExpectedException.b(this.f99409b);
            return;
        L12:
            return;
        L7:
            th = move-exception;
            ExpectedException.a(this.f99409b, th);
        }
    }

    static /* synthetic */ void a(ExpectedException r3, Throwable r4) {
        r3.d(r4);
    }

    static /* synthetic */ void b(ExpectedException r3) {
        r3.c();
    }

    private void c() {
        Assert.f(f());
    }

    private void d(Throwable r3) {
        if (e() == false) goto L6;
        Assert.c(r3, this.f99406a.b());
        return;
    L6:
        throw r3;
    }

    private String f() {
        String r3 = StringDescription.m(this.f99406a.b());
        return String.format(this.f99407b, new Object[]{r3});
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(Statement r3, Description r4) {
        return new ExpectedExceptionStatement(this, r3);
    }

    public final boolean e() {
        return this.f99406a.e();
    }
}
