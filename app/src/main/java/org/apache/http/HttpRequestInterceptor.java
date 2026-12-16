package org.apache.http;

import java.io.IOException;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpRequestInterceptor {
    void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException;
}
