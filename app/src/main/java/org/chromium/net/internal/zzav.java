package org.chromium.net.internal;

import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
final class zzav extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzax f98580a;

    /* synthetic */ zzav(zzax r3, zzaw r4) {
        Objects.requireNonNull(r3);
        this.f98580a = r3;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        zzax r3 = this.f98580a;
        if (zzax.q(r3) != (-1)) goto L10;
        boolean r4 = zzax.t(r3);
        ByteBuffer r5 = zzax.r(r3);
        if (r4 == false) goto L9;
        int r6 = r5.limit();
    L8:
        return r6;
    L9:
        r6 = r5.position();
        goto L8
    L10:
        r6 = zzax.q(r3);
        goto L8
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r5, ByteBuffer r6) {
        zzd.b("CronetBufferedOutputStream.UploadDataProviderImpl#read");
        int r3 = r6.remaining();     // Catch: Throwable -> L6
        zzax r4 = this.f98580a;     // Catch: Throwable -> L6
        if (r3 >= zzax.r(r4).remaining()) goto L8;
        r6.put(zzax.r(r4).array(), zzax.r(r4).position(), r3);     // Catch: Throwable -> L6
        ByteBuffer r7 = (ByteBuffer) zzax.r(r4).position(zzax.r(r4).position() + r3);     // Catch: Throwable -> L6
    L9:
        r5.onReadSucceeded(false);     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L8:
        r6.put(zzax.r(r4));     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L14
    L16:
        throw th;
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r3) {
        zzd.b("CronetBufferedOutputStream.UploadDataProviderImpl#rewind");
        ByteBuffer r4 = (ByteBuffer) zzax.r(this.f98580a).position(0);     // Catch: Throwable -> L6
        r3.onRewindSucceeded();     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }
}
