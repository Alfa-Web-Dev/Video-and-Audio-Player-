package com.mbridge.msdk.config.component.common.express;

/* JADX INFO: loaded from: classes5.dex */
public final enum e extends Enum<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f51858a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f51859b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ e[] f51860c = null;

    static {
        f51858a = new e("ASSIGNMENT", 0);
        f51859b = new e("OTHER", 1);
        f51860c = d();
    }

    private e(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ e[] d() {
        return new e[]{f51858a, f51859b};
    }

    public static e valueOf(String r3) {
        return (e) Enum.valueOf(e.class, r3);
    }

    public static e[] values() {
        return (e[]) f51860c.clone();
    }
}
