package org.apache.http.params;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpAbstractParamBean {
    protected final HttpParams params;

    public HttpAbstractParamBean(HttpParams r3) {
        if (r3 == null) goto L7;
        this.params = r3;
        return;
    L7:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }
}
