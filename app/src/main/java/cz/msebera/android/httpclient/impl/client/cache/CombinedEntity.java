package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.client.cache.Resource;
import cz.msebera.android.httpclient.entity.AbstractHttpEntity;
import cz.msebera.android.httpclient.util.Args;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;

/* JADX INFO: loaded from: classes6.dex */
class CombinedEntity extends AbstractHttpEntity {
    private final InputStream combinedStream;
    private final Resource resource;

    class ResourceStream extends FilterInputStream {
        final /* synthetic */ CombinedEntity this$0;

        protected ResourceStream(CombinedEntity r3, InputStream r4) {
            this.this$0 = r3;
            super(r4);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();     // Catch: Throwable -> L5
            CombinedEntity.access$000(this.this$0);
            return;
        L5:
            th = move-exception;
            CombinedEntity.access$000(this.this$0);
            throw th;
        }
    }

    CombinedEntity(Resource r3, InputStream r4) throws IOException {
        this.resource = r3;
        this.combinedStream = new SequenceInputStream(new ResourceStream(this, r3.getInputStream()), r4);
    }

    static /* synthetic */ void access$000(CombinedEntity r3) {
        r3.dispose();
    }

    private void dispose() {
        this.resource.dispose();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException, IllegalStateException {
        return this.combinedStream;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return -1;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r5) throws IOException {
        Args.notNull(r5, "Output stream");
        InputStream r3 = getContent();
        byte[] r4 = new byte[2048];     // Catch: Throwable -> L8
    L4:
        int r6 = r3.read(r4);     // Catch: Throwable -> L8
        if (r6 == (-1)) goto L10;
        r5.write(r4, 0, r6);     // Catch: Throwable -> L8
        goto L4
    L10:
        r3.close();
        return;
    L8:
        th = move-exception;
        r3.close();
        throw th;
    }
}
