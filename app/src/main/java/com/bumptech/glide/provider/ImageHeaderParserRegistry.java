package com.bumptech.glide.provider;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageHeaderParserRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25382a;

    public ImageHeaderParserRegistry() {
        this.f25382a = new ArrayList();
    }

    public synchronized void a(ImageHeaderParser r3) {
        monitor-enter(this);
        this.f25382a.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized List b() {
        monitor-enter(this);
        List r3 = this.f25382a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
