package org.apache.http.params;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHttpParams extends AbstractHttpParams implements Serializable, Cloneable {
    private static final long serialVersionUID = -7086398485908701455L;
    private final HashMap parameters;

    public BasicHttpParams() {
        this.parameters = new HashMap();
    }

    public void clear() {
        this.parameters.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        BasicHttpParams r3 = (BasicHttpParams) super.clone();
        copyParams(r3);
        return r3;
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams copy() {
        return (HttpParams) clone();
    L5:
        throw new UnsupportedOperationException("Cloning not supported");
    }

    protected void copyParams(HttpParams r4) {
        Iterator r3 = this.parameters.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r3.next();
        if ((r5.getKey() instanceof String) == false) goto L4;
        r4.setParameter((String) r5.getKey(), r5.getValue());
        goto L4
    }

    @Override // org.apache.http.params.HttpParams
    public Object getParameter(String r3) {
        return this.parameters.get(r3);
    }

    public boolean isParameterSet(String r3) {
        if (getParameter(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isParameterSetLocally(String r3) {
        if (this.parameters.get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.params.HttpParams
    public boolean removeParameter(String r3) {
        if (this.parameters.containsKey(r3) == false) goto L6;
        this.parameters.remove(r3);
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setParameter(String r3, Object r4) {
        this.parameters.put(r3, r4);
        return this;
    }

    public void setParameters(String[] r3, Object r4) {
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        setParameter(r3[r5], r4);
        r5 = r5 + 1;
        goto L4
    }
}
