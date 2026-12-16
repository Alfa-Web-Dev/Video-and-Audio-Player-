package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public class ResponseDate implements HttpResponseInterceptor {
    private static final HttpDateGenerator DATE_GENERATOR = null;

    static {
        DATE_GENERATOR = new HttpDateGenerator();
    }

    public ResponseDate() {
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws HttpException, IOException {
        if (r3 == null) goto L10;
        if (r3.getStatusLine().getStatusCode() >= 200) goto L6;
        return;
    L6:
        if (r3.containsHeader("Date") == true) goto L12;
        r3.setHeader("Date", DATE_GENERATOR.getCurrentDate());
        return;
    L12:
        return;
    L10:
        throw new IllegalArgumentException("HTTP response may not be null.");
    }
}
