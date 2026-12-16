package org.apache.http;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpRequestFactory {
    HttpRequest newHttpRequest(String r3, String r4) throws MethodNotSupportedException;

    HttpRequest newHttpRequest(RequestLine r3) throws MethodNotSupportedException;
}
