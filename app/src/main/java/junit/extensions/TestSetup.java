package junit.extensions;

import junit.framework.TestResult;

/* JADX INFO: loaded from: classes7.dex */
public class TestSetup extends TestDecorator {
    @Override // junit.extensions.TestDecorator, junit.framework.Test
    public void a(final TestResult r3) {
        r3.g(this, new AnonymousClass1(this, r3));
    }

    protected void i() {
    }

    protected void j() {
    }
}
