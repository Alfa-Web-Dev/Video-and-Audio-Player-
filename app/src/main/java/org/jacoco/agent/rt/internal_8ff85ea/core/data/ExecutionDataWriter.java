package org.jacoco.agent.rt.internal_8ff85ea.core.data;

import java.io.IOException;
import java.io.OutputStream;
import org.jacoco.agent.rt.internal_8ff85ea.core.internal.data.CompactDataOutput;

/* JADX INFO: loaded from: classes7.dex */
public class ExecutionDataWriter implements ISessionInfoVisitor, IExecutionDataVisitor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char f98807b = 4103;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CompactDataOutput f98808a;

    static {
    }

    public ExecutionDataWriter(OutputStream r3) {
        this.f98808a = new CompactDataOutput(r3);
        d();
    }

    private void d() {
        this.f98808a.writeByte(1);
        this.f98808a.writeChar(49344);
        this.f98808a.writeChar(f98807b);
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.core.data.ISessionInfoVisitor
    public void b(SessionInfo r4) {
        this.f98808a.writeByte(16);     // Catch: IOException -> L4
        this.f98808a.writeUTF(r4.getId());     // Catch: IOException -> L4
        this.f98808a.writeLong(r4.e());     // Catch: IOException -> L4
        this.f98808a.writeLong(r4.d());     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.core.data.IExecutionDataVisitor
    public void c(ExecutionData r4) {
        if (r4.e() == true) goto L10;
        return;
    L10:
        this.f98808a.writeByte(17);     // Catch: IOException -> L6
        this.f98808a.writeLong(r4.b());     // Catch: IOException -> L6
        this.f98808a.writeUTF(r4.c());     // Catch: IOException -> L6
        this.f98808a.a(r4.d());     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
