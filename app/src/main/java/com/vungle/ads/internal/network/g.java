package com.vungle.ads.internal.network;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final enum g extends Enum {

    @NotNull
    public static final f Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f81003a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f81004b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g[] f81005c = null;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.f] */
    static {
        g r3 = new g("GET", 0);
        f81003a = r3;
        g r4 = new g("POST", 1);
        f81004b = r4;
        f81005c = new g[]{r3, r4};
        Companion = new f();
    }

    public g(String r3, int r4) {
        super(r3, r4);
    }

    public static g valueOf(String r3) {
        return (g) Enum.valueOf(g.class, r3);
    }

    public static g[] values() {
        return (g[]) f81005c.clone();
    }
}
