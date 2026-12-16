package org.junit.internal.runners.statements;

import java.util.Iterator;
import java.util.List;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class RunBefores extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Statement f99397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f99398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f99399c;

    public RunBefores(Statement r3, List r4, Object r5) {
        this.f99397a = r3;
        this.f99399c = r4;
        this.f99398b = r5;
    }

    protected void a(FrameworkMethod r3) {
        r3.j(this.f99398b, new Object[0]);
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        Iterator r3 = this.f99399c.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        a((FrameworkMethod) r3.next());
        goto L4
    L6:
        this.f99397a.evaluate();
    }
}
