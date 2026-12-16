package com.bumptech.glide.load.resource.bytes;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class BytesResource implements Resource<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f25246a;

    public BytesResource(byte[] r3) {
        this.f25246a = (byte[]) Preconditions.d(r3);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return byte[].class;
    }

    public byte[] b() {
        return this.f25246a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f25246a.length;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }
}
