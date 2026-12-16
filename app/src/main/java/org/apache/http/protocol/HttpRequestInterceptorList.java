package org.apache.http.protocol;

import java.util.List;
import org.apache.http.HttpRequestInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpRequestInterceptorList {
    void addRequestInterceptor(HttpRequestInterceptor r3);

    void addRequestInterceptor(HttpRequestInterceptor r3, int r4);

    void clearRequestInterceptors();

    HttpRequestInterceptor getRequestInterceptor(int r3);

    int getRequestInterceptorCount();

    void removeRequestInterceptorByClass(Class r3);

    void setInterceptors(List r3);
}
