package org.apache.http.impl.io;

import java.io.IOException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpResponse;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.message.LineFormatter;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class HttpResponseWriter extends AbstractMessageWriter {
    public HttpResponseWriter(SessionOutputBuffer r3, LineFormatter r4, HttpParams r5) {
        super(r3, r4, r5);
    }

    @Override // org.apache.http.impl.io.AbstractMessageWriter
    protected void writeHeadLine(HttpMessage r3) throws IOException {
        this.lineFormatter.formatStatusLine(this.lineBuf, ((HttpResponse) r3).getStatusLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
