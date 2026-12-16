package com.inmobi.media;

import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class I6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D2 f46756a;

    public I6(String r3) {
        Intrinsics.h(r3, "b64feature");
        D2 r4 = new D2();
        this.f46756a = r4;
        r4.a(r3);
    }

    public final boolean a(boolean r3) {
        BitSet r4 = this.f46756a.f46401a;
        if (r4 != null) goto L5;
        return r3;
    L5:
        return r4.get(0);
    }
}
