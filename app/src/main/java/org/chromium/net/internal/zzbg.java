package org.chromium.net.internal;

import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import org.chromium.net.ExperimentalCronetEngine;

/* JADX INFO: loaded from: classes7.dex */
final class zzbg extends URLStreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExperimentalCronetEngine f98619a;

    public zzbg(ExperimentalCronetEngine r3) {
        this.f98619a = r3;
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL r3) {
        return this.f98619a.openConnection(r3);
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL r3, Proxy r4) {
        return this.f98619a.openConnection(r3, r4);
    }
}
