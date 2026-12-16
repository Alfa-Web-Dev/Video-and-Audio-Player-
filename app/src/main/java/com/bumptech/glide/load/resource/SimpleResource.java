package com.bumptech.glide.load.resource;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleResource<T> implements Resource<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f25121a;

    public SimpleResource(Object r3) {
        this.f25121a = Preconditions.d(r3);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return this.f25121a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Object get() {
        return this.f25121a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}
