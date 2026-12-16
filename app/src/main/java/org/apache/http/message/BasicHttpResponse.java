package org.apache.http.message;

import java.util.Locale;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.ReasonPhraseCatalog;
import org.apache.http.StatusLine;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHttpResponse extends AbstractHttpMessage implements HttpResponse {
    private HttpEntity entity;
    private Locale locale;
    private ReasonPhraseCatalog reasonCatalog;
    private StatusLine statusline;

    public BasicHttpResponse(StatusLine r3, ReasonPhraseCatalog r4, Locale r5) {
        if (r3 == null) goto L11;
        this.statusline = r3;
        this.reasonCatalog = r4;
        if (r5 != null) goto L8;
        r5 = Locale.getDefault();
    L8:
        this.locale = r5;
        return;
    L11:
        throw new IllegalArgumentException("Status line may not be null.");
    }

    @Override // org.apache.http.HttpResponse
    public HttpEntity getEntity() {
        return this.entity;
    }

    @Override // org.apache.http.HttpResponse
    public Locale getLocale() {
        return this.locale;
    }

    @Override // org.apache.http.HttpMessage
    public ProtocolVersion getProtocolVersion() {
        return this.statusline.getProtocolVersion();
    }

    protected String getReason(int r3) {
        ReasonPhraseCatalog r4 = this.reasonCatalog;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getReason(r3, this.locale);
    }

    @Override // org.apache.http.HttpResponse
    public StatusLine getStatusLine() {
        return this.statusline;
    }

    @Override // org.apache.http.HttpResponse
    public void setEntity(HttpEntity r3) {
        this.entity = r3;
    }

    @Override // org.apache.http.HttpResponse
    public void setLocale(Locale r4) {
        if (r4 == null) goto L6;
        this.locale = r4;
        int r5 = this.statusline.getStatusCode();
        this.statusline = new BasicStatusLine(this.statusline.getProtocolVersion(), r5, getReason(r5));
        return;
    L6:
        throw new IllegalArgumentException("Locale may not be null.");
    }

    @Override // org.apache.http.HttpResponse
    public void setReasonPhrase(String r4) {
        if (r4 != null) goto L4;
    L10:
        this.statusline = new BasicStatusLine(this.statusline.getProtocolVersion(), this.statusline.getStatusCode(), r4);
        return;
    L4:
        if (r4.indexOf(10) >= 0) goto L9;
        if (r4.indexOf(13) < 0) goto L10;
    L9:
        throw new IllegalArgumentException("Line break in reason phrase.");
    }

    @Override // org.apache.http.HttpResponse
    public void setStatusCode(int r4) {
        this.statusline = new BasicStatusLine(this.statusline.getProtocolVersion(), r4, getReason(r4));
    }

    @Override // org.apache.http.HttpResponse
    public void setStatusLine(StatusLine r3) {
        if (r3 == null) goto L6;
        this.statusline = r3;
        return;
    L6:
        throw new IllegalArgumentException("Status line may not be null");
    }

    public String toString() {
        StringBuffer r3 = new StringBuffer();
        r3.append(this.statusline);
        r3.append(" ");
        r3.append(this.headergroup);
        return r3.toString();
    }

    @Override // org.apache.http.HttpResponse
    public void setStatusLine(ProtocolVersion r3, int r4) {
        this.statusline = new BasicStatusLine(r3, r4, getReason(r4));
    }

    @Override // org.apache.http.HttpResponse
    public void setStatusLine(ProtocolVersion r3, int r4, String r5) {
        this.statusline = new BasicStatusLine(r3, r4, r5);
    }

    public BasicHttpResponse(StatusLine r3) {
        this(r3, null, null);
    }

    public BasicHttpResponse(ProtocolVersion r3, int r4, String r5) {
        this(new BasicStatusLine(r3, r4, r5), null, null);
    }
}
