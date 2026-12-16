package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpRequestFactory {
    HttpRequest newHttpRequest(RequestLine r3) throws MethodNotSupportedException;

    HttpRequest newHttpRequest(String r3, String r4) throws MethodNotSupportedException;
}
