package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes4.dex */
public class ListenComplete extends Operation {
    public ListenComplete(OperationSource r3, Path r4) {
        super(Operation.OperationType.f43443d, r3, r4);
        Utilities.g(!r3.d(), "Can't have a listen complete from a user source");
    }

    @Override // com.google.firebase.database.core.operation.Operation
    public Operation d(ChildKey r3) {
        if (this.f43439c.isEmpty() == false) goto L7;
        return new ListenComplete(this.f43438b, Path.p());
    L7:
        return new ListenComplete(this.f43438b, this.f43439c.w());
    }

    public String toString() {
        return String.format("ListenComplete { path=%s, source=%s }", new Object[]{a(), b()});
    }
}
