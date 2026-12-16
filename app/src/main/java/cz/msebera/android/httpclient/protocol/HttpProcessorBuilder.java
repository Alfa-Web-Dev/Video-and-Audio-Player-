package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.HttpResponseInterceptor;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public class HttpProcessorBuilder {
    private ChainBuilder<HttpRequestInterceptor> requestChainBuilder;
    private ChainBuilder<HttpResponseInterceptor> responseChainBuilder;

    HttpProcessorBuilder() {
    }

    public static HttpProcessorBuilder create() {
        return new HttpProcessorBuilder();
    }

    private ChainBuilder<HttpRequestInterceptor> getRequestChainBuilder() {
        if (this.requestChainBuilder != null) goto L6;
        this.requestChainBuilder = new ChainBuilder();
    L6:
        return this.requestChainBuilder;
    }

    private ChainBuilder<HttpResponseInterceptor> getResponseChainBuilder() {
        if (this.responseChainBuilder != null) goto L6;
        this.responseChainBuilder = new ChainBuilder();
    L6:
        return this.responseChainBuilder;
    }

    public HttpProcessorBuilder add(HttpRequestInterceptor r3) {
        return addLast(r3);
    }

    public HttpProcessorBuilder addAll(HttpRequestInterceptor... r3) {
        return addAllLast(r3);
    }

    public HttpProcessorBuilder addAllFirst(HttpRequestInterceptor... r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getRequestChainBuilder().addAllFirst(r3);
        return this;
    }

    public HttpProcessorBuilder addAllLast(HttpRequestInterceptor... r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getRequestChainBuilder().addAllLast(r3);
        return this;
    }

    public HttpProcessorBuilder addFirst(HttpRequestInterceptor r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getRequestChainBuilder().addFirst(r3);
        return this;
    }

    public HttpProcessorBuilder addLast(HttpRequestInterceptor r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getRequestChainBuilder().addLast(r3);
        return this;
    }

    public HttpProcessor build() {
        ChainBuilder<HttpRequestInterceptor> r3 = this.requestChainBuilder;
        LinkedList<HttpResponseInterceptor> r4 = null;
        if (r3 == null) goto L5;
        LinkedList<HttpRequestInterceptor> r5 = r3.build();
    L6:
        ChainBuilder<HttpResponseInterceptor> r6 = this.responseChainBuilder;
        if (r6 == null) goto L10;
        r4 = r6.build();
    L10:
        return new ImmutableHttpProcessor(r5, r4);
    L5:
        r5 = null;
        goto L6
    }

    public HttpProcessorBuilder add(HttpResponseInterceptor r3) {
        return addLast(r3);
    }

    public HttpProcessorBuilder addAll(HttpResponseInterceptor... r3) {
        return addAllLast(r3);
    }

    public HttpProcessorBuilder addAllFirst(HttpResponseInterceptor... r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getResponseChainBuilder().addAllFirst(r3);
        return this;
    }

    public HttpProcessorBuilder addAllLast(HttpResponseInterceptor... r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getResponseChainBuilder().addAllLast(r3);
        return this;
    }

    public HttpProcessorBuilder addFirst(HttpResponseInterceptor r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getResponseChainBuilder().addFirst(r3);
        return this;
    }

    public HttpProcessorBuilder addLast(HttpResponseInterceptor r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        getResponseChainBuilder().addLast(r3);
        return this;
    }
}
