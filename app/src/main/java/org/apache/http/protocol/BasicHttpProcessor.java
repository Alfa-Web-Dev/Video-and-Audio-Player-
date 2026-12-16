package org.apache.http.protocol;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public final class BasicHttpProcessor implements HttpProcessor, HttpRequestInterceptorList, HttpResponseInterceptorList, Cloneable {
    protected final List requestInterceptors;
    protected final List responseInterceptors;

    public BasicHttpProcessor() {
        this.requestInterceptors = new ArrayList();
        this.responseInterceptors = new ArrayList();
    }

    public final void addInterceptor(HttpRequestInterceptor r3) {
        addRequestInterceptor(r3);
    }

    @Override // org.apache.http.protocol.HttpRequestInterceptorList
    public void addRequestInterceptor(HttpRequestInterceptor r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.requestInterceptors.add(r3);
    }

    @Override // org.apache.http.protocol.HttpResponseInterceptorList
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

    @Override // org.apache.http.protocol.HttpRequestInterceptorList
    public void clearRequestInterceptors() {
        this.requestInterceptors.clear();
    }

    @Override // org.apache.http.protocol.HttpResponseInterceptorList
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

    @Override // org.apache.http.protocol.HttpRequestInterceptorList
    public HttpRequestInterceptor getRequestInterceptor(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.requestInterceptors.size()) goto L7;
        return null;
    L7:
        return (HttpRequestInterceptor) this.requestInterceptors.get(r3);
    }

    @Override // org.apache.http.protocol.HttpRequestInterceptorList
    public int getRequestInterceptorCount() {
        return this.requestInterceptors.size();
    }

    @Override // org.apache.http.protocol.HttpResponseInterceptorList
    public HttpResponseInterceptor getResponseInterceptor(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.responseInterceptors.size()) goto L7;
        return null;
    L7:
        return (HttpResponseInterceptor) this.responseInterceptors.get(r3);
    }

    @Override // org.apache.http.protocol.HttpResponseInterceptorList
    public int getResponseInterceptorCount() {
        return this.responseInterceptors.size();
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws IOException, HttpException {
        int r5 = 0;
    L4:
        if (r5 >= this.requestInterceptors.size()) goto L6;
        ((HttpRequestInterceptor) this.requestInterceptors.get(r5)).process(r3, r4);
        r5 = r5 + 1;
        goto L4
    }

    @Override // org.apache.http.protocol.HttpRequestInterceptorList
    public void removeRequestInterceptorByClass(Class r3) {
        Iterator r4 = this.requestInterceptors.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        if (r4.next().getClass().equals(r3) == false) goto L4;
        r4.remove();
        goto L4
    }

    @Override // org.apache.http.protocol.HttpResponseInterceptorList
    public void removeResponseInterceptorByClass(Class r3) {
        Iterator r4 = this.responseInterceptors.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        if (r4.next().getClass().equals(r3) == false) goto L4;
        r4.remove();
        goto L4
    }

    @Override // org.apache.http.protocol.HttpRequestInterceptorList, org.apache.http.protocol.HttpResponseInterceptorList
    public void setInterceptors(List r4) {
        if (r4 == null) goto L15;
        this.requestInterceptors.clear();
        this.responseInterceptors.clear();
        int r3 = 0;
    L5:
        if (r3 >= r4.size()) goto L13;
        Object r5 = r4.get(r3);
        if ((r5 instanceof HttpRequestInterceptor) == false) goto L10;
        addInterceptor((HttpRequestInterceptor) r5);
    L10:
        if ((r5 instanceof HttpResponseInterceptor) == false) goto L12;
        addInterceptor((HttpResponseInterceptor) r5);
    L12:
        r3 = r3 + 1;
        goto L5
    L13:
        return;
    L15:
        throw new IllegalArgumentException("List must not be null.");
    }

    public final void addInterceptor(HttpRequestInterceptor r3, int r4) {
        addRequestInterceptor(r3, r4);
    }

    @Override // org.apache.http.protocol.HttpRequestInterceptorList
    public void addRequestInterceptor(HttpRequestInterceptor r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.requestInterceptors.add(r4, r3);
    }

    @Override // org.apache.http.protocol.HttpResponseInterceptorList
    public void addResponseInterceptor(HttpResponseInterceptor r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.responseInterceptors.add(r3);
    }

    public final void addInterceptor(HttpResponseInterceptor r3) {
        addResponseInterceptor(r3);
    }

    public final void addInterceptor(HttpResponseInterceptor r3, int r4) {
        addResponseInterceptor(r3, r4);
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws IOException, HttpException {
        int r5 = 0;
    L4:
        if (r5 >= this.responseInterceptors.size()) goto L6;
        ((HttpResponseInterceptor) this.responseInterceptors.get(r5)).process(r3, r4);
        r5 = r5 + 1;
        goto L4
    }
}
