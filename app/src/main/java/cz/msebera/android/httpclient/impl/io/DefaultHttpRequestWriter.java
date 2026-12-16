package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.message.LineFormatter;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultHttpRequestWriter extends AbstractMessageWriter<HttpRequest> {
    public DefaultHttpRequestWriter(SessionOutputBuffer r3, LineFormatter r4) {
        super(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.impl.io.AbstractMessageWriter
    protected /* bridge */ /* synthetic */ void writeHeadLine(HttpMessage r3) throws IOException {
        writeHeadLine((HttpRequest) r3);
    }

    public DefaultHttpRequestWriter(SessionOutputBuffer r3) {
        this(r3, null);
    }

    protected void writeHeadLine(HttpRequest r3) throws IOException {
        this.lineFormatter.formatRequestLine(this.lineBuf, r3.getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
