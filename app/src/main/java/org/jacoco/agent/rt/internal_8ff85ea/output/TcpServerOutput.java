package org.jacoco.agent.rt.internal_8ff85ea.output;

import androidx.webkit.ProxyConfig;
import java.net.InetAddress;
import java.net.ServerSocket;
import org.jacoco.agent.rt.internal_8ff85ea.IExceptionLogger;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.AgentOptions;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RuntimeData;

/* JADX INFO: loaded from: classes7.dex */
public class TcpServerOutput implements IAgentOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TcpConnection f98849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IExceptionLogger f98850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ServerSocket f98851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread f98852d;

    public TcpServerOutput(IExceptionLogger r3) {
        this.f98850b = r3;
    }

    static /* synthetic */ ServerSocket c(TcpServerOutput r3) {
        return r3.f98851c;
    }

    static /* synthetic */ TcpConnection d(TcpServerOutput r3) {
        return r3.f98849a;
    }

    static /* synthetic */ TcpConnection e(TcpServerOutput r3, TcpConnection r4) {
        r3.f98849a = r4;
        return r4;
    }

    static /* synthetic */ IExceptionLogger f(TcpServerOutput r3) {
        return r3.f98850b;
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void a(AgentOptions r3, final RuntimeData r4) {
        this.f98851c = g(r3);
        Thread r5 = new Thread(new AnonymousClass1(this, r4));
        this.f98852d = r5;
        r5.setName(getClass().getName());
        this.f98852d.setDaemon(true);
        this.f98852d.start();
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void b(boolean r3) {
        TcpConnection r4 = this.f98849a;
        if (r4 == null) goto L6;
        r4.e(r3);
        return;
    }

    protected ServerSocket g(AgentOptions r4) {
        InetAddress r3 = h(r4.a());
        return new ServerSocket(r4.j(), 1, r3);
    }

    protected InetAddress h(String r3) {
        if (ProxyConfig.MATCH_ALL_SCHEMES.equals(r3) == false) goto L7;
        return null;
    L7:
        return InetAddress.getByName(r3);
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.output.IAgentOutput
    public void shutdown() {
        this.f98851c.close();
        ServerSocket r3 = this.f98851c;
        monitor-enter(r3);
        TcpConnection r4 = this.f98849a;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        r4.b();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        this.f98852d.join();
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
