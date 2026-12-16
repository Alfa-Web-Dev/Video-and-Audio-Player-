package cz.msebera.android.httpclient.entity.mime;

import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.ByteArrayBuffer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractMultipartForm {
    private static final ByteArrayBuffer CR_LF = null;
    private static final ByteArrayBuffer FIELD_SEP = null;
    private static final ByteArrayBuffer TWO_DASHES = null;
    final String boundary;
    final Charset charset;

    static {
        Charset r3 = MIME.DEFAULT_CHARSET;
        FIELD_SEP = encode(r3, ": ");
        CR_LF = encode(r3, "\r\n");
        TWO_DASHES = encode(r3, "--");
    }

    public AbstractMultipartForm(Charset r3, String r4) {
        Args.notNull(r4, "Multipart boundary");
        if (r3 != null) goto L6;
        r3 = MIME.DEFAULT_CHARSET;
    L6:
        this.charset = r3;
        this.boundary = r4;
    }

    private static ByteArrayBuffer encode(Charset r3, String r4) {
        ByteBuffer r5 = r3.encode(CharBuffer.wrap(r4));
        ByteArrayBuffer r6 = new ByteArrayBuffer(r5.remaining());
        r6.append(r5.array(), r5.position(), r5.remaining());
        return r6;
    }

    private static void writeBytes(ByteArrayBuffer r3, OutputStream r4) throws IOException {
        r4.write(r3.buffer(), 0, r3.length());
    }

    protected static void writeField(MinimalField r3, OutputStream r4) throws IOException {
        writeBytes(r3.getName(), r4);
        writeBytes(FIELD_SEP, r4);
        writeBytes(r3.getBody(), r4);
        writeBytes(CR_LF, r4);
    }

    void doWriteTo(OutputStream r5, boolean r6) throws IOException {
        ByteArrayBuffer r3 = encode(this.charset, this.boundary);
        Iterator<FormBodyPart> r4 = getBodyParts().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        FormBodyPart r7 = r4.next();
        writeBytes(TWO_DASHES, r5);
        writeBytes(r3, r5);
        ByteArrayBuffer r8 = CR_LF;
        writeBytes(r8, r5);
        formatMultipartHeader(r7, r5);
        writeBytes(r8, r5);
        if (r6 == false) goto L8;
        r7.getBody().writeTo(r5);
    L8:
        writeBytes(r8, r5);
        goto L4
    L9:
        ByteArrayBuffer r9 = TWO_DASHES;
        writeBytes(r9, r5);
        writeBytes(r3, r5);
        writeBytes(r9, r5);
        writeBytes(CR_LF, r5);
    }

    protected abstract void formatMultipartHeader(FormBodyPart r3, OutputStream r4) throws IOException;

    public abstract List<FormBodyPart> getBodyParts();

    public long getTotalLength() {
        Iterator<FormBodyPart> r3 = getBodyParts().iterator();
        long r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L9;
        long r8 = r3.next().getBody().getContentLength();
        if (r8 < 0) goto L8;
        r4 = r4 + r8;
        goto L4
    L8:
        return -1;
    L9:
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        doWriteTo(r5, false);     // Catch: IOException -> L13
        return r4 + ((long) r5.toByteArray().length);
    L13:
        return -1;
    }

    public void writeTo(OutputStream r3) throws IOException {
        doWriteTo(r3, true);
    }

    private static void writeBytes(String r3, Charset r4, OutputStream r5) throws IOException {
        writeBytes(encode(r4, r3), r5);
    }

    private static void writeBytes(String r3, OutputStream r4) throws IOException {
        writeBytes(encode(MIME.DEFAULT_CHARSET, r3), r4);
    }

    public AbstractMultipartForm(String r3) {
        this(null, r3);
    }

    protected static void writeField(MinimalField r3, Charset r4, OutputStream r5) throws IOException {
        writeBytes(r3.getName(), r4, r5);
        writeBytes(FIELD_SEP, r5);
        writeBytes(r3.getBody(), r4, r5);
        writeBytes(CR_LF, r5);
    }
}
