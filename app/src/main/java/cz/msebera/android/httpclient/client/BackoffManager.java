package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.conn.routing.HttpRoute;

/* JADX INFO: loaded from: classes6.dex */
public interface BackoffManager {
    void backOff(HttpRoute r3);

    void probe(HttpRoute r3);
}
