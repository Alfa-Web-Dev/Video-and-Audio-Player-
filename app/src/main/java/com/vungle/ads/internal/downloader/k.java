package com.vungle.ads.internal.downloader;

import androidx.media3.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final enum k extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f80439b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f80440c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f80441d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ k[] f80442e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80443a;

    static {
        k r3 = new k("CRITICAL", 0, C.RATE_UNSET_INT);
        f80439b = r3;
        k r4 = new k("HIGHEST", 1, 0);
        f80440c = r4;
        k r5 = new k("HIGH", 2, 1);
        k r6 = new k("LOWEST", 3, Integer.MAX_VALUE);
        f80441d = r6;
        f80442e = new k[]{r3, r4, r5, r6};
    }

    public k(String r3, int r4, int r5) {
        super(r3, r4);
        this.f80443a = r5;
    }

    public static k valueOf(String r3) {
        return (k) Enum.valueOf(k.class, r3);
    }

    public static k[] values() {
        return (k[]) f80442e.clone();
    }
}
