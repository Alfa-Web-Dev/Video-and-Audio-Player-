package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3128o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48858a;

    public C3128o4() {
        this.f48858a = C3128o4.class.getSimpleName();
    }

    public final C3020jl a(C2927g2 r5, C3078m4 r6) {
        Intrinsics.h(r5, "configResponseObj");
        Intrinsics.h(r6, "configRequestContext");
        int r3 = r5.b();
        Config r4 = r6.f48709b;
        if (r3 != 200) goto L5;
        Config r7 = r5.a();     // Catch: IllegalArgumentException -> L22
        if (r7 != null) goto L12;
        Intrinsics.g(this.f48858a, ViewHierarchyConstants.TAG_KEY);     // Catch: IllegalArgumentException -> L22
        Integer r8 = 3;     // Catch: IllegalArgumentException -> L22
    L15:
        if (r8 != null) goto L20;
        if (r7 == null) goto L19;
        r4 = r7;
    L24:
        return new C3020jl(r3, r4);
    L19:
        throw new IllegalArgumentException("Config object is null");     // Catch: IllegalArgumentException -> L22
    L20:
        r3 = r8.intValue();     // Catch: IllegalArgumentException -> L22
        goto L24
    L12:
        if (r7.isValid() == true) goto L14;
        Intrinsics.g(this.f48858a, ViewHierarchyConstants.TAG_KEY);     // Catch: IllegalArgumentException -> L22
        r8 = 4;     // Catch: IllegalArgumentException -> L22
        goto L15
    L14:
        r8 = null;
    L22:
        r3 = 2;
        goto L24
    L5:
        if (r3 == 304) goto L7;
        Intrinsics.g(this.f48858a, ViewHierarchyConstants.TAG_KEY);
        r3 = r3 + 1000;
        goto L24
    L7:
        Intrinsics.g(this.f48858a, ViewHierarchyConstants.TAG_KEY);
        r6.f48709b.getType();
        goto L24
    }
}
