package com.bumptech.glide.load.data;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public interface DataFetcher<T> {

    public interface DataCallback<T> {
        void d(Object r3);

        void e(Exception r3);
    }

    Class a();

    void b();

    void c(Priority r3, DataCallback r4);

    void cancel();

    DataSource getDataSource();
}
