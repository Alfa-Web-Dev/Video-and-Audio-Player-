package org.chromium.net.internal;

import android.os.Trace;
import java.net.HttpRetryException;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
final class zzay extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzba f98587a;

    /* synthetic */ zzay(zzba r3, zzaz r4) {
        Objects.requireNonNull(r3);
        this.f98587a = r3;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return -1;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r6, ByteBuffer r7) {
        zzd.b("CronetChunkedOutputStream.UploadDataProviderImpl#read");
        int r3 = r7.remaining();     // Catch: Throwable -> L8
        zzba r4 = this.f98587a;     // Catch: Throwable -> L8
        if (r3 < zzba.q(r4).remaining()) goto L10;
        r7.put(zzba.q(r4));     // Catch: Throwable -> L8
        ByteBuffer r8 = (ByteBuffer) zzba.q(r4).clear();     // Catch: Throwable -> L8
        r6.onReadSucceeded(zzba.t(r4));     // Catch: Throwable -> L8
        if (zzba.t(r4) == true) goto L11;
        zzba.r(r4).b();     // Catch: Throwable -> L8
    L11:
        Trace.endSection();
        return;
    L10:
        int r5 = zzba.q(r4).limit();     // Catch: Throwable -> L8
        ByteBuffer r9 = (ByteBuffer) zzba.q(r4).limit(zzba.q(r4).position() + r7.remaining());     // Catch: Throwable -> L8
        r7.put(zzba.q(r4));     // Catch: Throwable -> L8
        ByteBuffer r10 = (ByteBuffer) zzba.q(r4).limit(r5);     // Catch: Throwable -> L8
        r6.onReadSucceeded(false);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L15
    L17:
        throw th;
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r4) {
        r4.onRewindError(new HttpRetryException("Cannot retry streamed Http body", -1));
    }
}
