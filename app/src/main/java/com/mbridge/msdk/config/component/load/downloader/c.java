package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: loaded from: classes5.dex */
public final enum c extends Enum<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f52099a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f52100b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f52101c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f52102d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ c[] f52103e = null;

    static {
        f52099a = new c("LOW", 0);
        f52100b = new c("MEDIUM", 1);
        f52101c = new c("HIGH", 2);
        f52102d = new c("IMMEDIATE", 3);
        f52103e = d();
    }

    private c(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ c[] d() {
        return new c[]{f52099a, f52100b, f52101c, f52102d};
    }

    public static c valueOf(String r3) {
        return (c) Enum.valueOf(c.class, r3);
    }

    public static c[] values() {
        return (c[]) f52103e.clone();
    }
}
