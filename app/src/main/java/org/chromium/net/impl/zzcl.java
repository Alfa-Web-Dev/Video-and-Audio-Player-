package org.chromium.net.impl;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzcl implements URLStreamHandlerFactory {
    zzcl(JavaCronetEngine r3) {
        Objects.requireNonNull(r3);
    }

    @Override // java.net.URLStreamHandlerFactory
    public final URLStreamHandler createURLStreamHandler(String r3) {
        return null;
    }
}
