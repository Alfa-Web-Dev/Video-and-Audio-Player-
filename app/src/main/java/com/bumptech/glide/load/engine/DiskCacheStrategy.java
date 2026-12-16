package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DiskCacheStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DiskCacheStrategy f24714a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DiskCacheStrategy f24715b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DiskCacheStrategy f24716c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DiskCacheStrategy f24717d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DiskCacheStrategy f24718e = null;

    static {
        f24714a = new AnonymousClass1();
        f24715b = new AnonymousClass2();
        f24716c = new AnonymousClass3();
        f24717d = new AnonymousClass4();
        f24718e = new AnonymousClass5();
    }

    public DiskCacheStrategy() {
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource r3);

    public abstract boolean d(boolean r3, DataSource r4, EncodeStrategy r5);
}
