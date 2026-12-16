package org.apache.http;

import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpResponseFactory {
    HttpResponse newHttpResponse(ProtocolVersion r3, int r4, HttpContext r5);

    HttpResponse newHttpResponse(StatusLine r3, HttpContext r4);
}
