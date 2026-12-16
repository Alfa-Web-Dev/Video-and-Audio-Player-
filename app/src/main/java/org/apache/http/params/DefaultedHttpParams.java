package org.apache.http.params;

/* JADX INFO: loaded from: classes7.dex */
public final class DefaultedHttpParams extends AbstractHttpParams {
    private final HttpParams defaults;
    private final HttpParams local;

    public DefaultedHttpParams(HttpParams r3, HttpParams r4) {
        if (r3 == null) goto L7;
        this.local = r3;
        this.defaults = r4;
        return;
    L7:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams copy() {
        return new DefaultedHttpParams(this.local.copy(), this.defaults);
    }

    public HttpParams getDefaults() {
        return this.defaults;
    }

    @Override // org.apache.http.params.HttpParams
    public Object getParameter(String r3) {
        Object r4 = this.local.getParameter(r3);
        if (r4 != null) goto L8;
        HttpParams r5 = this.defaults;
        if (r5 == null) goto L8;
        return r5.getParameter(r3);
    L8:
        return r4;
    }

    @Override // org.apache.http.params.HttpParams
    public boolean removeParameter(String r3) {
        return this.local.removeParameter(r3);
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setParameter(String r3, Object r4) {
        return this.local.setParameter(r3, r4);
    }
}
