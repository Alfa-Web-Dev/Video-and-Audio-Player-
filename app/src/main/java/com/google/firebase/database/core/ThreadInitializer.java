package com.google.firebase.database.core;

/* JADX INFO: loaded from: classes4.dex */
public interface ThreadInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadInitializer f43390a = null;

    static {
        f43390a = new AnonymousClass1();
    }

    void a(Thread r3, String r4);

    void b(Thread r3, boolean r4);

    void c(Thread r3, Thread.UncaughtExceptionHandler r4);
}
