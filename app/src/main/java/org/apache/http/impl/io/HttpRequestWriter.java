package org.apache.http.impl.io;

import java.io.IOException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.message.LineFormatter;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class HttpRequestWriter extends AbstractMessageWriter {
    public HttpRequestWriter(SessionOutputBuffer r3, LineFormatter r4, HttpParams r5) {
        super(r3, r4, r5);
    }

    @Override // org.apache.http.impl.io.AbstractMessageWriter
    protected void writeHeadLine(HttpMessage r3) throws IOException {
        this.lineFormatter.formatRequestLine(this.lineBuf, ((HttpRequest) r3).getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
