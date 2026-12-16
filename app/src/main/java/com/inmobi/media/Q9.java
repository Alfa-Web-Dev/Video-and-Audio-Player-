package com.inmobi.media;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public class Q9 extends AbstractC2977i2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47288f;

    public Q9(String r3, String r4, String r5, String r6) {
        Intrinsics.h(r3, "eventId");
        Intrinsics.h(r4, "componentType");
        Intrinsics.h(r5, "eventType");
        super(r5, r6);
        this.f47287e = r3;
        this.f47288f = r4;
    }

    public final String toString() {
        return this.f48435a + "@" + this.f47288f + " ";
    }

    public Q9(String r3, String r4, String r5) {
        String r6 = UUID.randomUUID().toString();
        Intrinsics.g(r6, "toString(...)");
        this(r6, r3, r4, r5);
    }
}
