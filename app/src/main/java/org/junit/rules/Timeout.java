package org.junit.rules;

import java.util.concurrent.TimeUnit;
import org.junit.internal.runners.statements.FailOnTimeout;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class Timeout implements TestRule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f99430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeUnit f99431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f99432c;

    public static class Builder {
    }

    protected Statement a(Statement r5) {
        return FailOnTimeout.b().f(this.f99430a, this.f99431b).e(this.f99432c).d(r5);
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(Statement r3, Description r4) {
        return a(r3);
    L4:
        e = move-exception;
        return new AnonymousClass1(this, e);
    }
}
