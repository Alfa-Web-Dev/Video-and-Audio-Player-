package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.util.Args;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class DefaultedHttpParams extends AbstractHttpParams {
    private final HttpParams defaults;
    private final HttpParams local;

    public DefaultedHttpParams(HttpParams r3, HttpParams r4) {
        this.local = (HttpParams) Args.notNull(r3, "Local HTTP parameters");
        this.defaults = r4;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams copy() {
        return new DefaultedHttpParams(this.local.copy(), this.defaults);
    }

    public Set<String> getDefaultNames() {
        return new HashSet(getNames(this.defaults));
    }

    public HttpParams getDefaults() {
        return this.defaults;
    }

    public Set<String> getLocalNames() {
        return new HashSet(getNames(this.local));
    }

    @Override // cz.msebera.android.httpclient.params.AbstractHttpParams, cz.msebera.android.httpclient.params.HttpParamsNames
    public Set<String> getNames() {
        HashSet r3 = new HashSet(getNames(this.defaults));
        r3.addAll(getNames(this.local));
        return r3;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public Object getParameter(String r3) {
        Object r4 = this.local.getParameter(r3);
        if (r4 != null) goto L8;
        HttpParams r5 = this.defaults;
        if (r5 == null) goto L8;
        return r5.getParameter(r3);
    L8:
        return r4;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public boolean removeParameter(String r3) {
        return this.local.removeParameter(r3);
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams setParameter(String r3, Object r4) {
        return this.local.setParameter(r3, r4);
    }

    private Set<String> getNames(HttpParams r3) {
        if ((r3 instanceof HttpParamsNames) == false) goto L7;
        return ((HttpParamsNames) r3).getNames();
    L7:
        throw new UnsupportedOperationException("HttpParams instance does not implement HttpParamsNames");
    }
}
