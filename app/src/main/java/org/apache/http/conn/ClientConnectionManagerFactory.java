package org.apache.http.conn;

import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public interface ClientConnectionManagerFactory {
    ClientConnectionManager newInstance(HttpParams r3, SchemeRegistry r4);
}
