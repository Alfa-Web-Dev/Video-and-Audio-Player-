package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.params.HttpParams;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpMessage {
    void addHeader(Header r3);

    void addHeader(String r3, String r4);

    boolean containsHeader(String r3);

    Header[] getAllHeaders();

    Header getFirstHeader(String r3);

    Header[] getHeaders(String r3);

    Header getLastHeader(String r3);

    @Deprecated
    HttpParams getParams();

    ProtocolVersion getProtocolVersion();

    HeaderIterator headerIterator();

    HeaderIterator headerIterator(String r3);

    void removeHeader(Header r3);

    void removeHeaders(String r3);

    void setHeader(Header r3);

    void setHeader(String r3, String r4);

    void setHeaders(Header[] r3);

    @Deprecated
    void setParams(HttpParams r3);
}
