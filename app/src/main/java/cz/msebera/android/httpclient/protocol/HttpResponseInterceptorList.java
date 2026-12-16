package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpResponseInterceptor;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface HttpResponseInterceptorList {
    void addResponseInterceptor(HttpResponseInterceptor r3);

    void addResponseInterceptor(HttpResponseInterceptor r3, int r4);

    void clearResponseInterceptors();

    HttpResponseInterceptor getResponseInterceptor(int r3);

    int getResponseInterceptorCount();

    void removeResponseInterceptorByClass(Class<? extends HttpResponseInterceptor> r3);

    void setInterceptors(List<?> r3);
}
