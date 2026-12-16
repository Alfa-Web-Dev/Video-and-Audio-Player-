package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.CookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.CookieSpec;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public abstract class AbstractCookieSpec implements CookieSpec {
    private final Map<String, CookieAttributeHandler> attribHandlerMap;

    public AbstractCookieSpec() {
        this.attribHandlerMap = new ConcurrentHashMap(10);
    }

    protected CookieAttributeHandler findAttribHandler(String r3) {
        return this.attribHandlerMap.get(r3);
    }

    protected CookieAttributeHandler getAttribHandler(String r5) {
        CookieAttributeHandler r3 = findAttribHandler(r5);
        if (r3 == null) goto L5;
        boolean r4 = true;
    L6:
        Asserts.check(r4, "Handler not registered for " + r5 + " attribute");
        return r3;
    L5:
        r4 = false;
        goto L6
    }

    protected Collection<CookieAttributeHandler> getAttribHandlers() {
        return this.attribHandlerMap.values();
    }

    @Deprecated
    public void registerAttribHandler(String r3, CookieAttributeHandler r4) {
        Args.notNull(r3, "Attribute name");
        Args.notNull(r4, "Attribute handler");
        this.attribHandlerMap.put(r3, r4);
    }

    protected AbstractCookieSpec(HashMap<String, CookieAttributeHandler> r3) {
        Asserts.notNull(r3, "Attribute handler map");
        this.attribHandlerMap = new ConcurrentHashMap(r3);
    }

    protected AbstractCookieSpec(CommonCookieAttributeHandler... r6) {
        this.attribHandlerMap = new ConcurrentHashMap(r6.length);
        int r3 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        CommonCookieAttributeHandler r5 = r6[r4];
        this.attribHandlerMap.put(r5.getAttributeName(), r5);
        r4 = r4 + 1;
        goto L3
    }
}
