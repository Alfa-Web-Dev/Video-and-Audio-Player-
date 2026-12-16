package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpEntityEnclosingRequest;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestInterceptor;
import cz.msebera.android.httpclient.HttpVersion;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RequestExpectContinue implements HttpRequestInterceptor {
    private final boolean activeByDefault;

    @Deprecated
    public RequestExpectContinue() {
        this(false);
    }

    @Override // cz.msebera.android.httpclient.HttpRequestInterceptor
    public void process(HttpRequest r6, HttpContext r7) throws HttpException, IOException {
        Args.notNull(r6, "HTTP request");
        if (r6.containsHeader("Expect") == false) goto L5;
        return;
    L5:
        if ((r6 instanceof HttpEntityEnclosingRequest) == false) goto L17;
        ProtocolVersion r3 = r6.getRequestLine().getProtocolVersion();
        HttpEntity r4 = ((HttpEntityEnclosingRequest) r6).getEntity();
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.getContentLength() != 0) goto L11;
        return;
    L11:
        if (r3.lessEquals(HttpVersion.HTTP_1_0) == false) goto L13;
        return;
    L13:
        if (r6.getParams().getBooleanParameter("http.protocol.expect-continue", this.activeByDefault) == false) goto L21;
        r6.addHeader("Expect", "100-continue");
        return;
    L21:
        return;
    }

    public RequestExpectContinue(boolean r3) {
        this.activeByDefault = r3;
    }
}
