package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public class Overwrite extends Operation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Node f43453d;

    public Overwrite(OperationSource r3, Path r4, Node r5) {
        super(Operation.OperationType.f43440a, r3, r4);
        this.f43453d = r5;
    }

    @Override // com.google.firebase.database.core.operation.Operation
    public Operation d(ChildKey r5) {
        if (this.f43439c.isEmpty() == false) goto L7;
        return new Overwrite(this.f43438b, Path.p(), this.f43453d.n(r5));
    L7:
        return new Overwrite(this.f43438b, this.f43439c.w(), this.f43453d);
    }

    public Node e() {
        return this.f43453d;
    }

    public String toString() {
        return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", new Object[]{a(), b(), this.f43453d});
    }
}
