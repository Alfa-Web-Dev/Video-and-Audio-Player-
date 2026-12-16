package org.junit;

/* JADX INFO: loaded from: classes6.dex */
public class TestCouldNotBeSkippedException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public TestCouldNotBeSkippedException(org.junit.internal.AssumptionViolatedException r3) {
        super("Test could not be skipped due to other failures", r3);
    }
}
