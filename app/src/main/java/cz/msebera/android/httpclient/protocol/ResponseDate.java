package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.HttpResponseInterceptor;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class ResponseDate implements HttpResponseInterceptor {
    private static final HttpDateGenerator DATE_GENERATOR = null;

    static {
        DATE_GENERATOR = new HttpDateGenerator();
    }

    public ResponseDate() {
    }

    @Override // cz.msebera.android.httpclient.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws HttpException, IOException {
        Args.notNull(r3, "HTTP response");
        if (r3.getStatusLine().getStatusCode() >= 200) goto L5;
        return;
    L5:
        if (r3.containsHeader("Date") == true) goto L9;
        r3.setHeader("Date", DATE_GENERATOR.getCurrentDate());
        return;
    }
}
