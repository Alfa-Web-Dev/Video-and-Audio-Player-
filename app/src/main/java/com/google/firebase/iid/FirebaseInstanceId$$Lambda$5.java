package com.google.firebase.iid;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class FirebaseInstanceId$$Lambda$5 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f44021a = null;

    static {
        f44021a = new FirebaseInstanceId$$Lambda$5();
    }

    private FirebaseInstanceId$$Lambda$5() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        r3.run();
    }
}
