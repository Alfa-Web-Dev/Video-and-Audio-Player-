package org.apache.http.impl.io;

import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.io.HttpMessageWriter;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.message.BasicLineFormatter;
import org.apache.http.message.LineFormatter;
import org.apache.http.params.HttpParams;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMessageWriter implements HttpMessageWriter {
    protected final CharArrayBuffer lineBuf;
    protected final LineFormatter lineFormatter;
    protected final SessionOutputBuffer sessionBuffer;

    public AbstractMessageWriter(SessionOutputBuffer r3, LineFormatter r4, HttpParams r5) {
        if (r3 == null) goto L11;
        this.sessionBuffer = r3;
        this.lineBuf = new CharArrayBuffer(128);
        if (r4 != null) goto L8;
        r4 = BasicLineFormatter.DEFAULT;
    L8:
        this.lineFormatter = r4;
        return;
    L11:
        throw new IllegalArgumentException("Session input buffer may not be null");
    }

    @Override // org.apache.http.io.HttpMessageWriter
    public void write(HttpMessage r5) throws IOException, HttpException {
        if (r5 == null) goto L10;
        writeHeadLine(r5);
        HeaderIterator r6 = r5.headerIterator();
    L5:
        if (r6.hasNext() == false) goto L7;
        Header r3 = (Header) r6.next();
        this.sessionBuffer.writeLine(this.lineFormatter.formatHeader(this.lineBuf, r3));
        goto L5
    L7:
        this.lineBuf.clear();
        this.sessionBuffer.writeLine(this.lineBuf);
        return;
    L10:
        throw new IllegalArgumentException("HTTP message may not be null");
    }

    protected abstract void writeHeadLine(HttpMessage r3) throws IOException;
}
