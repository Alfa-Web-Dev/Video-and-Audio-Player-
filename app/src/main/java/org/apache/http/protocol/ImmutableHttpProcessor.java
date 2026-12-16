package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public final class ImmutableHttpProcessor implements HttpProcessor {
    private final HttpRequestInterceptor[] requestInterceptors;
    private final HttpResponseInterceptor[] responseInterceptors;

    public ImmutableHttpProcessor(HttpRequestInterceptor[] r6, HttpResponseInterceptor[] r7) {
        int r3 = 0;
        if (r6 == null) goto L7;
        int r4 = r6.length;
        this.requestInterceptors = new HttpRequestInterceptor[r4];
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L8;
        this.requestInterceptors[r5] = r6[r5];
        r5 = r5 + 1;
    L8:
        if (r7 == null) goto L13;
        int r8 = r7.length;
        this.responseInterceptors = new HttpResponseInterceptor[r8];
    L10:
        if (r3 >= r8) goto L12;
        this.responseInterceptors[r3] = r7[r3];
        r3 = r3 + 1;
        goto L10
    L12:
        return;
    L13:
        this.responseInterceptors = new HttpResponseInterceptor[0];
        return;
    L7:
        this.requestInterceptors = new HttpRequestInterceptor[0];
        goto L8
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r4, HttpContext r5) throws IOException, HttpException {
        int r3 = 0;
    L3:
        HttpRequestInterceptor[] r6 = this.requestInterceptors;
        if (r3 >= r6.length) goto L6;
        r6[r3].process(r4, r5);
        r3 = r3 + 1;
        goto L3
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r4, HttpContext r5) throws IOException, HttpException {
        int r3 = 0;
    L3:
        HttpResponseInterceptor[] r6 = this.responseInterceptors;
        if (r3 >= r6.length) goto L6;
        r6[r3].process(r4, r5);
        r3 = r3 + 1;
        goto L3
    }

    public ImmutableHttpProcessor(HttpRequestInterceptorList r6, HttpResponseInterceptorList r7) {
        int r3 = 0;
        if (r6 == null) goto L7;
        int r4 = r6.getRequestInterceptorCount();
        this.requestInterceptors = new HttpRequestInterceptor[r4];
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L8;
        this.requestInterceptors[r5] = r6.getRequestInterceptor(r5);
        r5 = r5 + 1;
    L8:
        if (r7 == null) goto L13;
        int r8 = r7.getResponseInterceptorCount();
        this.responseInterceptors = new HttpResponseInterceptor[r8];
    L10:
        if (r3 >= r8) goto L12;
        this.responseInterceptors[r3] = r7.getResponseInterceptor(r3);
        r3 = r3 + 1;
        goto L10
    L12:
        return;
    L13:
        this.responseInterceptors = new HttpResponseInterceptor[0];
        return;
    L7:
        this.requestInterceptors = new HttpRequestInterceptor[0];
        goto L8
    }

    public ImmutableHttpProcessor(HttpRequestInterceptor[] r3) {
        this(r3, null);
    }

    public ImmutableHttpProcessor(HttpResponseInterceptor[] r3) {
        this(null, r3);
    }
}
