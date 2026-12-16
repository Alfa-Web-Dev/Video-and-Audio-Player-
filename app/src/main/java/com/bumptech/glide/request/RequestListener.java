package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.Target;

/* JADX INFO: loaded from: classes2.dex */
public interface RequestListener<R> {
    boolean a(GlideException r3, Object r4, Target r5, boolean r6);

    boolean f(Object r3, Object r4, Target r5, DataSource r6, boolean r7);
}
