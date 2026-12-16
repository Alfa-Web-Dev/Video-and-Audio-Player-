package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.RequestLine;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.message.AbstractHttpMessage;
import cz.msebera.android.httpclient.message.BasicRequestLine;
import cz.msebera.android.httpclient.params.HttpProtocolParams;
import cz.msebera.android.httpclient.util.Args;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class RequestWrapper extends AbstractHttpMessage implements HttpUriRequest {
    private int execCount;
    private String method;
    private final HttpRequest original;
    private URI uri;
    private ProtocolVersion version;

    public RequestWrapper(HttpRequest r5) throws ProtocolException {
        Args.notNull(r5, "HTTP request");
        this.original = r5;
        setParams(r5.getParams());
        setHeaders(r5.getAllHeaders());
        if ((r5 instanceof HttpUriRequest) == false) goto L5;
        HttpUriRequest r6 = (HttpUriRequest) r5;
        this.uri = r6.getURI();
        this.method = r6.getMethod();
        this.version = null;
    L8:
        this.execCount = 0;
        return;
    L5:
        RequestLine r3 = r5.getRequestLine();
        this.uri = new URI(r3.getUri());     // Catch: URISyntaxException -> L10
        this.method = r3.getMethod();
        this.version = r5.getProtocolVersion();
    L10:
        e = move-exception;
        throw new ProtocolException("Invalid request URI: " + r3.getUri(), e);
    }

    @Override // cz.msebera.android.httpclient.client.methods.HttpUriRequest
    public void abort() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    public int getExecCount() {
        return this.execCount;
    }

    @Override // cz.msebera.android.httpclient.client.methods.HttpUriRequest
    public String getMethod() {
        return this.method;
    }

    public HttpRequest getOriginal() {
        return this.original;
    }

    @Override // cz.msebera.android.httpclient.HttpMessage
    public ProtocolVersion getProtocolVersion() {
        if (this.version != null) goto L6;
        this.version = HttpProtocolParams.getVersion(getParams());
    L6:
        return this.version;
    }

    @Override // cz.msebera.android.httpclient.HttpRequest
    public RequestLine getRequestLine() {
        ProtocolVersion r3 = getProtocolVersion();
        URI r4 = this.uri;
        if (r4 == null) goto L5;
        String r5 = r4.toASCIIString();
    L6:
        if (r5 != null) goto L8;
    L9:
        r5 = "/";
    L11:
        return new BasicRequestLine(getMethod(), r5, r3);
    L8:
        if (r5.isEmpty() == false) goto L11;
    L5:
        r5 = null;
        goto L6
    }

    @Override // cz.msebera.android.httpclient.client.methods.HttpUriRequest
    public URI getURI() {
        return this.uri;
    }

    public void incrementExecCount() {
        this.execCount++;
    }

    @Override // cz.msebera.android.httpclient.client.methods.HttpUriRequest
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
        Args.notNull(r3, "Method name");
        this.method = r3;
    }

    public void setProtocolVersion(ProtocolVersion r3) {
        this.version = r3;
    }

    public void setURI(URI r3) {
        this.uri = r3;
    }
}
