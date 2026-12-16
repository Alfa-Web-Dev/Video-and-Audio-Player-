package org.jacoco.agent.rt.internal_8ff85ea.output;

import java.net.Socket;
import org.jacoco.agent.rt.internal_8ff85ea.IExceptionLogger;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.AgentOptions;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RuntimeData;

/* JADX INFO: loaded from: classes7.dex */
public class TcpClientOutput implements IAgentOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IExceptionLogger f98840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TcpConnection f98841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread f98842c;

    public TcpClientOutput(IExceptionLogger r3) {
        this.f98840a = r3;
    }

    static /* synthetic */ TcpConnection c(TcpClientOutput r3) {
        return r3.f98841b;
    }

    static /* synthetic */ IExceptionLogger d(TcpClientOutput r3) {
        return r3.f98840a;
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void a(AgentOptions r3, RuntimeData r4) {
        TcpConnection r5 = new TcpConnection(e(r3), r4);
        this.f98841b = r5;
        r5.c();
        Thread r6 = new Thread(new AnonymousClass1(this));
        this.f98842c = r6;
        r6.setName(getClass().getName());
        this.f98842c.setDaemon(true);
        this.f98842c.start();
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void b(boolean r3) {
        this.f98841b.e(r3);
    }

    protected Socket e(AgentOptions r3) {
        return new Socket(r3.a(), r3.j());
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void shutdown() {
        this.f98841b.b();
        this.f98842c.join();
    }
}
