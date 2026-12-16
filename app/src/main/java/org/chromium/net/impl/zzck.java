package org.chromium.net.impl;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes7.dex */
final class zzck implements ThreadFactory {
    zzck(JavaCronetEngine r3) {
        Objects.requireNonNull(r3);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r3) {
        return Executors.defaultThreadFactory().newThread(new zzcj(this, r3));
    }
}
