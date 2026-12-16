package org.jacoco.agent.rt.internal_8ff85ea.core.runtime;

import java.io.IOException;
import java.io.InputStream;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.ExecutionDataReader;

/* JADX INFO: loaded from: classes7.dex */
public class RemoteControlReader extends ExecutionDataReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IRemoteCommandVisitor f98833e;

    public RemoteControlReader(InputStream r3) {
        super(r3);
    }

    private void f() {
        if (this.f98833e == null) goto L7;
        boolean r3 = this.f98801a.readBoolean();
        boolean r4 = this.f98801a.readBoolean();
        this.f98833e.a(r3, r4);
        return;
    L7:
        throw new IOException("No remote command visitor.");
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.core.data.ExecutionDataReader
    protected boolean b(byte r3) {
        if (r3 != 32) goto L5;
        return false;
    L5:
        if (r3 != 64) goto L7;
        f();
        return true;
    L7:
        return super.b(r3);
    }

    public void g(IRemoteCommandVisitor r3) {
        this.f98833e = r3;
    }
}
