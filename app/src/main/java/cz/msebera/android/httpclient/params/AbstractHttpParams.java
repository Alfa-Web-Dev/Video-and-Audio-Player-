package cz.msebera.android.httpclient.params;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class AbstractHttpParams implements HttpParams, HttpParamsNames {
    protected AbstractHttpParams() {
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public boolean getBooleanParameter(String r3, boolean r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Boolean) r5).booleanValue();
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public double getDoubleParameter(String r3, double r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Double) r5).doubleValue();
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public int getIntParameter(String r3, int r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Integer) r5).intValue();
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public long getLongParameter(String r3, long r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Long) r5).longValue();
    }

    @Override // cz.msebera.android.httpclient.params.HttpParamsNames
    public Set<String> getNames() {
        throw new UnsupportedOperationException();
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public boolean isParameterFalse(String r3) {
        return !getBooleanParameter(r3, false);
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public boolean isParameterTrue(String r3) {
        return getBooleanParameter(r3, false);
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams setBooleanParameter(String r3, boolean r4) {
        if (r4 == false) goto L4;
        Boolean r5 = Boolean.TRUE;
    L5:
        setParameter(r3, r5);
        return this;
    L4:
        r5 = Boolean.FALSE;
        goto L5
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams setDoubleParameter(String r3, double r4) {
        setParameter(r3, Double.valueOf(r4));
        return this;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams setIntParameter(String r3, int r4) {
        setParameter(r3, Integer.valueOf(r4));
        return this;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams setLongParameter(String r3, long r4) {
        setParameter(r3, Long.valueOf(r4));
        return this;
    }
}
