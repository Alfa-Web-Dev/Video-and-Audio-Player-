package org.jacoco.agent.rt.internal_8ff85ea.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.ExecutionDataWriter;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.AgentOptions;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RuntimeData;

/* JADX INFO: loaded from: classes7.dex */
public class FileOutput implements IAgentOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RuntimeData f98837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f98838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f98839c;

    public FileOutput() {
    }

    private OutputStream c() {
        FileOutputStream r3 = new FileOutputStream(this.f98838b, this.f98839c);
        r3.getChannel().lock();
        return r3;
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public final void a(AgentOptions r3, RuntimeData r4) {
        this.f98837a = r4;
        this.f98838b = new File(r3.c()).getAbsoluteFile();
        this.f98839c = r3.b();
        File r5 = this.f98838b.getParentFile();
        if (r5 == null) goto L5;
        r5.mkdirs();
    L5:
        c().close();
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void b(boolean r4) {
        OutputStream r3 = c();
        ExecutionDataWriter r5 = new ExecutionDataWriter(r3);     // Catch: Throwable -> L6
        this.f98837a.a(r5, r5, r4);     // Catch: Throwable -> L6
        r3.close();
        return;
    L6:
        th = move-exception;
        r3.close();
        throw th;
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void shutdown() {
    }
}
