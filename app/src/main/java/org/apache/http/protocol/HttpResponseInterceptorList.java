package org.apache.http.protocol;

import java.util.List;
import org.apache.http.HttpResponseInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpResponseInterceptorList {
    void addResponseInterceptor(HttpResponseInterceptor r3);

    void addResponseInterceptor(HttpResponseInterceptor r3, int r4);

    void clearResponseInterceptors();

    HttpResponseInterceptor getResponseInterceptor(int r3);

    int getResponseInterceptorCount();

    void removeResponseInterceptorByClass(Class r3);

    void setInterceptors(List r3);
}
