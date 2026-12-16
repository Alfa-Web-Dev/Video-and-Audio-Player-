package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnectionKeepAliveStrategy {
    long getKeepAliveDuration(HttpResponse r3, HttpContext r4);
}
