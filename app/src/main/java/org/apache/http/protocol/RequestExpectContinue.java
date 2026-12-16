package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: loaded from: classes7.dex */
public class RequestExpectContinue implements HttpRequestInterceptor {
    public RequestExpectContinue() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r5, HttpContext r6) throws HttpException, IOException {
        if (r5 == null) goto L16;
        if ((r5 instanceof HttpEntityEnclosingRequest) == false) goto L17;
        HttpEntity r7 = ((HttpEntityEnclosingRequest) r5).getEntity();
        if (r7 != null) goto L8;
        return;
    L8:
        if (r7.getContentLength() == 0) goto L19;
        ProtocolVersion r8 = r5.getRequestLine().getProtocolVersion();
        if (HttpProtocolParams.useExpectContinue(r5.getParams()) == true) goto L12;
        return;
    L12:
        if (r8.lessEquals(HttpVersion.HTTP_1_0) == true) goto L21;
        r5.addHeader("Expect", "100-continue");
        return;
    L21:
        return;
    L19:
        return;
    L17:
        return;
    L16:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
