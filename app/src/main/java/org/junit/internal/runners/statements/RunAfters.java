package org.junit.internal.runners.statements;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class RunAfters extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Statement f99394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f99395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f99396c;

    public RunAfters(Statement r3, List r4, Object r5) {
        this.f99394a = r3;
        this.f99396c = r4;
        this.f99395b = r5;
    }

    protected void a(FrameworkMethod r3) {
        r3.j(this.f99395b, new Object[0]);
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        ArrayList r3 = new ArrayList();
        this.f99394a.evaluate();     // Catch: Throwable -> L12
        Iterator r4 = this.f99396c.iterator();
    L6:
        if (r4.hasNext() == false) goto L22;
        a((FrameworkMethod) r4.next());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r3.add(th);
    L22:
        MultipleFailureException.a(r3);
        return;
    L12:
        th = move-exception;
        r3.add(th);     // Catch: Throwable -> L24
        Iterator r5 = this.f99396c.iterator();
    L16:
        if (r5.hasNext() == false) goto L22;
        a((FrameworkMethod) r5.next());     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r3.add(th);
    L24:
        th = move-exception;
        Iterator r6 = this.f99396c.iterator();
    L27:
        if (r6.hasNext() == false) goto L33;
        a((FrameworkMethod) r6.next());     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        r3.add(th);
        goto L27
    L33:
        throw th;
    }
}
