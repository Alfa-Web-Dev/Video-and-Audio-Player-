package org.apache.http.message;

import org.apache.http.HttpRequest;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHttpRequest extends AbstractHttpMessage implements HttpRequest {
    private final String method;
    private RequestLine requestline;
    private final String uri;

    public BasicHttpRequest(String r3, String r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.method = r3;
        this.uri = r4;
        this.requestline = null;
        return;
    L8:
        throw new IllegalArgumentException("Request URI may not be null");
    L10:
        throw new IllegalArgumentException("Method name may not be null");
    }

    @Override // org.apache.http.HttpMessage
    public ProtocolVersion getProtocolVersion() {
        return getRequestLine().getProtocolVersion();
    }

    @Override // org.apache.http.HttpRequest
    public RequestLine getRequestLine() {
        if (this.requestline != null) goto L6;
        ProtocolVersion r3 = HttpProtocolParams.getVersion(getParams());
        this.requestline = new BasicRequestLine(this.method, this.uri, r3);
    L6:
        return this.requestline;
    }

    public String toString() {
        StringBuffer r3 = new StringBuffer();
        r3.append(this.method);
        r3.append(" ");
        r3.append(this.uri);
        r3.append(" ");
        r3.append(this.headergroup);
        return r3.toString();
    }

    public BasicHttpRequest(String r3, String r4, ProtocolVersion r5) {
        this(new BasicRequestLine(r3, r4, r5));
    }

    public BasicHttpRequest(RequestLine r3) {
        if (r3 == null) goto L7;
        this.requestline = r3;
        this.method = r3.getMethod();
        this.uri = r3.getUri();
        return;
    L7:
        throw new IllegalArgumentException("Request line may not be null");
    }
}
