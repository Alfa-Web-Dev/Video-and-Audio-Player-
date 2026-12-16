package cz.msebera.android.httpclient.entity.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class HttpBrowserCompatibleMultipart extends AbstractMultipartForm {
    private final List<FormBodyPart> parts;

    public HttpBrowserCompatibleMultipart(Charset r3, String r4, List<FormBodyPart> r5) {
        super(r3, r4);
        this.parts = r5;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.AbstractMultipartForm
    protected void formatMultipartHeader(FormBodyPart r4, OutputStream r5) throws IOException {
        Header r3 = r4.getHeader();
        AbstractMultipartForm.writeField(r3.getField("Content-Disposition"), this.charset, r5);
        if (r4.getBody().getFilename() == null) goto L6;
        AbstractMultipartForm.writeField(r3.getField("Content-Type"), this.charset, r5);
        return;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.AbstractMultipartForm
    public List<FormBodyPart> getBodyParts() {
        return this.parts;
    }
}
