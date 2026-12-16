package org.chromium.net.internal;

import android.os.Trace;
import java.net.HttpRetryException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
final class zzbb extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzbd f98595a;

    /* synthetic */ zzbb(zzbd r3, zzbc r4) {
        Objects.requireNonNull(r3);
        this.f98595a = r3;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return zzbd.q(this.f98595a);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r7, ByteBuffer r8) {
        zzd.b("CronetFixedModeOutputStream.UploadDataProviderImpl#read");
        int r3 = r8.remaining();     // Catch: Throwable -> L6
        zzbd r4 = this.f98595a;     // Catch: Throwable -> L6
        if (r3 < zzbd.r(r4).remaining()) goto L8;
        r8.put(zzbd.r(r4));     // Catch: Throwable -> L6
        ByteBuffer r9 = (ByteBuffer) zzbd.r(r4).clear();     // Catch: Throwable -> L6
        r7.onReadSucceeded(false);     // Catch: Throwable -> L6
        zzbd.t(r4).b();     // Catch: Throwable -> L6
    L9:
        Trace.endSection();
        return;
    L8:
        int r5 = zzbd.r(r4).limit();     // Catch: Throwable -> L6
        ByteBuffer r6 = (ByteBuffer) zzbd.r(r4).limit(zzbd.r(r4).position() + r8.remaining());     // Catch: Throwable -> L6
        r8.put(zzbd.r(r4));     // Catch: Throwable -> L6
        ByteBuffer r10 = (ByteBuffer) zzbd.r(r4).limit(r5);     // Catch: Throwable -> L6
        r7.onReadSucceeded(false);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r4) {
        r4.onRewindError(new HttpRetryException("Cannot retry streamed Http body", -1));
    }
}
