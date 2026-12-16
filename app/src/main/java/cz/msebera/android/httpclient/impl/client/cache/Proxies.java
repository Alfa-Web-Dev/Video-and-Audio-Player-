package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.methods.CloseableHttpResponse;
import cz.msebera.android.httpclient.util.Args;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes6.dex */
class Proxies {
    Proxies() {
    }

    public static CloseableHttpResponse enhanceResponse(HttpResponse r3) {
        Args.notNull(r3, "HTTP response");
        if ((r3 instanceof CloseableHttpResponse) == false) goto L7;
        return (CloseableHttpResponse) r3;
    L7:
        return (CloseableHttpResponse) Proxy.newProxyInstance(ResponseProxyHandler.class.getClassLoader(), new Class[]{CloseableHttpResponse.class}, new ResponseProxyHandler(r3));
    }
}
