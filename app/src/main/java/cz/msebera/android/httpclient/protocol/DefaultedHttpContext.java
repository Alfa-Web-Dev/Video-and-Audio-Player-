package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class DefaultedHttpContext implements HttpContext {
    private final HttpContext defaults;
    private final HttpContext local;

    public DefaultedHttpContext(HttpContext r3, HttpContext r4) {
        this.local = (HttpContext) Args.notNull(r3, "HTTP context");
        this.defaults = r4;
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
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

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public Object removeAttribute(String r3) {
        return this.local.removeAttribute(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public void setAttribute(String r3, Object r4) {
        this.local.setAttribute(r3, r4);
    }

    public String toString() {
        return "[local: " + this.local + "defaults: " + this.defaults + "]";
    }
}
