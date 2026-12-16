package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes2.dex */
public interface ResourceCallback {
    void b(GlideException r3);

    void c(Resource r3, DataSource r4, boolean r5);

    Object g();
}
