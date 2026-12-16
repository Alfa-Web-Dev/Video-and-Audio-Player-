package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnectionReuseStrategy {
    boolean keepAlive(HttpResponse r3, HttpContext r4);
}
