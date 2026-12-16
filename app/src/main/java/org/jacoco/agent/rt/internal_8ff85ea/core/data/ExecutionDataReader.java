package org.jacoco.agent.rt.internal_8ff85ea.core.data;

import java.io.IOException;
import java.io.InputStream;
import org.jacoco.agent.rt.internal_8ff85ea.core.internal.data.CompactDataInput;

/* JADX INFO: loaded from: classes7.dex */
public class ExecutionDataReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CompactDataInput f98801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISessionInfoVisitor f98802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IExecutionDataVisitor f98803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f98804d;

    public ExecutionDataReader(InputStream r3) {
        this.f98802b = null;
        this.f98803c = null;
        this.f98804d = true;
        this.f98801a = new CompactDataInput(r3);
    }

    private void c() {
        if (this.f98803c == null) goto L7;
        long r3 = this.f98801a.readLong();
        String r4 = this.f98801a.readUTF();
        boolean[] r5 = this.f98801a.d();
        this.f98803c.c(new ExecutionData(r3, r4, r5));
        return;
    L7:
        throw new IOException("No execution data visitor.");
    }

    private void d() {
        if (this.f98801a.readChar() != 49344) goto L10;
        char r3 = this.f98801a.readChar();
        if (r3 != ExecutionDataWriter.f98807b) goto L8;
        return;
    L8:
        throw new IncompatibleExecDataVersionException(r3);
    L10:
        throw new IOException("Invalid execution data file.");
    }

    private void e() {
        if (this.f98802b == null) goto L7;
        String r3 = this.f98801a.readUTF();
        long r4 = this.f98801a.readLong();
        long r5 = this.f98801a.readLong();
        this.f98802b.b(new SessionInfo(r3, r4, r5));
        return;
    L7:
        throw new IOException("No session info visitor.");
    }

    public boolean a() {
    L2:
        int r3 = this.f98801a.read();
        if (r3 == (-1)) goto L4;
        byte r4 = (byte) r3;
        if (this.f98804d == false) goto L11;
        if (r4 == 1) goto L11;
        throw new IOException("Invalid execution data file.");
    L11:
        this.f98804d = false;
        if (b(r4) == true) goto L2;
        return true;
    L4:
        return false;
    }

    protected boolean b(byte r3) {
        if (r3 != 1) goto L5;
        d();
        return true;
    L5:
        if (r3 != 16) goto L7;
        e();
        return true;
    L7:
        if (r3 != 17) goto L11;
        c();
        return true;
    L11:
        throw new IOException(String.format("Unknown block type %x.", new Object[]{Byte.valueOf(r3)}));
    }
}
