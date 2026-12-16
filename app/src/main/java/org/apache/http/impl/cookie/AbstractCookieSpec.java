package org.apache.http.impl.cookie;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieSpec;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public abstract class AbstractCookieSpec implements CookieSpec {
    private final Map<String, CookieAttributeHandler> attribHandlerMap;

    public AbstractCookieSpec() {
        this.attribHandlerMap = new HashMap(10);
    }

    protected CookieAttributeHandler findAttribHandler(String r3) {
        return this.attribHandlerMap.get(r3);
    }

    protected CookieAttributeHandler getAttribHandler(String r4) {
        CookieAttributeHandler r3 = findAttribHandler(r4);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Handler not registered for " + r4 + " attribute.");
    }

    protected Collection<CookieAttributeHandler> getAttribHandlers() {
        return this.attribHandlerMap.values();
    }

    public void registerAttribHandler(String r3, CookieAttributeHandler r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        this.attribHandlerMap.put(r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("Attribute handler may not be null");
    L9:
        throw new IllegalArgumentException("Attribute name may not be null");
    }
}
