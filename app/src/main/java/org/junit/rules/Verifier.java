package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Verifier implements TestRule {
    protected void a() {
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(final Statement r3, Description r4) {
        return new AnonymousClass1(this, r3);
    }
}
