package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes5.dex */
public class v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f57149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.mbridge.msdk.tracker.network.b.a f57150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f57151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57152d;

    public interface a {
        void a(b0 r3);
    }

    public interface b<T> {
        void a(T r3);
    }

    private v(T r3, com.mbridge.msdk.tracker.network.b.a r4) {
        this.f57152d = false;
        this.f57149a = r3;
        this.f57150b = r4;
        this.f57151c = null;
    }

    public static <T> v<T> a(T r3, com.mbridge.msdk.tracker.network.b.a r4) {
        return new v(r3, r4);
    }

    public static <T> v<T> a(b0 r3) {
        return new v(r3);
    }

    public boolean a() {
        if (this.f57151c != null) goto L6;
        return true;
    L6:
        return false;
    }

    private v(b0 r3) {
        this.f57152d = false;
        this.f57149a = null;
        this.f57150b = null;
        this.f57151c = r3;
    }
}
