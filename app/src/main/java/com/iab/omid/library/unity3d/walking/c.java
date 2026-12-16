package com.iab.omid.library.unity3d.walking;

/* JADX INFO: loaded from: classes5.dex */
public final enum c extends Enum<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f46006a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f46007b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f46008c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ c[] f46009d = null;

    static {
        c r3 = new c("PARENT_VIEW", 0);
        f46006a = r3;
        c r4 = new c("OBSTRUCTION_VIEW", 1);
        f46007b = r4;
        c r5 = new c("UNDERLYING_VIEW", 2);
        f46008c = r5;
        f46009d = new c[]{r3, r4, r5};
    }

    private c(String r3, int r4) {
        super(r3, r4);
    }

    public static c valueOf(String r3) {
        return (c) Enum.valueOf(c.class, r3);
    }

    public static c[] values() {
        return (c[]) f46009d.clone();
    }
}
