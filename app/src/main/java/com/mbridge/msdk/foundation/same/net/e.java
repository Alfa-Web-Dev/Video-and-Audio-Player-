package com.mbridge.msdk.foundation.same.net;

/* JADX INFO: loaded from: classes5.dex */
public class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.exception.a f53854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.toolbox.a f53855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f53856c;

    private e(T r3, com.mbridge.msdk.foundation.same.net.toolbox.a r4) {
        this.f53854a = null;
        this.f53856c = r3;
        this.f53855b = r4;
    }

    public static <T> e<T> a(T r3, com.mbridge.msdk.foundation.same.net.toolbox.a r4) {
        return new e(r3, r4);
    }
}
