package org.apache.http.conn.routing;

import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpRoutePlanner {
    HttpRoute determineRoute(HttpHost r3, HttpRequest r4, HttpContext r5) throws HttpException;
}
