package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ExternalResource implements TestRule {
    public ExternalResource() {
    }

    private Statement a(final Statement r3) {
        return new AnonymousClass1(this, r3);
    }

    protected void after() {
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(Statement r3, Description r4) {
        return a(r3);
    }

    protected void before() {
    }
}
