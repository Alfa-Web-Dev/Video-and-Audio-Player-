package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
class CustomThreadFactory implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadFactory f41878e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f41879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StrictMode.ThreadPolicy f41882d;

    static {
        f41878e = Executors.defaultThreadFactory();
    }

    CustomThreadFactory(String r3, int r4, StrictMode.ThreadPolicy r5) {
        this.f41879a = new AtomicLong();
        this.f41880b = r3;
        this.f41881c = r4;
        this.f41882d = r5;
    }

    public static /* synthetic */ void a(CustomThreadFactory r3, Runnable r4) {
        Process.setThreadPriority(r3.f41881c);
        StrictMode.ThreadPolicy r5 = r3.f41882d;
        if (r5 == null) goto L5;
        StrictMode.setThreadPolicy(r5);
    L5:
        r4.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable r5) {
        Thread r6 = f41878e.newThread(new a(this, r5));
        r6.setName(String.format(Locale.ROOT, "%s Thread #%d", new Object[]{this.f41880b, Long.valueOf(this.f41879a.getAndIncrement())}));
        return r6;
    }
}
