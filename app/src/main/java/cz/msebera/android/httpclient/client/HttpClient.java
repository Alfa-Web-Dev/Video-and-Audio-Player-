package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.conn.ClientConnectionManager;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpClient {
    HttpResponse execute(HttpHost r3, HttpRequest r4) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpHost r3, HttpRequest r4, HttpContext r5) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpUriRequest r3) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpUriRequest r3, HttpContext r4) throws IOException, ClientProtocolException;

    <T> T execute(HttpHost r3, HttpRequest r4, ResponseHandler<? extends T> r5) throws IOException, ClientProtocolException;

    <T> T execute(HttpHost r3, HttpRequest r4, ResponseHandler<? extends T> r5, HttpContext r6) throws IOException, ClientProtocolException;

    <T> T execute(HttpUriRequest r3, ResponseHandler<? extends T> r4) throws IOException, ClientProtocolException;

    <T> T execute(HttpUriRequest r3, ResponseHandler<? extends T> r4, HttpContext r5) throws IOException, ClientProtocolException;

    @Deprecated
    ClientConnectionManager getConnectionManager();

    @Deprecated
    HttpParams getParams();
}
