package org.apache.http.impl.entity;

import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.entity.ContentLengthStrategy;

/* JADX INFO: loaded from: classes7.dex */
public class StrictContentLengthStrategy implements ContentLengthStrategy {
    public StrictContentLengthStrategy() {
    }

    @Override // org.apache.http.entity.ContentLengthStrategy
    public long determineLength(HttpMessage r5) throws HttpException {
        if (r5 == null) goto L26;
        Header r3 = r5.getFirstHeader("Transfer-Encoding");
        Header r4 = r5.getFirstHeader("Content-Length");
        if (r3 == null) goto L18;
        String r6 = r3.getValue();
        if ("chunked".equalsIgnoreCase(r6) == false) goto L14;
        if (r5.getProtocolVersion().lessEquals(HttpVersion.HTTP_1_0) == true) goto L11;
        return -2;
    L11:
        StringBuffer r7 = new StringBuffer();
        r7.append("Chunked transfer encoding not allowed for ");
        r7.append(r5.getProtocolVersion());
        throw new ProtocolException(r7.toString());
    L14:
        if ("identity".equalsIgnoreCase(r6) == false) goto L16;
        return -1;
    L16:
        StringBuffer r8 = new StringBuffer();
        r8.append("Unsupported transfer encoding: ");
        r8.append(r6);
        throw new ProtocolException(r8.toString());
    L18:
        if (r4 == null) goto L24;
        String r9 = r4.getValue();
        return Long.parseLong(r9);
    L22:
        StringBuffer r10 = new StringBuffer();
        r10.append("Invalid content length: ");
        r10.append(r9);
        throw new ProtocolException(r10.toString());
    L24:
        return -1;
    L26:
        throw new IllegalArgumentException("HTTP message may not be null");
    }
}
