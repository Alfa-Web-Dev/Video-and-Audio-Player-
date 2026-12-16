package org.jacoco.agent.rt.internal_8ff85ea.core.runtime;

import java.io.OutputStream;
import org.jacoco.agent.rt.internal_8ff85ea.core.data.ExecutionDataWriter;

/* JADX INFO: loaded from: classes7.dex */
public class RemoteControlWriter extends ExecutionDataWriter implements IRemoteCommandVisitor {
    public RemoteControlWriter(OutputStream r3) {
        super(r3);
    }

    @Override // org.jacoco.agent.rt.internal_8ff85ea.core.runtime.IRemoteCommandVisitor
    public void a(boolean r3, boolean r4) {
        this.f98808a.writeByte(64);
        this.f98808a.writeBoolean(r3);
        this.f98808a.writeBoolean(r4);
    }

    public void e() {
        this.f98808a.writeByte(32);
    }
}
