package org.apache.http.protocol;

/* JADX INFO: loaded from: classes7.dex */
public final class DefaultedHttpContext implements HttpContext {
    private final HttpContext defaults;
    private final HttpContext local;

    public DefaultedHttpContext(HttpContext r3, HttpContext r4) {
        if (r3 == null) goto L7;
        this.local = r3;
        this.defaults = r4;
        return;
    L7:
        throw new IllegalArgumentException("HTTP context may not be null");
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String r3) {
        Object r4 = this.local.getAttribute(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return this.defaults.getAttribute(r3);
    }

    public HttpContext getDefaults() {
        return this.defaults;
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object removeAttribute(String r3) {
        return this.local.removeAttribute(r3);
    }

    @Override // org.apache.http.protocol.HttpContext
    public void setAttribute(String r3, Object r4) {
        this.local.setAttribute(r3, r4);
    }
}
