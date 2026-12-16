package org.chromium.net.internal;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.Objects;
import org.chromium.net.ExperimentalCronetEngine;

/* JADX INFO: loaded from: classes7.dex */
public final class zzbj implements URLStreamHandlerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExperimentalCronetEngine f98627a;

    public zzbj(ExperimentalCronetEngine r3) {
        Objects.requireNonNull(r3, "CronetEngine is null.");
        this.f98627a = r3;
    }

    @Override // java.net.URLStreamHandlerFactory
    public final URLStreamHandler createURLStreamHandler(String r3) {
        if ("http".equals(r3) == true) goto L10;
        if ("https".equals(r3) == true) goto L10;
        return null;
    L10:
        return new zzbg(this.f98627a);
    }
}
