package com.bumptech.glide.load.resource.transcode;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes2.dex */
public class UnitTranscoder<Z> implements ResourceTranscoder<Z, Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final UnitTranscoder f25324a = null;

    static {
        f25324a = new UnitTranscoder();
    }

    public UnitTranscoder() {
    }

    public static ResourceTranscoder b() {
        return f25324a;
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource r3, Options r4) {
        return r3;
    }
}
