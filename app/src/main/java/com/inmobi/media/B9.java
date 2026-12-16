package com.inmobi.media;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class B9 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46319b;

    public B9(String r3, boolean r4) {
        Intrinsics.h(r3, "name");
        this.f46318a = r4;
        this.f46319b = "TIM-" + r3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r3) {
        Intrinsics.h(r3, "r");
        Thread r4 = new Thread(r3, this.f46319b);     // Catch: InternalError -> L5
        r4.setDaemon(this.f46318a);     // Catch: InternalError -> L5
        return r4;
    L5:
        e = move-exception;
        e.toString();
        return null;
    }
}
