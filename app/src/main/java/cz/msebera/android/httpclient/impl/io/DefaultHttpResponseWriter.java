package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.message.LineFormatter;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultHttpResponseWriter extends AbstractMessageWriter<HttpResponse> {
    public DefaultHttpResponseWriter(SessionOutputBuffer r3, LineFormatter r4) {
        super(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.impl.io.AbstractMessageWriter
    protected /* bridge */ /* synthetic */ void writeHeadLine(HttpMessage r3) throws IOException {
        writeHeadLine((HttpResponse) r3);
    }

    public DefaultHttpResponseWriter(SessionOutputBuffer r3) {
        super(r3, null);
    }

    protected void writeHeadLine(HttpResponse r3) throws IOException {
        this.lineFormatter.formatStatusLine(this.lineBuf, r3.getStatusLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
