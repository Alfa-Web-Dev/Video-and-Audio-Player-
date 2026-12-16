package com.bumptech.glide.util;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class Executors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Executor f25585a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f25586b = null;

    static {
        f25585a = new AnonymousClass1();
        f25586b = new AnonymousClass2();
    }

    public static Executor a() {
        return f25586b;
    }

    public static Executor b() {
        return f25585a;
    }
}
