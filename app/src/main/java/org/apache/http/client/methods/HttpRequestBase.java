package org.apache.http.client.methods;

import java.io.IOException;
import java.net.URI;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.utils.CloneUtils;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionReleaseTrigger;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.message.HeaderGroup;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public abstract class HttpRequestBase extends AbstractHttpMessage implements HttpUriRequest, AbortableHttpRequest, Cloneable {
    private Lock abortLock;
    private boolean aborted;
    private ClientConnectionRequest connRequest;
    private ConnectionReleaseTrigger releaseTrigger;
    private URI uri;

    public HttpRequestBase() {
        this.abortLock = new ReentrantLock();
    }

    @Override // org.apache.http.client.methods.HttpUriRequest, org.apache.http.client.methods.AbortableHttpRequest
    public void abort() {
        this.abortLock.lock();
    L15:
        th = move-exception;
        this.abortLock.unlock();
        throw th;
    L4:
        if (this.aborted == false) goto L8;
        this.abortLock.unlock();
        return;
    L8:
        this.aborted = true;     // Catch: Throwable -> L15
        ClientConnectionRequest r3 = this.connRequest;     // Catch: Throwable -> L15
        ConnectionReleaseTrigger r4 = this.releaseTrigger;     // Catch: Throwable -> L15
        this.abortLock.unlock();
        if (r3 == null) goto L12;
        r3.abortRequest();
    L12:
        if (r4 == null) goto L23;
        r4.abortConnection();     // Catch: IOException -> L18
        return;
    L24:
        return;
    }

    public Object clone() throws CloneNotSupportedException {
        HttpRequestBase r3 = (HttpRequestBase) super.clone();
        r3.abortLock = new ReentrantLock();
        r3.aborted = false;
        r3.releaseTrigger = null;
        r3.connRequest = null;
        r3.headergroup = (HeaderGroup) CloneUtils.clone(this.headergroup);
        r3.params = (HttpParams) CloneUtils.clone(this.params);
        return r3;
    }

    public abstract String getMethod();

    @Override // org.apache.http.HttpMessage
    public ProtocolVersion getProtocolVersion() {
        return HttpProtocolParams.getVersion(getParams());
    }

    @Override // org.apache.http.HttpRequest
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
        if (r6.length() != 0) goto L11;
    L5:
        r6 = null;
        goto L6
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public URI getURI() {
        return this.uri;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public boolean isAborted() {
        return this.aborted;
    }

    @Override // org.apache.http.client.methods.AbortableHttpRequest
    public void setConnectionRequest(ClientConnectionRequest r3) throws IOException {
        this.abortLock.lock();
    L8:
        th = move-exception;
        this.abortLock.unlock();
        throw th;
    L4:
        if (this.aborted == true) goto L11;
        this.releaseTrigger = null;     // Catch: Throwable -> L8
        this.connRequest = r3;     // Catch: Throwable -> L8
        this.abortLock.unlock();
        return;
    L11:
        throw new IOException("Request already aborted");     // Catch: Throwable -> L8
    }

    @Override // org.apache.http.client.methods.AbortableHttpRequest
    public void setReleaseTrigger(ConnectionReleaseTrigger r3) throws IOException {
        this.abortLock.lock();
    L8:
        th = move-exception;
        this.abortLock.unlock();
        throw th;
    L4:
        if (this.aborted == true) goto L11;
        this.connRequest = null;     // Catch: Throwable -> L8
        this.releaseTrigger = r3;     // Catch: Throwable -> L8
        this.abortLock.unlock();
        return;
    L11:
        throw new IOException("Request already aborted");     // Catch: Throwable -> L8
    }

    public void setURI(URI r3) {
        this.uri = r3;
    }
}
