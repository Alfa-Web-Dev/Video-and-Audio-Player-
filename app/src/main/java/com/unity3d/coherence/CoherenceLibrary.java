package com.unity3d.coherence;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class CoherenceLibrary {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile CoherenceLibrary f79945e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AttributesProvider f79946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityProvider f79947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoherenceProvider f79948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f79949d;

    private CoherenceLibrary(Context r5, int r6) {
        long r3 = CoherenceBridge.init(new Coherence(r5, r5.getSharedPreferences("com.unity3d.coherence.prefs", 0)), "0.1.0", r6);
        if (r3 == 0) goto L7;
        this.f79949d = r3;
        this.f79947b = new NativeIdentityProvider(this);
        this.f79946a = new NativeAttributesProvider(this);
        this.f79948c = new NativeCoherenceProvider(this);
        return;
    L7:
        throw new IllegalStateException("unity_coherence_library_init returned null (source=" + r6 + ")");
    }

    public static CoherenceLibrary c() {
        CoherenceLibrary r3 = f79945e;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
    }

    public static void d(CoherenceInitConfig r3) {
        if (r3 == null) goto L18;
        if (f79945e == null) goto L6;
        return;
    L6:
        monitor-enter(CoherenceLibrary.class);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (f79945e != null) goto L12;
        f79945e = new CoherenceLibrary(r3.a(), r3.b());     // Catch: Throwable -> L10
    L12:
        monitor-exit(CoherenceLibrary.class);     // Catch: Throwable -> L10
        return;
    L18:
        throw new IllegalArgumentException("config must not be null");
    }

    long a() {
        return this.f79949d;
    }

    public AttributesProvider b() {
        return this.f79946a;
    }
}
