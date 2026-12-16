package cz.msebera.android.httpclient.client.entity;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.entity.HttpEntityWrapper;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class DecompressingEntity extends HttpEntityWrapper {
    private static final int BUFFER_SIZE = 2048;
    private InputStream content;
    private final InputStreamFactory inputStreamFactory;

    public DecompressingEntity(HttpEntity r3, InputStreamFactory r4) {
        super(r3);
        this.inputStreamFactory = r4;
    }

    private InputStream getDecompressingStream() throws IOException {
        return new LazyDecompressingInputStream(this.wrappedEntity.getContent(), this.inputStreamFactory);
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException {
        if (this.wrappedEntity.isStreaming() == false) goto L10;
        if (this.content != null) goto L8;
        this.content = getDecompressingStream();
    L8:
        return this.content;
    L10:
        return getDecompressingStream();
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public Header getContentEncoding() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return -1;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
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
