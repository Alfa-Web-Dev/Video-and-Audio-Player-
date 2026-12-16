package com.vungle.ads.internal.model;

/* JADX INFO: loaded from: classes6.dex */
public final enum a extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80666a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f80667b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f80668c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f80669d = null;

    static {
        a r3 = new a("NEW", 0);
        f80666a = r3;
        a r4 = new a("DOWNLOAD_RUNNING", 1);
        a r5 = new a("DOWNLOAD_FAILED", 2);
        f80667b = r5;
        a r6 = new a("DOWNLOAD_SUCCESS", 3);
        f80668c = r6;
        f80669d = new a[]{r3, r4, r5, r6, new a("PROCESSED", 4)};
    }

    public a(String r3, int r4) {
        super(r3, r4);
    }

    public static a valueOf(String r3) {
        return (a) Enum.valueOf(a.class, r3);
    }

    public static a[] values() {
        return (a[]) f80669d.clone();
    }
}
