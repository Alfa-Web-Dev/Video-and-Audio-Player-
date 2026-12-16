package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.HttpResponseInterceptor;
import cz.msebera.android.httpclient.HttpVersion;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class ResponseContent implements HttpResponseInterceptor {
    private final boolean overwrite;

    public ResponseContent() {
        this(false);
    }

    @Override // cz.msebera.android.httpclient.HttpResponseInterceptor
    public void process(HttpResponse r8, HttpContext r9) throws HttpException, IOException {
        Args.notNull(r8, "HTTP response");
        if (this.overwrite == false) goto L6;
        r8.removeHeaders("Transfer-Encoding");
        r8.removeHeaders("Content-Length");
    L9:
        ProtocolVersion r10 = r8.getStatusLine().getProtocolVersion();
        HttpEntity r3 = r8.getEntity();
        if (r3 == null) goto L30;
        long r4 = r3.getContentLength();
        if (r3.isChunked() == false) goto L17;
        if (r10.lessEquals(HttpVersion.HTTP_1_0) == true) goto L17;
        r8.addHeader("Transfer-Encoding", "chunked");
    L20:
        if (r3.getContentType() == null) goto L25;
        if (r8.containsHeader("Content-Type") == true) goto L25;
        r8.addHeader(r3.getContentType());
    L25:
        if (r3.getContentEncoding() != null) goto L27;
        return;
    L27:
        if (r8.containsHeader("Content-Encoding") == true) goto L43;
        r8.addHeader(r3.getContentEncoding());
        return;
    L43:
        return;
    L17:
        if (r4 < 0) goto L20;
        r8.addHeader("Content-Length", Long.toString(r3.getContentLength()));
        goto L20
    L30:
        int r11 = r8.getStatusLine().getStatusCode();
        if (r11 != 204) goto L33;
        return;
    L33:
        if (r11 != 304) goto L35;
        return;
    L35:
        if (r11 == 205) goto L46;
        r8.addHeader("Content-Length", "0");
        return;
    L46:
        return;
    L6:
        if (r8.containsHeader("Transfer-Encoding") == true) goto L41;
        if (r8.containsHeader("Content-Length") == false) goto L9;
        throw new ProtocolException("Content-Length header already present");
    L41:
        throw new ProtocolException("Transfer-encoding header already present");
    }

    public ResponseContent(boolean r3) {
        this.overwrite = r3;
    }
}
