package org.apache.http.impl.client;

import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.HttpRequest;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class RequestWrapper extends AbstractHttpMessage implements HttpUriRequest {
    private int execCount;
    private String method;
    private final HttpRequest original;
    private URI uri;
    private ProtocolVersion version;

    public RequestWrapper(HttpRequest r5) throws ProtocolException {
        if (r5 == null) goto L16;
        this.original = r5;
        setParams(r5.getParams());
        setHeaders(r5.getAllHeaders());
        if ((r5 instanceof HttpUriRequest) == false) goto L7;
        HttpUriRequest r6 = (HttpUriRequest) r5;
        this.uri = r6.getURI();
        this.method = r6.getMethod();
        this.version = null;
    L10:
        this.execCount = 0;
        return;
    L7:
        RequestLine r3 = r5.getRequestLine();
        this.uri = new URI(r3.getUri());     // Catch: URISyntaxException -> L12
        this.method = r3.getMethod();
        this.version = r5.getProtocolVersion();
    L12:
        e = move-exception;
        throw new ProtocolException("Invalid request URI: " + r3.getUri(), e);
    L16:
        throw new IllegalArgumentException("HTTP request may not be null");
    }

    @Override // org.apache.http.client.methods.HttpUriRequest, org.apache.http.client.methods.AbortableHttpRequest
    public void abort() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    public int getExecCount() {
        return this.execCount;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return this.method;
    }

    public HttpRequest getOriginal() {
        return this.original;
    }

    @Override // org.apache.http.HttpMessage
    public ProtocolVersion getProtocolVersion() {
        if (this.version != null) goto L6;
        this.version = HttpProtocolParams.getVersion(getParams());
    L6:
        return this.version;
    }

    @Override // org.apache.http.HttpRequest
    public RequestLine getRequestLine() {
        String r3 = getMethod();
        ProtocolVersion r4 = getProtocolVersion();
        URI r5 = this.uri;
        if (r5 == null) goto L5;
        String r6 = r5.toASCIIString();
    L6:
        if (r6 != null) goto L8;
    L9:
        r6 = "/";
    L11:
        return new BasicRequestLine(r3, r6, r4);
    L8:
        if (r6.length() != 0) goto L11;
    L5:
        r6 = null;
        goto L6
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public URI getURI() {
        return this.uri;
    }

    public void incrementExecCount() {
        this.execCount++;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public boolean isAborted() {
        return false;
    }

    public boolean isRepeatable() {
        return true;
    }

    public void resetHeaders() {
        this.headergroup.clear();
        setHeaders(this.original.getAllHeaders());
    }

    public void setMethod(String r3) {
        if (r3 == null) goto L6;
        this.method = r3;
        return;
    L6:
        throw new IllegalArgumentException("Method name may not be null");
    }

    public void setProtocolVersion(ProtocolVersion r3) {
        this.version = r3;
    }

    public void setURI(URI r3) {
        this.uri = r3;
    }
}
