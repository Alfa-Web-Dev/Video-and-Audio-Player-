package com.inmobi.media;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public class T4 extends Q9 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StackTraceElement[] f47460g;

    public T4(Thread r3, Throwable r4) {
        Intrinsics.h(r3, "thread");
        Intrinsics.h(r4, "error");
        super("crashReporting", "CrashEvent", AbstractC2995il.a(r3, r4));
        this.f47460g = r4.getStackTrace();
    }

    public T4(String r5) {
        String r3 = UUID.randomUUID().toString();
        Intrinsics.g(r3, "toString(...)");
        Intrinsics.h("crashReporting", "component");
        Intrinsics.h("CatchEvent", "eventType");
        Intrinsics.h(r3, "eventId");
        super(r3, "crashReporting", "CatchEvent", r5);
    }
}
