package org.chromium.net.apihelpers;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
final class zzj extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile FileChannel f97709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzi f97710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f97711c;

    /* synthetic */ zzj(zzi r3, zzk r4) {
        this.f97711c = new Object();
        this.f97710b = r3;
    }

    private final FileChannel d() {
        if (this.f97709a != null) goto L16;
        Object r3 = this.f97711c;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f97709a != null) goto L11;
        this.f97709a = this.f97710b.zza();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L16:
        return this.f97709a;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileChannel r3 = this.f97709a;
        if (r3 == null) goto L6;
        r3.close();
        return;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return d().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r4, ByteBuffer r5) {
        if (r5.hasRemaining() == false) goto L13;
        FileChannel r3 = d();
    L5:
        int r6 = r3.read(r5);
        if (r6 == (-1)) goto L10;
        if (r6 == 0) goto L5;
    L10:
        r4.onReadSucceeded(false);
        return;
    L13:
        throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r4) {
        d().position(0);
        r4.onRewindSucceeded();
    }
}
