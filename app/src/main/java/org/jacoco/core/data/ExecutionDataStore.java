package org.jacoco.core.data;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ExecutionDataStore implements IExecutionDataVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f98903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f98904b;

    public ExecutionData a(Long r4, String r5, int r6) {
        ExecutionData r3 = (ExecutionData) this.f98903a.get(r4);
        if (r3 != null) goto L6;
        ExecutionData r7 = new ExecutionData(r4.longValue(), r5, r6);
        this.f98903a.put(r4, r7);
        this.f98904b.add(r5);
        return r7;
    L6:
        r3.a(r4.longValue(), r5, r6);
        return r3;
    }
}
