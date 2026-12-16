package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpResponseFactory {
    HttpResponse newHttpResponse(ProtocolVersion r3, int r4, HttpContext r5);

    HttpResponse newHttpResponse(StatusLine r3, HttpContext r4);
}
