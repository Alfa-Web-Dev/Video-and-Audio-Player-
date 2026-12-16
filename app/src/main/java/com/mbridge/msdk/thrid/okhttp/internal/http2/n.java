package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f56676a;

    public n(b r3) {
        super("stream was reset: " + r3);
        this.f56676a = r3;
    }
}
