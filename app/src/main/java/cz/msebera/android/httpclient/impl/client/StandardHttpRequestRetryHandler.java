package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class StandardHttpRequestRetryHandler extends DefaultHttpRequestRetryHandler {
    private final Map<String, Boolean> idempotentMethods;

    public StandardHttpRequestRetryHandler(int r3, boolean r4) {
        super(r3, r4);
        ConcurrentHashMap r5 = new ConcurrentHashMap();
        this.idempotentMethods = r5;
        Boolean r6 = Boolean.TRUE;
        r5.put("GET", r6);
        r5.put("HEAD", r6);
        r5.put("PUT", r6);
        r5.put("DELETE", r6);
        r5.put("OPTIONS", r6);
        r5.put("TRACE", r6);
    }

    @Override // cz.msebera.android.httpclient.impl.client.DefaultHttpRequestRetryHandler
    protected boolean handleAsIdempotent(HttpRequest r3) {
        String r4 = r3.getRequestLine().getMethod().toUpperCase(Locale.ROOT);
        Boolean r5 = this.idempotentMethods.get(r4);
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public StandardHttpRequestRetryHandler() {
        this(3, false);
    }
}
