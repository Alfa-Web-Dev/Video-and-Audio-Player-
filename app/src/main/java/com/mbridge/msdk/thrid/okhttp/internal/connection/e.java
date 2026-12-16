package com.mbridge.msdk.thrid.okhttp.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOException f56413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f56414b;

    public e(IOException r3) {
        super(r3);
        this.f56413a = r3;
        this.f56414b = r3;
    }

    public void a(IOException r3) {
        com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f56413a, r3);
        this.f56414b = r3;
    }

    public IOException d() {
        return this.f56413a;
    }

    public IOException g() {
        return this.f56414b;
    }
}
