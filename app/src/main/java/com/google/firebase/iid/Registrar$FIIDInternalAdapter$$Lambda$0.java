package com.google.firebase.iid;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class Registrar$FIIDInternalAdapter$$Lambda$0 implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Continuation f44041a = null;

    static {
        f44041a = new Registrar$FIIDInternalAdapter$$Lambda$0();
    }

    private Registrar$FIIDInternalAdapter$$Lambda$0() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r3) {
        return Registrar.FIIDInternalAdapter.c(r3);
    }
}
