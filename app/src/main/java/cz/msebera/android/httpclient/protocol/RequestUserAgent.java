package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RequestUserAgent implements HttpRequestInterceptor {
    private final String userAgent;

    public RequestUserAgent(String r3) {
        this.userAgent = r3;
    }

    @Override // cz.msebera.android.httpclient.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        Args.notNull(r3, "HTTP request");
        if (r3.containsHeader("User-Agent") == true) goto L13;
        HttpParams r5 = r3.getParams();
        if (r5 == null) goto L7;
        String r6 = (String) r5.getParameter("http.useragent");
    L8:
        if (r6 != null) goto L10;
        r6 = this.userAgent;
    L10:
        if (r6 == null) goto L14;
        r3.addHeader("User-Agent", r6);
        return;
    L14:
        return;
    L7:
        r6 = null;
        goto L8
    }

    public RequestUserAgent() {
        this(null);
    }
}
