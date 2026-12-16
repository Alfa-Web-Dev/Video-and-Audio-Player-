package cz.msebera.android.httpclient.client.utils;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.HttpClient;
import cz.msebera.android.httpclient.client.methods.CloseableHttpResponse;
import cz.msebera.android.httpclient.util.EntityUtils;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class HttpClientUtils {
    private HttpClientUtils() {
    }

    public static void closeQuietly(HttpResponse r3) {
        if (r3 == null) goto L10;
        HttpEntity r4 = r3.getEntity();
        if (r4 == null) goto L11;
        EntityUtils.consume(r4);     // Catch: IOException -> L7
        return;
    L12:
        return;
    L11:
        return;
    }

    public static void closeQuietly(CloseableHttpResponse r3) {
        if (r3 != null) goto L12;
        return;
    L12:
        EntityUtils.consume(r3.getEntity());     // Catch: Throwable -> L6
        r3.close();     // Catch: IOException -> L10
        return;
    L6:
        th = move-exception;
        r3.close();     // Catch: IOException -> L10
        throw th;     // Catch: IOException -> L10
    }

    public static void closeQuietly(HttpClient r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if ((r3 instanceof Closeable) == false) goto L11;
        ((Closeable) r3).close();     // Catch: IOException -> L7
        return;
    L12:
        return;
    }
}
