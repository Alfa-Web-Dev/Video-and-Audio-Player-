package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpHost;

/* JADX INFO: loaded from: classes6.dex */
public interface SchemePortResolver {
    int resolve(HttpHost r3) throws UnsupportedSchemeException;
}
