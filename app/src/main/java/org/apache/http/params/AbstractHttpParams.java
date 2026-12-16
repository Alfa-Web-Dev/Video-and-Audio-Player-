package org.apache.http.params;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractHttpParams implements HttpParams {
    protected AbstractHttpParams() {
    }

    @Override // org.apache.http.params.HttpParams
    public boolean getBooleanParameter(String r3, boolean r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Boolean) r5).booleanValue();
    }

    @Override // org.apache.http.params.HttpParams
    public double getDoubleParameter(String r3, double r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Double) r5).doubleValue();
    }

    @Override // org.apache.http.params.HttpParams
    public int getIntParameter(String r3, int r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Integer) r5).intValue();
    }

    @Override // org.apache.http.params.HttpParams
    public long getLongParameter(String r3, long r4) {
        Object r5 = getParameter(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return ((Long) r5).longValue();
    }

    @Override // org.apache.http.params.HttpParams
    public boolean isParameterFalse(String r3) {
        return !getBooleanParameter(r3, false);
    }

    @Override // org.apache.http.params.HttpParams
    public boolean isParameterTrue(String r3) {
        return getBooleanParameter(r3, false);
    }

    @Override // org.apache.http.params.HttpParams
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

    @Override // org.apache.http.params.HttpParams
    public HttpParams setDoubleParameter(String r3, double r4) {
        setParameter(r3, new Double(r4));
        return this;
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setIntParameter(String r3, int r4) {
        setParameter(r3, new Integer(r4));
        return this;
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setLongParameter(String r3, long r4) {
        setParameter(r3, new Long(r4));
        return this;
    }
}
