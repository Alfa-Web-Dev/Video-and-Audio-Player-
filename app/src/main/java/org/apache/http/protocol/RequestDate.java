package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public class RequestDate implements HttpRequestInterceptor {
    private static final HttpDateGenerator DATE_GENERATOR = null;

    static {
        DATE_GENERATOR = new HttpDateGenerator();
    }

    public RequestDate() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        if (r3 == null) goto L10;
        if ((r3 instanceof HttpEntityEnclosingRequest) == true) goto L6;
        return;
    L6:
        if (r3.containsHeader("Date") == true) goto L12;
        r3.setHeader("Date", DATE_GENERATOR.getCurrentDate());
        return;
    L12:
        return;
    L10:
        throw new IllegalArgumentException("HTTP request may not be null.");
    }
}
