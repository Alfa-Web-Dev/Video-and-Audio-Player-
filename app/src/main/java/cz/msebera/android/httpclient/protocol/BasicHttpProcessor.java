package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.HttpResponseInterceptor;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class BasicHttpProcessor implements HttpProcessor, HttpRequestInterceptorList, HttpResponseInterceptorList, Cloneable {
    protected final List<HttpRequestInterceptor> requestInterceptors;
    protected final List<HttpResponseInterceptor> responseInterceptors;

    public BasicHttpProcessor() {
        this.requestInterceptors = new ArrayList();
        this.responseInterceptors = new ArrayList();
    }

    public final void addInterceptor(HttpRequestInterceptor r3) {
        addRequestInterceptor(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList
    public void addRequestInterceptor(HttpRequestInterceptor r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.requestInterceptors.add(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public void addResponseInterceptor(HttpResponseInterceptor r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.responseInterceptors.add(r4, r3);
    }

    public void clearInterceptors() {
        clearRequestInterceptors();
        clearResponseInterceptors();
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList
    public void clearRequestInterceptors() {
        this.requestInterceptors.clear();
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public void clearResponseInterceptors() {
        this.responseInterceptors.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        BasicHttpProcessor r3 = (BasicHttpProcessor) super.clone();
        copyInterceptors(r3);
        return r3;
    }

    public BasicHttpProcessor copy() {
        BasicHttpProcessor r3 = new BasicHttpProcessor();
        copyInterceptors(r3);
        return r3;
    }

    protected void copyInterceptors(BasicHttpProcessor r3) {
        r3.requestInterceptors.clear();
        r3.requestInterceptors.addAll(this.requestInterceptors);
        r3.responseInterceptors.clear();
        r3.responseInterceptors.addAll(this.responseInterceptors);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList
    public HttpRequestInterceptor getRequestInterceptor(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.requestInterceptors.size()) goto L7;
        return null;
    L7:
        return this.requestInterceptors.get(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList
    public int getRequestInterceptorCount() {
        return this.requestInterceptors.size();
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public HttpResponseInterceptor getResponseInterceptor(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.responseInterceptors.size()) goto L7;
        return null;
    L7:
        return this.responseInterceptors.get(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public int getResponseInterceptorCount() {
        return this.responseInterceptors.size();
    }

    @Override // cz.msebera.android.httpclient.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws IOException, HttpException {
        Iterator<HttpRequestInterceptor> r5 = this.requestInterceptors.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().process(r3, r4);
        goto L4
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList
    public void removeRequestInterceptorByClass(Class<? extends HttpRequestInterceptor> r3) {
        Iterator<HttpRequestInterceptor> r4 = this.requestInterceptors.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        if (r4.next().getClass().equals(r3) == false) goto L4;
        r4.remove();
        goto L4
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public void removeResponseInterceptorByClass(Class<? extends HttpResponseInterceptor> r3) {
        Iterator<HttpResponseInterceptor> r4 = this.responseInterceptors.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        if (r4.next().getClass().equals(r3) == false) goto L4;
        r4.remove();
        goto L4
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList, cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public void setInterceptors(List<?> r3) {
        Args.notNull(r3, "Inteceptor list");
        this.requestInterceptors.clear();
        this.responseInterceptors.clear();
        Iterator<?> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        Object r5 = r4.next();
        if ((r5 instanceof HttpRequestInterceptor) == false) goto L9;
        addInterceptor((HttpRequestInterceptor) r5);
    L9:
        if ((r5 instanceof HttpResponseInterceptor) == false) goto L4;
        addInterceptor((HttpResponseInterceptor) r5);
        goto L4
    }

    public final void addInterceptor(HttpRequestInterceptor r3, int r4) {
        addRequestInterceptor(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestInterceptorList
    public void addRequestInterceptor(HttpRequestInterceptor r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.requestInterceptors.add(r4, r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpResponseInterceptorList
    public void addResponseInterceptor(HttpResponseInterceptor r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.responseInterceptors.add(r3);
    }

    public final void addInterceptor(HttpResponseInterceptor r3) {
        addResponseInterceptor(r3);
    }

    @Override // cz.msebera.android.httpclient.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws IOException, HttpException {
        Iterator<HttpResponseInterceptor> r5 = this.responseInterceptors.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().process(r3, r4);
        goto L4
    }

    public final void addInterceptor(HttpResponseInterceptor r3, int r4) {
        addResponseInterceptor(r3, r4);
    }
}
