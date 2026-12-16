package com.vungle.ads.internal.downloader;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f80452a;

    public o(String r3, c r4) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "downloadError");
        super("Template download failed: " + r3 + ", error: " + r4, r4.a());
        this.f80452a = r4;
    }

    public final c a() {
        return this.f80452a;
    }
}
