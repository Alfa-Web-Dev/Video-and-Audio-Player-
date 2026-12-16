package org.apache.http.client;

import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpClient {
    <T> T execute(HttpHost r3, HttpRequest r4, ResponseHandler<? extends T> r5) throws IOException, ClientProtocolException;

    <T> T execute(HttpHost r3, HttpRequest r4, ResponseHandler<? extends T> r5, HttpContext r6) throws IOException, ClientProtocolException;

    <T> T execute(HttpUriRequest r3, ResponseHandler<? extends T> r4) throws IOException, ClientProtocolException;

    <T> T execute(HttpUriRequest r3, ResponseHandler<? extends T> r4, HttpContext r5) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpHost r3, HttpRequest r4) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpHost r3, HttpRequest r4, HttpContext r5) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpUriRequest r3) throws IOException, ClientProtocolException;

    HttpResponse execute(HttpUriRequest r3, HttpContext r4) throws IOException, ClientProtocolException;

    ClientConnectionManager getConnectionManager();

    HttpParams getParams();
}
