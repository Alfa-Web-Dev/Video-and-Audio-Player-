package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Future {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f80556b = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Future f80557a;

    static {
    }

    public b(Future r3) {
        this.f80557a = r3;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r3) {
        Future r4 = this.f80557a;
        if (r4 != null) goto L5;
        return false;
    L5:
        return r4.cancel(r3);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Future r3 = this.f80557a;     // Catch: ExecutionException -> L7 InterruptedException -> L11
        if (r3 == null) goto L9;
        return r3.get();
    L9:
        return null;
    L11:
        boolean r4 = v.f81488a;
        String r5 = f80556b;
        Intrinsics.g(r5, AbstractID3v1Tag.TAG);
        u.c(r5, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
        Thread.currentThread().interrupt();
    L12:
        return null;
    L7:
        e = move-exception;
        boolean r6 = v.f81488a;
        String r7 = f80556b;
        Intrinsics.g(r7, AbstractID3v1Tag.TAG);
        u.a(r7, "error on execution", e);
        goto L12
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        Future r3 = this.f80557a;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Future r3 = this.f80557a;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r4, TimeUnit r6) {
        Intrinsics.h(r6, "unit");
        Future r3 = this.f80557a;     // Catch: TimeoutException -> L7 ExecutionException -> L9 InterruptedException -> L14
        if (r3 == null) goto L11;
        return r3.get(r4, r6);
    L11:
        return null;
    L14:
        boolean r5 = v.f81488a;
        String r7 = f80556b;
        Intrinsics.g(r7, AbstractID3v1Tag.TAG);
        u.c(r7, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
        Thread.currentThread().interrupt();
    L15:
        return null;
    L9:
        e = move-exception;
        boolean r8 = v.f81488a;
        String r9 = f80556b;
        Intrinsics.g(r9, AbstractID3v1Tag.TAG);
        u.a(r9, "error on execution", e);
    L7:
        e = move-exception;
        boolean r10 = v.f81488a;
        String r11 = f80556b;
        Intrinsics.g(r11, AbstractID3v1Tag.TAG);
        u.a(r11, "error on timeout", e);
        Intrinsics.g(r11, AbstractID3v1Tag.TAG);
        u.c(r11, "future.get() Timeout on Thread " + Thread.currentThread().getName());
        goto L15
    }
}
