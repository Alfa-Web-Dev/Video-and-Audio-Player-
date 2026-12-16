package org.jacoco.agent.rt.internal_8ff85ea.output;

import java.net.Socket;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.IRemoteCommandVisitor;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RemoteControlReader;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RemoteControlWriter;
import org.jacoco.agent.rt.internal_8ff85ea.core.runtime.RuntimeData;

/* JADX INFO: loaded from: classes7.dex */
class TcpConnection implements IRemoteCommandVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RuntimeData f98844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Socket f98845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RemoteControlWriter f98846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteControlReader f98847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f98848e;

    public TcpConnection(Socket r3, RuntimeData r4) {
        this.f98845b = r3;
        this.f98844a = r4;
        this.f98848e = false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.jacoco.agent.rt.internal_8ff85ea.core.runtime.IRemoteCommandVisitor
    public void a(boolean r3, boolean r4) {
        if (r3 == false) goto L4;
        RuntimeData r5 = this.f98844a;
        RemoteControlWriter r6 = this.f98846c;
        r5.a(r6, r6, r4);
    L6:
        this.f98846c.e();
        return;
    L4:
        if (r4 == false) goto L6;
        this.f98844a.d();
        goto L6
    }

    public void b() {
        if (this.f98845b.isClosed() == true) goto L6;
        this.f98845b.close();
        return;
    }

    public void c() {
        this.f98846c = new RemoteControlWriter(this.f98845b.getOutputStream());
        RemoteControlReader r3 = new RemoteControlReader(this.f98845b.getInputStream());
        this.f98847d = r3;
        r3.g(this);
        this.f98848e = true;
    }

    public void d() {
    L17:
        if (this.f98847d.a() == true) goto L17;
        b();
        return;
    L9:
        e = move-exception;
        if (this.f98845b.isClosed() == false) goto L14;
        b();
        return;
    L14:
        throw e;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        b();
        throw th;
    }

    public void e(boolean r3) {
        if (this.f98848e == true) goto L5;
        return;
    L5:
        if (this.f98845b.isClosed() == true) goto L9;
        a(true, r3);
        return;
    }
}
