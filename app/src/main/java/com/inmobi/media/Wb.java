package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Wb implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f47649a;

    public Wb() {
        this.f47649a = new Handler(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        Intrinsics.h(r3, "runnable");
        this.f47649a.post(r3);
    }
}
