package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes4.dex */
class GetAuthTokenListener implements StateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Utils f44093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TaskCompletionSource f44094b;

    public GetAuthTokenListener(Utils r3, TaskCompletionSource r4) {
        this.f44093a = r3;
        this.f44094b = r4;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean a(Exception r3) {
        this.f44094b.trySetException(r3);
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean b(PersistedInstallationEntry r5) {
        if (r5.k() == true) goto L5;
        return false;
    L5:
        if (this.f44093a.f(r5) == true) goto L10;
        this.f44094b.setResult(InstallationTokenResult.a().b(r5.b()).d(r5.c()).c(r5.h()).a());
        return true;
    L10:
        return false;
    }
}
