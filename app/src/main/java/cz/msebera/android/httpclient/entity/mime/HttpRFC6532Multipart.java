package cz.msebera.android.httpclient.entity.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class HttpRFC6532Multipart extends AbstractMultipartForm {
    private final List<FormBodyPart> parts;

    public HttpRFC6532Multipart(Charset r3, String r4, List<FormBodyPart> r5) {
        super(r3, r4);
        this.parts = r5;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.AbstractMultipartForm
    protected void formatMultipartHeader(FormBodyPart r3, OutputStream r4) throws IOException {
        Iterator<MinimalField> r5 = r3.getHeader().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        AbstractMultipartForm.writeField(r5.next(), MIME.UTF8_CHARSET, r4);
        goto L4
    }

    @Override // cz.msebera.android.httpclient.entity.mime.AbstractMultipartForm
    public List<FormBodyPart> getBodyParts() {
        return this.parts;
    }
}
