package org.apache.http.protocol;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHttpContext implements HttpContext {
    private Map map;
    private final HttpContext parentContext;

    public BasicHttpContext() {
        this(null);
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String r3) {
        if (r3 == null) goto L14;
        Map r4 = this.map;
        if (r4 == null) goto L6;
        Object r5 = r4.get(r3);
    L7:
        if (r5 != null) goto L12;
        HttpContext r6 = this.parentContext;
        if (r6 == null) goto L12;
        return r6.getAttribute(r3);
    L12:
        return r5;
    L6:
        r5 = null;
        goto L7
    L14:
        throw new IllegalArgumentException("Id may not be null");
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object removeAttribute(String r3) {
        if (r3 == null) goto L10;
        Map r4 = this.map;
        if (r4 != null) goto L6;
        return null;
    L6:
        return r4.remove(r3);
    L10:
        throw new IllegalArgumentException("Id may not be null");
    }

    @Override // org.apache.http.protocol.HttpContext
    public void setAttribute(String r3, Object r4) {
        if (r3 == null) goto L9;
        if (this.map != null) goto L6;
        this.map = new HashMap();
    L6:
        this.map.put(r3, r4);
        return;
    L9:
        throw new IllegalArgumentException("Id may not be null");
    }

    public BasicHttpContext(HttpContext r3) {
        this.map = null;
        this.parentContext = r3;
    }
}
