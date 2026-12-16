package org.apache.http;

import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpMessage {
    void addHeader(String r3, String r4);

    void addHeader(Header r3);

    boolean containsHeader(String r3);

    Header[] getAllHeaders();

    Header getFirstHeader(String r3);

    Header[] getHeaders(String r3);

    Header getLastHeader(String r3);

    HttpParams getParams();

    ProtocolVersion getProtocolVersion();

    HeaderIterator headerIterator();

    HeaderIterator headerIterator(String r3);

    void removeHeader(Header r3);

    void removeHeaders(String r3);

    void setHeader(String r3, String r4);

    void setHeader(Header r3);

    void setHeaders(Header[] r3);

    void setParams(HttpParams r3);
}
