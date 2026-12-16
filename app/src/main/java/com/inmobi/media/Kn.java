package com.inmobi.media;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Kn implements Nn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jn f46938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2789aj f46939b;

    public Kn(Jn r3, C2789aj r4) {
        Intrinsics.h(r3, "visibilityConfig");
        Intrinsics.h(r4, "simpleViewHolder");
        this.f46938a = r3;
        this.f46939b = r4;
    }

    @Override // com.inmobi.media.Nn
    public final Mn a() {
        C2955h5 r3 = this.f46939b.f47915a;
        Rect r4 = new Rect();
        if (r3.getGlobalVisibleRect(r4) == false) goto L5;
        Jn r5 = this.f46938a;
        if (Un.a(r3, r4, r5.f46877a, r5.f46878b) == false) goto L13;
        if (Un.a(r3, r4, this.f46938a.f46877a, this.f46939b.f47916b) == false) goto L13;
        return Mn.f47091b;
    L13:
        return Mn.f47090a;
    L5:
        return Mn.f47090a;
    }
}
