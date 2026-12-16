package org.apache.http.impl.client;

import org.apache.http.HeaderElement;
import org.apache.http.HttpResponse;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.message.BasicHeaderElementIterator;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class DefaultConnectionKeepAliveStrategy implements ConnectionKeepAliveStrategy {
    public DefaultConnectionKeepAliveStrategy() {
    }

    @Override // org.apache.http.conn.ConnectionKeepAliveStrategy
    public long getKeepAliveDuration(HttpResponse r3, HttpContext r4) {
        if (r3 == null) goto L16;
        BasicHeaderElementIterator r5 = new BasicHeaderElementIterator(r3.headerIterator("Keep-Alive"));
    L5:
        if (r5.hasNext() == false) goto L13;
        HeaderElement r6 = r5.nextElement();
        String r7 = r6.getName();
        String r8 = r6.getValue();
        if (r8 == null) goto L5;
        if (r7.equalsIgnoreCase("timeout") == false) goto L5;
        return Long.parseLong(r8) * 1000;
    L13:
        return -1;
    L16:
        throw new IllegalArgumentException("HTTP response may not be null");
    }
}
