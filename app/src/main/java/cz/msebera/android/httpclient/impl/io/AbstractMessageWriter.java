package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderIterator;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.io.HttpMessageWriter;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.message.BasicLineFormatter;
import cz.msebera.android.httpclient.message.LineFormatter;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractMessageWriter<T extends HttpMessage> implements HttpMessageWriter<T> {
    protected final CharArrayBuffer lineBuf;
    protected final LineFormatter lineFormatter;
    protected final SessionOutputBuffer sessionBuffer;

    @Deprecated
    public AbstractMessageWriter(SessionOutputBuffer r3, LineFormatter r4, HttpParams r5) {
        Args.notNull(r3, "Session input buffer");
        this.sessionBuffer = r3;
        this.lineBuf = new CharArrayBuffer(128);
        if (r4 != null) goto L6;
        r4 = BasicLineFormatter.INSTANCE;
    L6:
        this.lineFormatter = r4;
    }

    @Override // cz.msebera.android.httpclient.io.HttpMessageWriter
    public void write(T r5) throws IOException, HttpException {
        Args.notNull(r5, "HTTP message");
        writeHeadLine(r5);
        HeaderIterator r6 = r5.headerIterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Header r3 = r6.nextHeader();
        this.sessionBuffer.writeLine(this.lineFormatter.formatHeader(this.lineBuf, r3));
        goto L4
    L6:
        this.lineBuf.clear();
        this.sessionBuffer.writeLine(this.lineBuf);
    }

    protected abstract void writeHeadLine(T r3) throws IOException;

    public AbstractMessageWriter(SessionOutputBuffer r3, LineFormatter r4) {
        this.sessionBuffer = (SessionOutputBuffer) Args.notNull(r3, "Session input buffer");
        if (r4 != null) goto L6;
        r4 = BasicLineFormatter.INSTANCE;
    L6:
        this.lineFormatter = r4;
        this.lineBuf = new CharArrayBuffer(128);
    }
}
