package com.bumptech.glide.load.model;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.Preconditions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ModelLoader<Model, Data> {

    public static class LoadData<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Key f25039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f25040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final DataFetcher f25041c;

        public LoadData(Key r3, DataFetcher r4) {
            this(r3, Collections.EMPTY_LIST, r4);
        }

        public LoadData(Key r3, List r4, DataFetcher r5) {
            this.f25039a = (Key) Preconditions.d(r3);
            this.f25040b = (List) Preconditions.d(r4);
            this.f25041c = (DataFetcher) Preconditions.d(r5);
        }
    }

    LoadData a(Object r3, int r4, int r5, Options r6);

    boolean b(Object r3);
}
