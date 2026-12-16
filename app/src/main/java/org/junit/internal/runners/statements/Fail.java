package org.junit.internal.runners.statements;

import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class Fail extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f99382a;

    public Fail(Throwable r3) {
        this.f99382a = r3;
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        throw this.f99382a;
    }
}
