package com.bumptech.glide.util;

import com.bumptech.glide.ListPreloader;

/* JADX INFO: loaded from: classes2.dex */
public class FixedPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25587a;

    @Override // com.bumptech.glide.ListPreloader.PreloadSizeProvider
    public int[] a(Object r3, int r4, int r5) {
        return this.f25587a;
    }
}
