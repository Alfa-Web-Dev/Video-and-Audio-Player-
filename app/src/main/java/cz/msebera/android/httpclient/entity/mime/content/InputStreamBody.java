package cz.msebera.android.httpclient.entity.mime.content;

import cz.msebera.android.httpclient.entity.ContentType;
import cz.msebera.android.httpclient.entity.mime.MIME;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class InputStreamBody extends AbstractContentBody {
    private final String filename;
    private final InputStream in;

    @Deprecated
    public InputStreamBody(InputStream r3, String r4, String r5) {
        this(r3, ContentType.create(r4), r5);
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return -1;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentBody
    public String getFilename() {
        return this.filename;
    }

    public InputStream getInputStream() {
        return this.in;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getTransferEncoding() {
        return MIME.ENC_BINARY;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentBody
    public void writeTo(OutputStream r4) throws IOException {
        Args.notNull(r4, "Output stream");
        byte[] r3 = new byte[4096];     // Catch: Throwable -> L7
    L4:
        int r5 = this.in.read(r3);     // Catch: Throwable -> L7
        if (r5 == (-1)) goto L9;
        r4.write(r3, 0, r5);     // Catch: Throwable -> L7
        goto L4
    L9:
        r4.flush();     // Catch: Throwable -> L7
        this.in.close();
        return;
    L7:
        th = move-exception;
        this.in.close();
        throw th;
    }

    public InputStreamBody(InputStream r3, String r4) {
        this(r3, ContentType.DEFAULT_BINARY, r4);
    }

    public InputStreamBody(InputStream r3, ContentType r4, String r5) {
        super(r4);
        Args.notNull(r3, "Input stream");
        this.in = r3;
        this.filename = r5;
    }

    public InputStreamBody(InputStream r3, ContentType r4) {
        this(r3, r4, null);
    }
}
