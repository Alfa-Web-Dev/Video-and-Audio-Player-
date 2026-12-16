package org.apache.http.impl.entity;

import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.entity.ContentLengthStrategy;

/* JADX INFO: loaded from: classes7.dex */
public class LaxContentLengthStrategy implements ContentLengthStrategy {
    public LaxContentLengthStrategy() {
    }

    @Override // org.apache.http.entity.ContentLengthStrategy
    public long determineLength(HttpMessage r11) throws HttpException {
        if (r11 == null) goto L61;
        boolean r3 = r11.getParams().isParameterTrue("http.protocol.strict-transfer-encoding");
        Header r4 = r11.getFirstHeader("Transfer-Encoding");
        Header r5 = r11.getFirstHeader("Content-Length");
        if (r4 != null) goto L62;
        if (r5 == null) goto L59;
        Header[] r12 = r11.getHeaders("Content-Length");
        if (r3 == true) goto L42;
    L46:
        int r6 = r12.length - 1;
    L47:
        if (r6 < 0) goto L55;
        Header r7 = r12[r6];
        long r8 = Long.parseLong(r7.getValue());     // Catch: NumberFormatException -> L51
    L57:
        if (r8 < 0) goto L59;
        return r8;
    L51:
        if (r3 == true) goto L53;
        r6 = r6 - 1;
        goto L47
    L53:
        StringBuffer r9 = new StringBuffer();
        r9.append("Invalid content length: ");
        r9.append(r7.getValue());
        throw new ProtocolException(r9.toString());
    L55:
        r8 = -1;
        goto L57
    L42:
        if (r12.length <= 1) goto L46;
        throw new ProtocolException("Multiple content length headers");
    L59:
        return -1;
    L62:
        HeaderElement[] r13 = r4.getElements();     // Catch: ParseException -> L35
        if (r3 == false) goto L23;
        int r10 = 0;
    L10:
        if (r10 >= r13.length) goto L23;
        String r14 = r13[r10].getName();
        if (r14 == null) goto L22;
        if (r14.length() <= 0) goto L22;
        if (r14.equalsIgnoreCase("chunked") == true) goto L22;
        if (r14.equalsIgnoreCase("identity") == true) goto L22;
        StringBuffer r15 = new StringBuffer();
        r15.append("Unsupported transfer encoding: ");
        r15.append(r14);
        throw new ProtocolException(r15.toString());
    L22:
        r10 = r10 + 1;
    L23:
        int r16 = r13.length;
        if ("identity".equalsIgnoreCase(r4.getValue()) == false) goto L26;
        return -1;
    L26:
        if (r16 > 0) goto L28;
    L31:
        if (r3 == true) goto L34;
        return -1;
    L34:
        throw new ProtocolException("Chunk-encoding must be the last one applied");
    L28:
        if ("chunked".equalsIgnoreCase(r13[r16 - 1].getName()) == false) goto L31;
        return -2;
    L35:
        e = move-exception;
        StringBuffer r17 = new StringBuffer();
        r17.append("Invalid Transfer-Encoding header value: ");
        r17.append(r4);
        throw new ProtocolException(r17.toString(), e);
    L61:
        throw new IllegalArgumentException("HTTP message may not be null");
    }
}
