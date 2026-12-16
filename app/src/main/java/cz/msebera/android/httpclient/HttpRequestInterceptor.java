package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpRequestInterceptor {
    void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException;
}
