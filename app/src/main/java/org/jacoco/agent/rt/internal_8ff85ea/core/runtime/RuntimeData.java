package org.jacoco.agent.rt.internal_8ff85ea.core.runtime;

import org.jacoco.agent.rt.internal_8ff85ea.core.data.ExecutionData;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.ExecutionDataStore;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.IExecutionDataVisitor;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.ISessionInfoVisitor;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.SessionInfo;

/* JADX INFO: loaded from: classes7.dex */
public class RuntimeData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ExecutionDataStore f98834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f98835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f98836c;

    public RuntimeData() {
        this.f98834a = new ExecutionDataStore();
        this.f98836c = "<none>";
        this.f98835b = System.currentTimeMillis();
    }

    public final void a(IExecutionDataVisitor r9, ISessionInfoVisitor r10, boolean r11) {
        ExecutionDataStore r3 = this.f98834a;
        monitor-enter(r3);
        r10.b(new SessionInfo(this.f98836c, this.f98835b, System.currentTimeMillis()));     // Catch: Throwable -> L7
        this.f98834a.a(r9);     // Catch: Throwable -> L7
        if (r11 == false) goto L9;
        d();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public ExecutionData b(Long r3, String r4, int r5) {
        ExecutionDataStore r6 = this.f98834a;
        monitor-enter(r6);
        ExecutionData r7 = this.f98834a.b(r3, r4, r5);     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return r7;
    L7:
        th = move-exception;
        throw th;
    }

    public void c(Object[] r5) {
        r5[0] = b((Long) r5[0], (String) r5[1], ((Integer) r5[2]).intValue()).d();
    }

    public final void d() {
        ExecutionDataStore r3 = this.f98834a;
        monitor-enter(r3);
        this.f98834a.f();     // Catch: Throwable -> L7
        this.f98835b = System.currentTimeMillis();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void e(String r3) {
        this.f98836c = r3;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Object[]) == false) goto L6;
        c((Object[]) r3);
    L6:
        return super.equals(r3);
    }
}
