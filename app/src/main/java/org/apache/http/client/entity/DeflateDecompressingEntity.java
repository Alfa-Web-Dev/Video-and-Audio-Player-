package org.apache.http.client.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

/* JADX INFO: loaded from: classes7.dex */
public class DeflateDecompressingEntity extends DecompressingEntity {
    public DeflateDecompressingEntity(HttpEntity r3) {
        super(r3);
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public long getContentLength() {
        return -1;
    }

    @Override // org.apache.http.client.entity.DecompressingEntity
    InputStream getDecompressingInputStream(InputStream r11) throws IOException {
        byte[] r3 = new byte[6];
        PushbackInputStream r4 = new PushbackInputStream(r11, 6);
        int r12 = r4.read(r3);
        if (r12 == (-1)) goto L26;
        byte[] r5 = new byte[1];
        Inflater r6 = new Inflater();
    L27:
        int r8 = r6.inflate(r5);     // Catch: DataFormatException -> L23
        if (r8 != 0) goto L18;
        if (r6.finished() == true) goto L17;
        if (r6.needsDictionary() == true) goto L18;
        if (r6.needsInput() == false) goto L27;
        r6.setInput(r3);     // Catch: DataFormatException -> L23
        goto L27
    L17:
        throw new IOException("Unable to read the response");     // Catch: DataFormatException -> L23
    L18:
        if (r8 == (-1)) goto L22;
        r4.unread(r3, 0, r12);     // Catch: DataFormatException -> L23
        return new InflaterInputStream(r4);
    L22:
        throw new IOException("Unable to read the response");     // Catch: DataFormatException -> L23
    L23:
        r4.unread(r3, 0, r12);
        return new InflaterInputStream(r4, new Inflater(true));
    L26:
        throw new IOException("Unable to read the response");
    }
}
