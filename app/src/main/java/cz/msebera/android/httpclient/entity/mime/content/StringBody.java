package cz.msebera.android.httpclient.entity.mime.content;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.entity.ContentType;
import cz.msebera.android.httpclient.entity.mime.MIME;
import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes6.dex */
public class StringBody extends AbstractContentBody {
    private final byte[] content;

    @Deprecated
    public StringBody(String r3, String r4, Charset r5) throws UnsupportedEncodingException {
        if (r5 != null) goto L5;
        r5 = Consts.ASCII;
    L5:
        this(r3, ContentType.create(r4, r5));
    }

    @Deprecated
    public static StringBody create(String r3, String r4, Charset r5) throws IllegalArgumentException {
        return new StringBody(r3, r4, r5);
    L4:
        e = move-exception;
        throw new IllegalArgumentException("Charset " + r5 + " is not supported", e);
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return this.content.length;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentBody
    public String getFilename() {
        return null;
    }

    public Reader getReader() {
        Charset r3 = getContentType().getCharset();
        ByteArrayInputStream r4 = new ByteArrayInputStream(this.content);
        if (r3 != null) goto L7;
        r3 = Consts.ASCII;
    L7:
        return new InputStreamReader(r4, r3);
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentDescriptor
    public String getTransferEncoding() {
        return MIME.ENC_8BIT;
    }

    @Override // cz.msebera.android.httpclient.entity.mime.content.ContentBody
    public void writeTo(OutputStream r5) throws IOException {
        Args.notNull(r5, "Output stream");
        ByteArrayInputStream r3 = new ByteArrayInputStream(this.content);
        byte[] r4 = new byte[4096];
    L3:
        int r6 = r3.read(r4);
        if (r6 == (-1)) goto L6;
        r5.write(r4, 0, r6);
        goto L3
    L6:
        r5.flush();
    }

    @Deprecated
    public StringBody(String r3, Charset r4) throws UnsupportedEncodingException {
        this(r3, "text/plain", r4);
    }

    @Deprecated
    public StringBody(String r3) throws UnsupportedEncodingException {
        this(r3, "text/plain", Consts.ASCII);
    }

    @Deprecated
    public static StringBody create(String r3, Charset r4) throws IllegalArgumentException {
        return create(r3, null, r4);
    }

    public StringBody(String r3, ContentType r4) {
        super(r4);
        Args.notNull(r3, DataTypes.OBJ_TEXT);
        Charset r5 = r4.getCharset();
        if (r5 != null) goto L6;
        r5 = Consts.ASCII;
    L6:
        this.content = r3.getBytes(r5);
    }

    @Deprecated
    public static StringBody create(String r3) throws IllegalArgumentException {
        return create(r3, null, null);
    }
}
