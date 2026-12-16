package org.apache.http.impl;

import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestFactory;
import org.apache.http.MethodNotSupportedException;
import org.apache.http.RequestLine;
import org.apache.http.message.BasicHttpEntityEnclosingRequest;
import org.apache.http.message.BasicHttpRequest;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultHttpRequestFactory implements HttpRequestFactory {
    private static final String[] RFC2616_COMMON_METHODS = null;
    private static final String[] RFC2616_ENTITY_ENC_METHODS = null;
    private static final String[] RFC2616_SPECIAL_METHODS = null;

    static {
        RFC2616_COMMON_METHODS = new String[]{"GET"};
        RFC2616_ENTITY_ENC_METHODS = new String[]{"POST", "PUT"};
        RFC2616_SPECIAL_METHODS = new String[]{"HEAD", "OPTIONS", "DELETE", "TRACE", "CONNECT"};
    }

    public DefaultHttpRequestFactory() {
    }

    private static boolean isOneOf(String[] r3, String r4) {
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L10;
        if (r3[r5].equalsIgnoreCase(r4) == true) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    @Override // org.apache.http.HttpRequestFactory
    public HttpRequest newHttpRequest(RequestLine r3) throws MethodNotSupportedException {
        if (r3 == null) goto L18;
        String r4 = r3.getMethod();
        if (isOneOf(RFC2616_COMMON_METHODS, r4) == false) goto L8;
        return new BasicHttpRequest(r3);
    L8:
        if (isOneOf(RFC2616_ENTITY_ENC_METHODS, r4) == false) goto L12;
        return new BasicHttpEntityEnclosingRequest(r3);
    L12:
        if (isOneOf(RFC2616_SPECIAL_METHODS, r4) == true) goto L14;
        StringBuffer r5 = new StringBuffer();
        r5.append(r4);
        r5.append(" method not supported");
        throw new MethodNotSupportedException(r5.toString());
    L14:
        return new BasicHttpRequest(r3);
    L18:
        throw new IllegalArgumentException("Request line may not be null");
    }

    @Override // org.apache.http.HttpRequestFactory
    public HttpRequest newHttpRequest(String r3, String r4) throws MethodNotSupportedException {
        if (isOneOf(RFC2616_COMMON_METHODS, r3) == false) goto L7;
        return new BasicHttpRequest(r3, r4);
    L7:
        if (isOneOf(RFC2616_ENTITY_ENC_METHODS, r3) == false) goto L11;
        return new BasicHttpEntityEnclosingRequest(r3, r4);
    L11:
        if (isOneOf(RFC2616_SPECIAL_METHODS, r3) == true) goto L13;
        StringBuffer r5 = new StringBuffer();
        r5.append(r3);
        r5.append(" method not supported");
        throw new MethodNotSupportedException(r5.toString());
    L13:
        return new BasicHttpRequest(r3, r4);
    }
}
