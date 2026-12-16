package cz.msebera.android.httpclient.impl;

import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpRequestFactory;
import cz.msebera.android.httpclient.MethodNotSupportedException;
import cz.msebera.android.httpclient.RequestLine;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import cz.msebera.android.httpclient.message.BasicHttpEntityEnclosingRequest;
import cz.msebera.android.httpclient.message.BasicHttpRequest;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class DefaultHttpRequestFactory implements HttpRequestFactory {
    public static final DefaultHttpRequestFactory INSTANCE = null;
    private static final String[] RFC2616_COMMON_METHODS = null;
    private static final String[] RFC2616_ENTITY_ENC_METHODS = null;
    private static final String[] RFC2616_SPECIAL_METHODS = null;
    private static final String[] RFC5789_ENTITY_ENC_METHODS = null;

    static {
        INSTANCE = new DefaultHttpRequestFactory();
        RFC2616_COMMON_METHODS = new String[]{"GET"};
        RFC2616_ENTITY_ENC_METHODS = new String[]{"POST", "PUT"};
        RFC2616_SPECIAL_METHODS = new String[]{"HEAD", "OPTIONS", "DELETE", "TRACE", "CONNECT"};
        RFC5789_ENTITY_ENC_METHODS = new String[]{HttpPatch.METHOD_NAME};
    }

    public DefaultHttpRequestFactory() {
    }

    private static boolean isOneOf(String[] r4, String r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (r4[r6].equalsIgnoreCase(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // cz.msebera.android.httpclient.HttpRequestFactory
    public HttpRequest newHttpRequest(RequestLine r3) throws MethodNotSupportedException {
        Args.notNull(r3, "Request line");
        String r4 = r3.getMethod();
        if (isOneOf(RFC2616_COMMON_METHODS, r4) == false) goto L7;
        return new BasicHttpRequest(r3);
    L7:
        if (isOneOf(RFC2616_ENTITY_ENC_METHODS, r4) == false) goto L11;
        return new BasicHttpEntityEnclosingRequest(r3);
    L11:
        if (isOneOf(RFC2616_SPECIAL_METHODS, r4) == false) goto L15;
        return new BasicHttpRequest(r3);
    L15:
        if (isOneOf(RFC5789_ENTITY_ENC_METHODS, r4) == false) goto L19;
        return new BasicHttpEntityEnclosingRequest(r3);
    L19:
        throw new MethodNotSupportedException(r4 + " method not supported");
    }

    @Override // cz.msebera.android.httpclient.HttpRequestFactory
    public HttpRequest newHttpRequest(String r3, String r4) throws MethodNotSupportedException {
        if (isOneOf(RFC2616_COMMON_METHODS, r3) == false) goto L7;
        return new BasicHttpRequest(r3, r4);
    L7:
        if (isOneOf(RFC2616_ENTITY_ENC_METHODS, r3) == false) goto L11;
        return new BasicHttpEntityEnclosingRequest(r3, r4);
    L11:
        if (isOneOf(RFC2616_SPECIAL_METHODS, r3) == false) goto L15;
        return new BasicHttpRequest(r3, r4);
    L15:
        if (isOneOf(RFC5789_ENTITY_ENC_METHODS, r3) == false) goto L19;
        return new BasicHttpEntityEnclosingRequest(r3, r4);
    L19:
        throw new MethodNotSupportedException(r3 + " method not supported");
    }
}
