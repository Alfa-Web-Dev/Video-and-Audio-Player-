package org.apache.http.impl.client;

import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.params.AbstractHttpParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class ClientParamsStack extends AbstractHttpParams {
    protected final HttpParams applicationParams;
    protected final HttpParams clientParams;
    protected final HttpParams overrideParams;
    protected final HttpParams requestParams;

    public ClientParamsStack(HttpParams r3, HttpParams r4, HttpParams r5, HttpParams r6) {
        this.applicationParams = r3;
        this.clientParams = r4;
        this.requestParams = r5;
        this.overrideParams = r6;
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams copy() {
        return this;
    }

    public final HttpParams getApplicationParams() {
        return this.applicationParams;
    }

    public final HttpParams getClientParams() {
        return this.clientParams;
    }

    public final HttpParams getOverrideParams() {
        return this.overrideParams;
    }

    @Override // org.apache.http.params.HttpParams
    public Object getParameter(String r3) {
        if (r3 == null) goto L22;
        HttpParams r4 = this.overrideParams;
        if (r4 == null) goto L6;
        Object r5 = r4.getParameter(r3);
    L7:
        if (r5 != null) goto L11;
        HttpParams r6 = this.requestParams;
        if (r6 == null) goto L11;
        r5 = r6.getParameter(r3);
    L11:
        if (r5 != null) goto L15;
        HttpParams r7 = this.clientParams;
        if (r7 == null) goto L15;
        r5 = r7.getParameter(r3);
    L15:
        if (r5 != null) goto L20;
        HttpParams r8 = this.applicationParams;
        if (r8 == null) goto L20;
        return r8.getParameter(r3);
    L20:
        return r5;
    L6:
        r5 = null;
        goto L7
    L22:
        throw new IllegalArgumentException("Parameter name must not be null.");
    }

    public final HttpParams getRequestParams() {
        return this.requestParams;
    }

    @Override // org.apache.http.params.HttpParams
    public boolean removeParameter(String r3) {
        throw new UnsupportedOperationException("Removing parameters in a stack is not supported.");
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setParameter(String r3, Object r4) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Setting parameters in a stack is not supported.");
    }

    public ClientParamsStack(ClientParamsStack r4) {
        this(r4.getApplicationParams(), r4.getClientParams(), r4.getRequestParams(), r4.getOverrideParams());
    }

    public ClientParamsStack(ClientParamsStack r3, HttpParams r4, HttpParams r5, HttpParams r6, HttpParams r7) {
        if (r4 != null) goto L5;
        r4 = r3.getApplicationParams();
    L5:
        if (r5 != null) goto L8;
        r5 = r3.getClientParams();
    L8:
        if (r6 != null) goto L11;
        r6 = r3.getRequestParams();
    L11:
        if (r7 != null) goto L14;
        r7 = r3.getOverrideParams();
    L14:
        this(r4, r5, r6, r7);
    }
}
