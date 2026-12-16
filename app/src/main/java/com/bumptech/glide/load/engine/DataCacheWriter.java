package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class DataCacheWriter<DataType> implements DiskCache.Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Encoder f24640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f24641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Options f24642c;

    DataCacheWriter(Encoder r3, Object r4, Options r5) {
        this.f24640a = r3;
        this.f24641b = r4;
        this.f24642c = r5;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Writer
    public boolean a(File r4) {
        return this.f24640a.a(this.f24641b, r4, this.f24642c);
    }
}
