package org.jacoco.agent.rt.internal_8ff85ea.core.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ExecutionDataStore implements IExecutionDataVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f98805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f98806b;

    public ExecutionDataStore() {
        this.f98805a = new HashMap();
        this.f98806b = new HashSet();
    }

    public void a(IExecutionDataVisitor r3) {
        Iterator r4 = d().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.c((ExecutionData) r4.next());
        goto L4
    }

    public ExecutionData b(Long r4, String r5, int r6) {
        ExecutionData r3 = (ExecutionData) this.f98805a.get(r4);
        if (r3 != null) goto L6;
        ExecutionData r7 = new ExecutionData(r4.longValue(), r5, r6);
        this.f98805a.put(r4, r7);
        this.f98806b.add(r5);
        return r7;
    L6:
        r3.a(r4.longValue(), r5, r6);
        return r3;
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.core.data.IExecutionDataVisitor
    public void c(ExecutionData r3) {
        e(r3);
    }

    public Collection d() {
        return new ArrayList(this.f98805a.values());
    }

    public void e(ExecutionData r3) {
        Long r4 = Long.valueOf(r3.b());
        ExecutionData r5 = (ExecutionData) this.f98805a.get(r4);
        if (r5 != null) goto L6;
        this.f98805a.put(r4, r3);
        this.f98806b.add(r3.c());
        return;
    L6:
        r5.f(r3);
    }

    public void f() {
        Iterator r3 = this.f98805a.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((ExecutionData) r3.next()).h();
        goto L4
    }
}
