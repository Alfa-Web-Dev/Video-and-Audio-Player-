package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes4.dex */
class GetIdListener implements StateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f44095a;

    public GetIdListener(TaskCompletionSource r3) {
        this.f44095a = r3;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean a(Exception r3) {
        return false;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean b(PersistedInstallationEntry r3) {
        if (r3.l() == false) goto L5;
    L11:
        this.f44095a.trySetResult(r3.d());
        return true;
    L5:
        if (r3.k() == true) goto L11;
        if (r3.i() == true) goto L11;
        return false;
    }
}
