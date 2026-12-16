package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes2.dex */
public final class GlideSuppliers {

    public interface GlideSupplier<T> {
        Object get();
    }

    public static GlideSupplier a(final GlideSupplier r3) {
        return new AnonymousClass1(r3);
    }
}
