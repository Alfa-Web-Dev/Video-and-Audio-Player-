package cz.msebera.android.httpclient.client.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.config.RequestConfig;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RequestAcceptEncoding implements HttpRequestInterceptor {
    private final String acceptEncoding;

    public RequestAcceptEncoding(List<String> r4) {
        if (r4 != null) goto L5;
    L14:
        this.acceptEncoding = "gzip,deflate";
        return;
    L5:
        if (r4.isEmpty() == true) goto L14;
        StringBuilder r3 = new StringBuilder();
        int r5 = 0;
    L8:
        if (r5 >= r4.size()) goto L12;
        if (r5 <= 0) goto L11;
        r3.append(",");
    L11:
        r3.append(r4.get(r5));
        r5 = r5 + 1;
        goto L8
    L12:
        this.acceptEncoding = r3.toString();
    }

    @Override // cz.msebera.android.httpclient.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        RequestConfig r5 = HttpClientContext.adapt(r4).getRequestConfig();
        if (r3.containsHeader("Accept-Encoding") == false) goto L5;
        return;
    L5:
        if (r5.isContentCompressionEnabled() == false) goto L9;
        r3.addHeader("Accept-Encoding", this.acceptEncoding);
        return;
    }

    public RequestAcceptEncoding() {
        this(null);
    }
}
