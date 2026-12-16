package com.iab.omid.library.vungle.walking;

/* JADX INFO: loaded from: classes5.dex */
public final enum c extends Enum<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f46176a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f46177b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f46178c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ c[] f46179d = null;

    static {
        f46176a = new c("PARENT_VIEW", 0);
        f46177b = new c("OBSTRUCTION_VIEW", 1);
        f46178c = new c("UNDERLYING_VIEW", 2);
        f46179d = a();
    }

    private c(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ c[] a() {
        return new c[]{f46176a, f46177b, f46178c};
    }

    public static c valueOf(String r3) {
        return (c) Enum.valueOf(c.class, r3);
    }

    public static c[] values() {
        return (c[]) f46179d.clone();
    }
}
