package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f52192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f52193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f52194c;

    public d() {
    }

    public a a() {
        return this.f52192a;
    }

    public boolean b() {
        return this.f52193b;
    }

    public boolean c() {
        return this.f52194c;
    }

    public void a(a r3) {
        this.f52192a = r3;
        b(false);
    }

    public void b(boolean r3) {
        this.f52194c = r3;
    }

    public void a(Exception r3) {
        a(new a(r3));
    }

    public void a(boolean r3) {
        this.f52193b = r3;
    }
}
