package cz.msebera.android.httpclient.impl.client.cache;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import cz.msebera.android.httpclient.HttpResponse;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
class ResponseProxyHandler implements InvocationHandler {
    private static final Method CLOSE_METHOD = null;
    private final HttpResponse original;

    static {
        CLOSE_METHOD = Closeable.class.getMethod(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, null);     // Catch: NoSuchMethodException -> L4
        return;
    L4:
        e = move-exception;
        throw new Error(e);
    }

    ResponseProxyHandler(HttpResponse r3) {
        this.original = r3;
    }

    public void close() throws IOException {
        IOUtils.consume(this.original.getEntity());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object r3, Method r4, Object[] r5) throws Throwable {
        if (r4.equals(CLOSE_METHOD) == false) goto L13;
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
