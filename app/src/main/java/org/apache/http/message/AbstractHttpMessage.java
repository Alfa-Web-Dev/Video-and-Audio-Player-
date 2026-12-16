package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpMessage;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractHttpMessage implements HttpMessage {
    protected HeaderGroup headergroup;
    protected HttpParams params;

    protected AbstractHttpMessage(HttpParams r3) {
        this.headergroup = new HeaderGroup();
        this.params = r3;
    }

    @Override // org.apache.http.HttpMessage
    public void addHeader(Header r3) {
        this.headergroup.addHeader(r3);
    }

    @Override // org.apache.http.HttpMessage
    public boolean containsHeader(String r3) {
        return this.headergroup.containsHeader(r3);
    }

    @Override // org.apache.http.HttpMessage
    public Header[] getAllHeaders() {
        return this.headergroup.getAllHeaders();
    }

    @Override // org.apache.http.HttpMessage
    public Header getFirstHeader(String r3) {
        return this.headergroup.getFirstHeader(r3);
    }

    @Override // org.apache.http.HttpMessage
    public Header[] getHeaders(String r3) {
        return this.headergroup.getHeaders(r3);
    }

    @Override // org.apache.http.HttpMessage
    public Header getLastHeader(String r3) {
        return this.headergroup.getLastHeader(r3);
    }

    @Override // org.apache.http.HttpMessage
    public HttpParams getParams() {
        if (this.params != null) goto L6;
        this.params = new BasicHttpParams();
    L6:
        return this.params;
    }

    @Override // org.apache.http.HttpMessage
    public HeaderIterator headerIterator() {
        return this.headergroup.iterator();
    }

    @Override // org.apache.http.HttpMessage
    public void removeHeader(Header r3) {
        this.headergroup.removeHeader(r3);
    }

    @Override // org.apache.http.HttpMessage
    public void removeHeaders(String r3) {
        if (r3 == null) goto L10;
        HeaderIterator r4 = this.headergroup.iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        if (r3.equalsIgnoreCase(((Header) r4.next()).getName()) == false) goto L6;
        r4.remove();
        goto L6
    L16:
        return;
    }

    @Override // org.apache.http.HttpMessage
    public void setHeader(Header r3) {
        this.headergroup.updateHeader(r3);
    }

    @Override // org.apache.http.HttpMessage
    public void setHeaders(Header[] r3) {
        this.headergroup.setHeaders(r3);
    }

    @Override // org.apache.http.HttpMessage
    public void setParams(HttpParams r3) {
        if (r3 == null) goto L6;
        this.params = r3;
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    @Override // org.apache.http.HttpMessage
    public void addHeader(String r3, String r4) {
        if (r3 == null) goto L6;
        this.headergroup.addHeader(new BasicHeader(r3, r4));
        return;
    L6:
        throw new IllegalArgumentException("Header name may not be null");
    }

    @Override // org.apache.http.HttpMessage
    public HeaderIterator headerIterator(String r3) {
        return this.headergroup.iterator(r3);
    }

    @Override // org.apache.http.HttpMessage
    public void setHeader(String r3, String r4) {
        if (r3 == null) goto L6;
        this.headergroup.updateHeader(new BasicHeader(r3, r4));
        return;
    L6:
        throw new IllegalArgumentException("Header name may not be null");
    }

    protected AbstractHttpMessage() {
        this(null);
    }
}
