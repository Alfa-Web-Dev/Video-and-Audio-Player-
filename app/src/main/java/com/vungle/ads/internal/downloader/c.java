package com.vungle.ads.internal.downloader;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f80426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80427c;

    public c(int r3, Throwable r4, int r5) {
        Intrinsics.h(r4, "cause");
        this.f80425a = r3;
        this.f80426b = r4;
        this.f80427c = r5;
    }

    public final Throwable a() {
        return this.f80426b;
    }

    public final int b() {
        return this.f80427c;
    }

    public final int c() {
        return this.f80425a;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("DownloadError(serverCode=");
        r3.append(this.f80425a);
        r3.append(", reason=");
        r3.append(this.f80427c);
        r3.append(", cause=");
        r3.append(this.f80426b);
        r3.append(')');
        return r3.toString();
    }
}
