package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
public final class zzey extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UploadDataProvider f98285a;

    public zzey(UploadDataProvider r3) {
        this.f98285a = r3;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f98285a.close();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f98285a.getLength();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r3, ByteBuffer r4) {
        this.f98285a.read(r3, r4);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r3) {
        this.f98285a.rewind(r3);
    }
}
