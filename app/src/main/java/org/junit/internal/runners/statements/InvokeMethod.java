package org.junit.internal.runners.statements;

import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class InvokeMethod extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameworkMethod f99392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f99393b;

    public InvokeMethod(FrameworkMethod r3, Object r4) {
        this.f99392a = r3;
        this.f99393b = r4;
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        this.f99392a.j(this.f99393b, new Object[0]);
    }
}
