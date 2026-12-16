package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class HttpAbstractParamBean {
    protected final HttpParams params;

    public HttpAbstractParamBean(HttpParams r3) {
        this.params = (HttpParams) Args.notNull(r3, "HTTP parameters");
    }
}
