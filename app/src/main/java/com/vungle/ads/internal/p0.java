package com.vungle.ads.internal;

/* JADX INFO: loaded from: classes6.dex */
public final enum p0 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f81088a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f81089b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f81090c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p0[] f81091d = null;

    static {
        p0 r3 = new p0("INIT_CACHED", 0);
        f81088a = r3;
        p0 r4 = new p0("INIT_FRESH", 1);
        f81089b = r4;
        p0 r5 = new p0("AD_RESPONSE", 2);
        f81090c = r5;
        f81091d = new p0[]{r3, r4, r5};
    }

    public p0(String r3, int r4) {
        super(r3, r4);
    }

    public static p0 valueOf(String r3) {
        return (p0) Enum.valueOf(p0.class, r3);
    }

    public static p0[] values() {
        return (p0[]) f81091d.clone();
    }
}
