package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.target.Target;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class ExperimentalRequestListener<ResourceT> implements RequestListener<ResourceT> {
    public void b(Object r3) {
    }

    public abstract boolean c(Object r3, Object r4, Target r5, DataSource r6, boolean r7, boolean r8);
}
