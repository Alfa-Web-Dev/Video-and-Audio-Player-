package com.google.firebase.iid;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class FirebaseIidExecutors$$Lambda$0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f43994a = null;

    static {
        f43994a = new FirebaseIidExecutors$$Lambda$0();
    }

    private FirebaseIidExecutors$$Lambda$0() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        r3.run();
    }
}
