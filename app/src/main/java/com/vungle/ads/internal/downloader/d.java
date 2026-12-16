package com.vungle.ads.internal.downloader;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80428a;

    public d() {
    }

    public final int a() {
        return this.f80428a;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Progress(status=");
        r3.append(this.f80428a);
        r3.append(')');
        return r3.toString();
    }

    public final void a(int r3) {
        this.f80428a = r3;
    }
}
