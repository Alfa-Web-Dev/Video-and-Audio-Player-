package cz.msebera.android.httpclient.entity.mime;

import cz.msebera.android.httpclient.entity.ContentType;
import cz.msebera.android.httpclient.entity.mime.content.AbstractContentBody;
import cz.msebera.android.httpclient.entity.mime.content.ContentBody;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
public class FormBodyPart {
    private final ContentBody body;
    private final Header header;
    private final String name;

    FormBodyPart(String r3, ContentBody r4, Header r5) {
        Args.notNull(r3, "Name");
        Args.notNull(r4, "Body");
        this.name = r3;
        this.body = r4;
        if (r5 != null) goto L6;
        r5 = new Header();
    L6:
        this.header = r5;
    }

    public void addField(String r3, String r4) {
        Args.notNull(r3, "Field name");
        this.header.addField(new MinimalField(r3, r4));
    }

    @Deprecated
    protected void generateContentDisp(ContentBody r4) {
        StringBuilder r3 = new StringBuilder();
        r3.append("form-data; name=\"");
        r3.append(getName());
        r3.append("\"");
        if (r4.getFilename() == null) goto L5;
        r3.append("; filename=\"");
        r3.append(r4.getFilename());
        r3.append("\"");
    L5:
        addField("Content-Disposition", r3.toString());
    }

    @Deprecated
    protected void generateContentType(ContentBody r4) {
        if ((r4 instanceof AbstractContentBody) == false) goto L5;
        ContentType r3 = ((AbstractContentBody) r4).getContentType();
    L7:
        if (r3 == null) goto L10;
        addField("Content-Type", r3.toString());
        return;
    L10:
        StringBuilder r5 = new StringBuilder();
        r5.append(r4.getMimeType());
        if (r4.getCharset() == null) goto L13;
        r5.append("; charset=");
        r5.append(r4.getCharset());
    L13:
        addField("Content-Type", r5.toString());
        return;
    L5:
        r3 = null;
        goto L7
    }

    @Deprecated
    protected void generateTransferEncoding(ContentBody r3) {
        addField(MIME.CONTENT_TRANSFER_ENC, r3.getTransferEncoding());
    }

    public ContentBody getBody() {
        return this.body;
    }

    public Header getHeader() {
        return this.header;
    }

    public String getName() {
        return this.name;
    }

    @Deprecated
    public FormBodyPart(String r3, ContentBody r4) {
        Args.notNull(r3, "Name");
        Args.notNull(r4, "Body");
        this.name = r3;
        this.body = r4;
        this.header = new Header();
        generateContentDisp(r4);
        generateContentType(r4);
        generateTransferEncoding(r4);
    }
}
