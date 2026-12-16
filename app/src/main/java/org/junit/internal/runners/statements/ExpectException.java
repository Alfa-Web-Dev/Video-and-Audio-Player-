package org.junit.internal.runners.statements;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class ExpectException extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Statement f99380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f99381b;

    public ExpectException(Statement r3, Class r4) {
        this.f99380a = r3;
        this.f99381b = r4;
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        this.f99380a.evaluate();     // Catch: Throwable -> L5 AssumptionViolatedException -> L7
    L4:
        throw new AssertionError("Expected exception: " + this.f99381b.getName());
    L7:
        e = move-exception;
        if (this.f99381b.isAssignableFrom(e.getClass()) == false) goto L17;
        return;
    L17:
        throw e;
    L5:
        th = move-exception;
        if (this.f99381b.isAssignableFrom(th.getClass()) == false) goto L13;
        return;
    L13:
        throw new Exception("Unexpected exception, expected<" + this.f99381b.getName() + "> but was<" + th.getClass().getName() + ">", th);
    }
}
