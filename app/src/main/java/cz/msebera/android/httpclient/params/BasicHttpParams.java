package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
@Deprecated
public class BasicHttpParams extends AbstractHttpParams implements Serializable, Cloneable {
    private static final long serialVersionUID = -7086398485908701455L;
    private final Map<String, Object> parameters;

    public BasicHttpParams() {
        this.parameters = new ConcurrentHashMap();
    }

    public void clear() {
        this.parameters.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        BasicHttpParams r3 = (BasicHttpParams) super.clone();
        copyParams(r3);
        return r3;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams copy() {
        return (HttpParams) clone();
    L5:
        throw new UnsupportedOperationException("Cloning not supported");
    }

    public void copyParams(HttpParams r4) {
        Iterator<Map.Entry<String, Object>> r3 = this.parameters.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<String, Object> r5 = r3.next();
        r4.setParameter(r5.getKey(), r5.getValue());
        goto L4
    }

    @Override // cz.msebera.android.httpclient.params.AbstractHttpParams, cz.msebera.android.httpclient.params.HttpParamsNames
    public Set<String> getNames() {
        return new HashSet(this.parameters.keySet());
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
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

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public boolean removeParameter(String r3) {
        if (this.parameters.containsKey(r3) == false) goto L6;
        this.parameters.remove(r3);
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.params.HttpParams
    public HttpParams setParameter(String r3, Object r4) {
        if (r3 != null) goto L4;
        return this;
    L4:
        if (r4 == null) goto L7;
        this.parameters.put(r3, r4);
        return this;
    L7:
        this.parameters.remove(r3);
        return this;
    }

    public void setParameters(String[] r4, Object r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        setParameter(r4[r6], r5);
        r6 = r6 + 1;
        goto L3
    }

    public String toString() {
        return "[parameters=" + this.parameters + "]";
    }
}
