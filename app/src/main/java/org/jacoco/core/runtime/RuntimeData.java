package org.jacoco.core.runtime;

import org.jacoco.core.data.ExecutionData;
import org.jacoco.core.data.ExecutionDataStore;

/* JADX INFO: loaded from: classes7.dex */
public class RuntimeData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ExecutionDataStore f98954a;

    public ExecutionData a(Long r3, String r4, int r5) {
        ExecutionDataStore r6 = this.f98954a;
        monitor-enter(r6);
        ExecutionData r7 = this.f98954a.a(r3, r4, r5);     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return r7;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(Object[] r5) {
        r5[0] = a((Long) r5[0], (String) r5[1], ((Integer) r5[2]).intValue()).b();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Object[]) == false) goto L6;
        b((Object[]) r3);
    L6:
        return super.equals(r3);
    }
}
