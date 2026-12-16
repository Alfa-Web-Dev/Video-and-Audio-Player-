package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: loaded from: classes5.dex */
public final enum e extends Enum<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f52226a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f52227b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f52228c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f52229d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f52230e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f52231f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f52232g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f52233h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f52234i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ e[] f52235j = null;

    static {
        f52226a = new e("QUEUED", 0);
        f52227b = new e("RUNNING", 1);
        f52228c = new e("PAUSED", 2);
        f52229d = new e("COMPLETED", 3);
        f52230e = new e("CANCELLED", 4);
        f52231f = new e("FAILED", 5);
        f52232g = new e("DELAY", 6);
        f52233h = new e("RETRY", 7);
        f52234i = new e("UNKNOWN", 8);
        f52235j = d();
    }

    private e(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ e[] d() {
        return new e[]{f52226a, f52227b, f52228c, f52229d, f52230e, f52231f, f52232g, f52233h, f52234i};
    }

    public static e valueOf(String r3) {
        return (e) Enum.valueOf(e.class, r3);
    }

    public static e[] values() {
        return (e[]) f52235j.clone();
    }
}
