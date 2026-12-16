package cz.msebera.android.httpclient.client.methods;

import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.RequestLine;
import cz.msebera.android.httpclient.client.config.RequestConfig;
import cz.msebera.android.httpclient.message.BasicRequestLine;
import cz.msebera.android.httpclient.params.HttpProtocolParams;
import java.net.URI;

/* JADX INFO: loaded from: classes6.dex */
public abstract class HttpRequestBase extends AbstractExecutionAwareRequest implements HttpUriRequest, Configurable {
    private RequestConfig config;
    private URI uri;
    private ProtocolVersion version;

    public HttpRequestBase() {
    }

    @Override // cz.msebera.android.httpclient.client.methods.Configurable
    public RequestConfig getConfig() {
        return this.config;
    }

    public abstract String getMethod();

    @Override // cz.msebera.android.httpclient.HttpMessage
    public ProtocolVersion getProtocolVersion() {
        ProtocolVersion r3 = this.version;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return HttpProtocolParams.getVersion(getParams());
    }

    @Override // cz.msebera.android.httpclient.HttpRequest
    public RequestLine getRequestLine() {
        String r3 = getMethod();
        ProtocolVersion r4 = getProtocolVersion();
        URI r5 = getURI();
        if (r5 == null) goto L5;
        String r6 = r5.toASCIIString();
    L6:
        if (r6 != null) goto L8;
    L9:
        r6 = "/";
    L11:
        return new BasicRequestLine(r3, r6, r4);
    L8:
        if (r6.isEmpty() == false) goto L11;
    L5:
        r6 = null;
        goto L6
    }

    @Override // cz.msebera.android.httpclient.client.methods.HttpUriRequest
    public URI getURI() {
        return this.uri;
    }

    public void releaseConnection() {
        reset();
    }

    public void setConfig(RequestConfig r3) {
        this.config = r3;
    }

    public void setProtocolVersion(ProtocolVersion r3) {
        this.version = r3;
    }

    public void setURI(URI r3) {
        this.uri = r3;
    }

    public void started() {
    }

    public String toString() {
        return getMethod() + " " + getURI() + " " + getProtocolVersion();
    }
}
