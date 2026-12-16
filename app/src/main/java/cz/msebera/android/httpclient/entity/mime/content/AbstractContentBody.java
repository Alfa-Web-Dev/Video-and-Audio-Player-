package cz.msebera.android.httpclient.entity.mime.content;

import cz.msebera.android.httpclient.entity.ContentType;
import cz.msebera.android.httpclient.util.Args;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractContentBody implements ContentBody {
    private final ContentType contentType;

    public AbstractContentBody(ContentType r3) {
        Args.notNull(r3, "Content type");
        this.contentType = r3;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getCharset() {
        Charset r3 = this.contentType.getCharset();
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.name();
    }

    public ContentType getContentType() {
        return this.contentType;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getMediaType() {
        String r3 = this.contentType.getMimeType();
        int r4 = r3.indexOf(47);
        if (r4 != (-1)) goto L5;
        return r3;
    L5:
        return r3.substring(0, r4);
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getMimeType() {
        return this.contentType.getMimeType();
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getSubType() {
        String r3 = this.contentType.getMimeType();
        int r4 = r3.indexOf(47);
        if (r4 != (-1)) goto L5;
        return null;
    L5:
        return r3.substring(r4 + 1);
    }

    @Deprecated
    public AbstractContentBody(String r3) {
        this(ContentType.parse(r3));
    }
}
