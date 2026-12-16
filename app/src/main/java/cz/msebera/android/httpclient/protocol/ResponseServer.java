package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.HttpResponseInterceptor;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class ResponseServer implements HttpResponseInterceptor {
    private final String originServer;

    public ResponseServer(String r3) {
        this.originServer = r3;
    }

    @Override // cz.msebera.android.httpclient.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws HttpException, IOException {
        Args.notNull(r3, "HTTP response");
        if (r3.containsHeader("Server") == true) goto L8;
        String r5 = this.originServer;
        if (r5 == null) goto L9;
        r3.addHeader("Server", r5);
        return;
    L9:
        return;
    }

    public ResponseServer() {
        this(null);
    }
}
