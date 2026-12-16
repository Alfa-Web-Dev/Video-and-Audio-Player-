package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
public class BasicHttpContext implements HttpContext {
    private final Map<String, Object> map;
    private final HttpContext parentContext;

    public BasicHttpContext() {
        this(null);
    }

    public void clear() {
        this.map.clear();
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public Object getAttribute(String r3) {
        Args.notNull(r3, "Id");
        Object r4 = this.map.get(r3);
        if (r4 != null) goto L8;
        HttpContext r5 = this.parentContext;
        if (r5 == null) goto L8;
        return r5.getAttribute(r3);
    L8:
        return r4;
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public Object removeAttribute(String r3) {
        Args.notNull(r3, "Id");
        return this.map.remove(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public void setAttribute(String r3, Object r4) {
        Args.notNull(r3, "Id");
        if (r4 == null) goto L6;
        this.map.put(r3, r4);
        return;
    L6:
        this.map.remove(r3);
    }

    public String toString() {
        return this.map.toString();
    }

    public BasicHttpContext(HttpContext r3) {
        this.map = new ConcurrentHashMap();
        this.parentContext = r3;
    }
}
