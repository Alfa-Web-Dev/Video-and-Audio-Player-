package cz.msebera.android.httpclient.entity.mime.content;

import cz.msebera.android.httpclient.entity.ContentType;
import cz.msebera.android.httpclient.entity.mime.MIME;
import cz.msebera.android.httpclient.util.Args;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class FileBody extends AbstractContentBody {
    private final File file;
    private final String filename;

    @Deprecated
    public FileBody(File r3, String r4, String r5, String r6) {
        this(r3, ContentType.create(r5, r6), r4);
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return this.file.length();
    }

    public File getFile() {
        return this.file;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentBody
    public String getFilename() {
        return this.filename;
    }

    public InputStream getInputStream() throws IOException {
        return new FileInputStream(this.file);
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getTransferEncoding() {
        return MIME.ENC_BINARY;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentBody
    public void writeTo(OutputStream r5) throws IOException {
        Args.notNull(r5, "Output stream");
        FileInputStream r3 = new FileInputStream(this.file);
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L7
    L4:
        int r6 = r3.read(r4);     // Catch: Throwable -> L7
        if (r6 == (-1)) goto L9;
        r5.write(r4, 0, r6);     // Catch: Throwable -> L7
        goto L4
    L9:
        r5.flush();     // Catch: Throwable -> L7
        r3.close();
        return;
    L7:
        th = move-exception;
        r3.close();
        throw th;
    }

    @Deprecated
    public FileBody(File r3, String r4, String r5) {
        this(r3, null, r4, r5);
    }

    @Deprecated
    public FileBody(File r3, String r4) {
        this(r3, ContentType.create(r4), null);
    }

    public FileBody(File r3) {
        ContentType r4 = ContentType.DEFAULT_BINARY;
        if (r3 == null) goto L5;
        String r5 = r3.getName();
    L6:
        this(r3, r4, r5);
        return;
    L5:
        r5 = null;
        goto L6
    }

    public FileBody(File r3, ContentType r4, String r5) {
        super(r4);
        Args.notNull(r3, "File");
        this.file = r3;
        if (r5 != null) goto L5;
        r5 = r3.getName();
    L5:
        this.filename = r5;
    }

    public FileBody(File r3, ContentType r4) {
        if (r3 == null) goto L4;
        String r5 = r3.getName();
    L5:
        this(r3, r4, r5);
        return;
    L4:
        r5 = null;
        goto L5
    }
}
