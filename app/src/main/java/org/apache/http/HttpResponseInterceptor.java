package org.apache.http;

import java.io.IOException;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpResponseInterceptor {
    void process(HttpResponse r3, HttpContext r4) throws HttpException, IOException;
}
