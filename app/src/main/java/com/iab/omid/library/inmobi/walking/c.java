package com.iab.omid.library.inmobi.walking;

/* JADX INFO: loaded from: classes5.dex */
public final enum c extends Enum<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f45743a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f45744b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f45745c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ c[] f45746d = null;

    static {
        f45743a = new c("PARENT_VIEW", 0);
        f45744b = new c("OBSTRUCTION_VIEW", 1);
        f45745c = new c("UNDERLYING_VIEW", 2);
        f45746d = a();
    }

    private c(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ c[] a() {
        return new c[]{f45743a, f45744b, f45745c};
    }

    public static c valueOf(String r3) {
        return (c) Enum.valueOf(c.class, r3);
    }

    public static c[] values() {
        return (c[]) f45746d.clone();
    }
}
