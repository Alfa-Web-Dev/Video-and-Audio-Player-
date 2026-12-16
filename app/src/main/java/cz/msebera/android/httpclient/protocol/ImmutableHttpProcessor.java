package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.HttpResponseInterceptor;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public final class ImmutableHttpProcessor implements HttpProcessor {
    private final HttpRequestInterceptor[] requestInterceptors;
    private final HttpResponseInterceptor[] responseInterceptors;

    public ImmutableHttpProcessor(HttpRequestInterceptor[] r4, HttpResponseInterceptor[] r5) {
        if (r4 == null) goto L5;
        int r3 = r4.length;
        HttpRequestInterceptor[] r6 = new HttpRequestInterceptor[r3];
        this.requestInterceptors = r6;
        System.arraycopy(r4, 0, r6, 0, r3);
    L6:
        if (r5 == null) goto L9;
        int r7 = r5.length;
        HttpResponseInterceptor[] r8 = new HttpResponseInterceptor[r7];
        this.responseInterceptors = r8;
        System.arraycopy(r5, 0, r8, 0, r7);
        return;
    L9:
        this.responseInterceptors = new HttpResponseInterceptor[0];
        return;
    L5:
        this.requestInterceptors = new HttpRequestInterceptor[0];
        goto L6
    }

    @Override // cz.msebera.android.httpclient.HttpRequestInterceptor
    public void process(HttpRequest r5, HttpContext r6) throws IOException, HttpException {
        HttpRequestInterceptor[] r3 = this.requestInterceptors;
        int r4 = r3.length;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L5;
        r3[r7].process(r5, r6);
        r7 = r7 + 1;
        goto L3
    }

    @Override // cz.msebera.android.httpclient.HttpResponseInterceptor
    public void process(HttpResponse r5, HttpContext r6) throws IOException, HttpException {
        HttpResponseInterceptor[] r3 = this.responseInterceptors;
        int r4 = r3.length;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L5;
        r3[r7].process(r5, r6);
        r7 = r7 + 1;
        goto L3
    }

    public ImmutableHttpProcessor(List<HttpRequestInterceptor> r3, List<HttpResponseInterceptor> r4) {
        if (r3 == null) goto L5;
        this.requestInterceptors = (HttpRequestInterceptor[]) r3.toArray(new HttpRequestInterceptor[r3.size()]);
    L6:
        if (r4 == null) goto L9;
        this.responseInterceptors = (HttpResponseInterceptor[]) r4.toArray(new HttpResponseInterceptor[r4.size()]);
        return;
    L9:
        this.responseInterceptors = new HttpResponseInterceptor[0];
        return;
    L5:
        this.requestInterceptors = new HttpRequestInterceptor[0];
        goto L6
    }

    @Deprecated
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

    public ImmutableHttpProcessor(HttpRequestInterceptor... r3) {
        this(r3, null);
    }

    public ImmutableHttpProcessor(HttpResponseInterceptor... r3) {
        this(null, r3);
    }
}
