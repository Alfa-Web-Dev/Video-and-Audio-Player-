package com.inmobi.media;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3130o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f48863a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f48864b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f48865c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f48866d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f48867e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f48868f = null;

    static {
        f48863a = LazyKt.b(new i0.aa());
        f48864b = LazyKt.b(new i0.ba());
        f48865c = LazyKt.b(new i0.ca());
        f48866d = LazyKt.b(new i0.da());
        f48867e = LazyKt.b(new i0.ea());
        f48868f = LazyKt.b(new i0.fa());
    }

    public static final ExecutorService a() {
        Intrinsics.h("ExecutorProvider.IO", "name");
        return Executors.newCachedThreadPool(new B9("ExecutorProvider.IO", false));
    }

    public static final ExecutorService b() {
        Intrinsics.h("ExecutorProvider.high", "name");
        return Executors.newCachedThreadPool(new B9("ExecutorProvider.high", false));
    }

    public static final ExecutorService c() {
        Intrinsics.h("ExecutorProvider.highIO", "name");
        return Executors.newCachedThreadPool(new B9("ExecutorProvider.highIO", false));
    }

    public static final Wb d() {
        return new Wb();
    }

    public static final ExecutorService e() {
        Intrinsics.h("ExecutorProvider.normal", "name");
        return Executors.newCachedThreadPool(new B9("ExecutorProvider.normal", false));
    }

    public static final ExecutorService f() {
        Intrinsics.h("ExecutorProvider.single", "name");
        return Executors.newSingleThreadExecutor(new B9("ExecutorProvider.single", false));
    }
}
