package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpRequestInterceptor;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface HttpRequestInterceptorList {
    void addRequestInterceptor(HttpRequestInterceptor r3);

    void addRequestInterceptor(HttpRequestInterceptor r3, int r4);

    void clearRequestInterceptors();

    HttpRequestInterceptor getRequestInterceptor(int r3);

    int getRequestInterceptorCount();

    void removeRequestInterceptorByClass(Class<? extends HttpRequestInterceptor> r3);

    void setInterceptors(List<?> r3);
}
