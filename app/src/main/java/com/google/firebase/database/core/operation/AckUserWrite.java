package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes4.dex */
public class AckUserWrite extends Operation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f43434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ImmutableTree f43435e;

    public AckUserWrite(Path r3, ImmutableTree r4, boolean r5) {
        super(Operation.OperationType.f43442c, OperationSource.f43445d, r3);
        this.f43435e = r4;
        this.f43434d = r5;
    }

    @Override // com.google.firebase.database.core.operation.Operation
    public Operation d(ChildKey r4) {
        if (this.f43439c.isEmpty() == true) goto L7;
        Utilities.g(this.f43439c.s().equals(r4), "operationForChild called for unrelated child.");
        return new AckUserWrite(this.f43439c.w(), this.f43435e, this.f43434d);
    L7:
        if (this.f43435e.getValue() == null) goto L10;
        Utilities.g(this.f43435e.o().isEmpty(), "affectedTree should not have overlapping affected paths.");
        return this;
    L10:
        ImmutableTree r5 = this.f43435e.y(new Path(new ChildKey[]{r4}));
        return new AckUserWrite(Path.p(), r5, this.f43434d);
    }

    public ImmutableTree e() {
        return this.f43435e;
    }

    public boolean f() {
        return this.f43434d;
    }

    public String toString() {
        return String.format("AckUserWrite { path=%s, revert=%s, affectedTree=%s }", new Object[]{a(), Boolean.valueOf(this.f43434d), this.f43435e});
    }
}
