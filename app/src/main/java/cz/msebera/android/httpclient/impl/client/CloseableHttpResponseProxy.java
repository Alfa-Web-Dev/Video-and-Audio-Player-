package cz.msebera.android.httpclient.impl.client;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.methods.CloseableHttpResponse;
import cz.msebera.android.httpclient.util.EntityUtils;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
class CloseableHttpResponseProxy implements InvocationHandler {
    private static final Constructor<?> CONSTRUCTOR = null;
    private final HttpResponse original;

    static {
        CONSTRUCTOR = Proxy.getProxyClass(CloseableHttpResponseProxy.class.getClassLoader(), new Class[]{CloseableHttpResponse.class}).getConstructor(new Class[]{InvocationHandler.class});     // Catch: NoSuchMethodException -> L4
        return;
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    CloseableHttpResponseProxy(HttpResponse r3) {
        this.original = r3;
    }

    public static CloseableHttpResponse newProxy(HttpResponse r3) {
        return (CloseableHttpResponse) CONSTRUCTOR.newInstance(new Object[]{new CloseableHttpResponseProxy(r3)});
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    L10:
        e = move-exception;
        throw new IllegalStateException(e);
    L7:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public void close() throws IOException {
        EntityUtils.consume(this.original.getEntity());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
        if (r4.getName().equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE) == false) goto L13;
        close();
        return null;
    L13:
        return r4.invoke(this.original, r5);
    L8:
        e = move-exception;
        Throwable r6 = e.getCause();
        if (r6 == null) goto L12;
        throw r6;
    L12:
        throw e;
    }
}
