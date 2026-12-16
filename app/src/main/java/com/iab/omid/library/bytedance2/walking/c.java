package com.iab.omid.library.bytedance2.walking;

/* JADX INFO: loaded from: classes5.dex */
public final enum c extends Enum<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f45601a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f45602b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f45603c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ c[] f45604d = null;

    static {
        c r3 = new c("PARENT_VIEW", 0);
        f45601a = r3;
        c r4 = new c("OBSTRUCTION_VIEW", 1);
        f45602b = r4;
        c r5 = new c("UNDERLYING_VIEW", 2);
        f45603c = r5;
        f45604d = new c[]{r3, r4, r5};
    }

    private c(String r3, int r4) {
        super(r3, r4);
    }

    public static c valueOf(String r3) {
        return (c) Enum.valueOf(c.class, r3);
    }

    public static c[] values() {
        return (c[]) f45604d.clone();
    }
}
