package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.message.LineFormatter;
import cz.msebera.android.httpclient.params.HttpParams;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class HttpRequestWriter extends AbstractMessageWriter<HttpRequest> {
    public HttpRequestWriter(SessionOutputBuffer r3, LineFormatter r4, HttpParams r5) {
        super(r3, r4, r5);
    }

    @Override // cz.msebera.android.httpclient.impl.io.AbstractMessageWriter
    protected /* bridge */ /* synthetic */ void writeHeadLine(HttpMessage r3) throws IOException {
        writeHeadLine((HttpRequest) r3);
    }

    protected void writeHeadLine(HttpRequest r3) throws IOException {
        this.lineFormatter.formatRequestLine(this.lineBuf, r3.getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
