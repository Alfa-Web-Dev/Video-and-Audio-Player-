package com.bumptech.glide.load.resource;

import android.content.Context;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class UnitTransformation<T> implements Transformation<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Transformation f25122b = null;

    static {
        f25122b = new UnitTransformation();
    }

    private UnitTransformation() {
    }

    public static UnitTransformation c() {
        return (UnitTransformation) f25122b;
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource a(Context r3, Resource r4, int r5, int r6) {
        return r4;
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
    }
}
