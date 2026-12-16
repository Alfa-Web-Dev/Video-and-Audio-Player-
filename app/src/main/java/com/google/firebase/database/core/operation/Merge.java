package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes4.dex */
public class Merge extends Operation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CompoundWrite f43436d;

    public Merge(OperationSource r3, Path r4, CompoundWrite r5) {
        super(Operation.OperationType.f43441b, r3, r4);
        this.f43436d = r5;
    }

    @Override // com.google.firebase.database.core.operation.Operation
    public Operation d(ChildKey r4) {
        if (this.f43439c.isEmpty() == false) goto L14;
        CompoundWrite r5 = this.f43436d.h(new Path(new ChildKey[]{r4}));
        if (r5.isEmpty() == false) goto L8;
        return null;
    L8:
        if (r5.x() == null) goto L12;
        return new Overwrite(this.f43438b, Path.p(), r5.x());
    L12:
        return new Merge(this.f43438b, Path.p(), r5);
    L14:
        if (this.f43439c.s().equals(r4) == true) goto L16;
        return null;
    L16:
        return new Merge(this.f43438b, this.f43439c.w(), this.f43436d);
    }

    public CompoundWrite e() {
        return this.f43436d;
    }

    public String toString() {
        return String.format("Merge { path=%s, source=%s, children=%s }", new Object[]{a(), b(), this.f43436d});
    }
}
