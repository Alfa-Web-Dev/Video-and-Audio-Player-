package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2782ac implements Zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zb f47881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f47882b;

    public C2782ac(Zb r3) {
        Intrinsics.h(r3, "mediaChangeReceiver");
        this.f47881a = r3;
        this.f47882b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.Zb
    public final void a() {
        if (this.f47882b.getAndSet(false) == false) goto L6;
        this.f47881a.a();
        return;
    }

    @Override // com.inmobi.media.Zb
    public final void b() {
        if (this.f47882b.getAndSet(true) == true) goto L6;
        this.f47881a.b();
        return;
    }
}
