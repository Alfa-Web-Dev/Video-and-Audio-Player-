package cz.msebera.android.httpclient.client.protocol;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class RequestDefaultHeaders implements HttpRequestInterceptor {
    private final Collection<? extends Header> defaultHeaders;

    public RequestDefaultHeaders(Collection<? extends Header> r3) {
        this.defaultHeaders = r3;
    }

    @Override // cz.msebera.android.httpclient.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        Args.notNull(r3, "HTTP request");
        if (r3.getRequestLine().getMethod().equalsIgnoreCase("CONNECT") == true) goto L15;
        Collection<? extends Header> r5 = (Collection) r3.getParams().getParameter("http.default-headers");
        if (r5 != null) goto L8;
        r5 = this.defaultHeaders;
    L8:
        if (r5 == null) goto L13;
        Iterator<? extends Header> r6 = r5.iterator();
    L11:
        if (r6.hasNext() == false) goto L16;
        r3.addHeader(r6.next());
        goto L11
    L16:
        return;
    L13:
        return;
    }

    public RequestDefaultHeaders() {
        this(null);
    }
}
