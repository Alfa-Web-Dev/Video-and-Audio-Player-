package com.google.firebase.database.core;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes4.dex */
class ThreadPoolEventTarget implements EventTarget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f43391a;

    /* JADX INFO: renamed from: com.google.firebase.database.core.ThreadPoolEventTarget$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThreadFactory f43392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ThreadInitializer f43393b;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            Thread r4 = this.f43392a.newThread(r3);
            this.f43393b.a(r4, "FirebaseDatabaseEventTarget");
            this.f43393b.b(r4, true);
            return r4;
        }
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void a() {
        this.f43391a.setCorePoolSize(1);
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void b(Runnable r3) {
        this.f43391a.execute(r3);
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void shutdown() {
        this.f43391a.setCorePoolSize(0);
    }
}
