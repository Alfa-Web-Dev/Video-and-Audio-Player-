package org.junit.rules;

import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class TestWatchman implements MethodRule {
    @Override // org.junit.rules.MethodRule
    public Statement a(final Statement r3, final FrameworkMethod r4, Object r5) {
        return new AnonymousClass1(this, r4, r3);
    }

    public void b(Throwable r3, FrameworkMethod r4) {
    }

    public void c(FrameworkMethod r3) {
    }

    public void d(FrameworkMethod r3) {
    }

    public void e(FrameworkMethod r3) {
    }
}
