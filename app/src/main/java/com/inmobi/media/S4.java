package com.inmobi.media;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class S4 extends AbstractC3253t5 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f47396b;

    public S4(Thread.UncaughtExceptionHandler r3, C3278u5 r4) {
        Intrinsics.h(r4, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        super(r4);
        this.f47396b = r3;
    }

    @Override // com.inmobi.media.AbstractC3253t5
    public final void a() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // com.inmobi.media.AbstractC3253t5
    public final void b() {
        Thread.setDefaultUncaughtExceptionHandler(this.f47396b);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread r3, Throwable r4) {
        Intrinsics.h(r3, "t");
        Intrinsics.h(r4, "e");
        this.f49276a.a(new T4(r3, r4));
        Thread.UncaughtExceptionHandler r5 = this.f47396b;
        if (r5 == null) goto L6;
        r5.uncaughtException(r3, r4);
        return;
    }
}
