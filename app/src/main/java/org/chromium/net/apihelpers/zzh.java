package org.chromium.net.apihelpers;

import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes7.dex */
final class zzh extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f97708a;

    /* synthetic */ zzh(ByteBuffer r3, zzk r4) {
        this.f97708a = r3;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f97708a.limit();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r5, ByteBuffer r6) {
        if (r6.hasRemaining() == false) goto L11;
        int r3 = r6.remaining();
        ByteBuffer r4 = this.f97708a;
        if (r3 < r4.remaining()) goto L7;
        r6.put(r4);
    L8:
        r5.onReadSucceeded(false);
        return;
    L7:
        int r7 = r4.limit();
        ByteBuffer r8 = (ByteBuffer) r4.limit(r4.position() + r6.remaining());
        r6.put(r4);
        ByteBuffer r9 = (ByteBuffer) r4.limit(r7);
        goto L8
    L11:
        throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r3) {
        ByteBuffer r4 = (ByteBuffer) this.f97708a.position(0);
        r3.onRewindSucceeded();
    }
}
