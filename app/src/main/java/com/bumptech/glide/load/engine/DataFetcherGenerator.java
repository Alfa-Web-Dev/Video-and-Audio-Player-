package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;

/* JADX INFO: loaded from: classes2.dex */
interface DataFetcherGenerator {

    public interface FetcherReadyCallback {
        void b(Key r3, Exception r4, DataFetcher r5, DataSource r6);

        void d();

        void f(Key r3, Object r4, DataFetcher r5, DataSource r6, Key r7);
    }

    boolean a();

    void cancel();
}
