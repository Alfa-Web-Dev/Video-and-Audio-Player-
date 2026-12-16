package org.junit.rules;

import java.util.Iterator;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class RunRules extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Statement f99415a;

    public RunRules(Statement r3, Iterable r4, Description r5) {
        this.f99415a = a(r3, r4, r5);
    }

    private static Statement a(Statement r3, Iterable r4, Description r5) {
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r3 = ((TestRule) r6.next()).apply(r3, r5);
        goto L4
    L6:
        return r3;
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        this.f99415a.evaluate();
    }
}
