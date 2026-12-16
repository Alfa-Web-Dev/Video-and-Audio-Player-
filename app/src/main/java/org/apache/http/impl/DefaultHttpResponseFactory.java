package org.apache.http.impl;

import java.util.Locale;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.ProtocolVersion;
import org.apache.http.ReasonPhraseCatalog;
import org.apache.http.StatusLine;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultHttpResponseFactory implements HttpResponseFactory {
    protected final ReasonPhraseCatalog reasonCatalog;

    public DefaultHttpResponseFactory(ReasonPhraseCatalog r3) {
        if (r3 == null) goto L7;
        this.reasonCatalog = r3;
        return;
    L7:
        throw new IllegalArgumentException("Reason phrase catalog must not be null.");
    }

    protected Locale determineLocale(HttpContext r3) {
        return Locale.getDefault();
    }

    @Override // org.apache.http.HttpResponseFactory
    public HttpResponse newHttpResponse(ProtocolVersion r3, int r4, HttpContext r5) {
        if (r3 == null) goto L6;
        Locale r6 = determineLocale(r5);
        return new BasicHttpResponse(new BasicStatusLine(r3, r4, this.reasonCatalog.getReason(r4, r6)), this.reasonCatalog, r6);
    L6:
        throw new IllegalArgumentException("HTTP version may not be null");
    }

    public DefaultHttpResponseFactory() {
        this(EnglishReasonPhraseCatalog.INSTANCE);
    }

    @Override // org.apache.http.HttpResponseFactory
    public HttpResponse newHttpResponse(StatusLine r3, HttpContext r4) {
        if (r3 == null) goto L6;
        Locale r5 = determineLocale(r4);
        return new BasicHttpResponse(r3, this.reasonCatalog, r5);
    L6:
        throw new IllegalArgumentException("Status line may not be null");
    }
}
