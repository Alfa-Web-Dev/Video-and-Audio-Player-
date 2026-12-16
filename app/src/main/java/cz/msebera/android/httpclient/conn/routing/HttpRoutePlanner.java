package cz.msebera.android.httpclient.conn.routing;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpRoutePlanner {
    HttpRoute determineRoute(HttpHost r3, HttpRequest r4, HttpContext r5) throws HttpException;
}
