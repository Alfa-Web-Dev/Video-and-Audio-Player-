package com.airbnb.lottie;

/* JADX INFO: loaded from: classes2.dex */
public final enum RenderMode extends Enum<RenderMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RenderMode f22520a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RenderMode f22521b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RenderMode f22522c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ RenderMode[] f22523d = null;

    static {
        f22520a = new RenderMode("AUTOMATIC", 0);
        f22521b = new RenderMode("HARDWARE", 1);
        f22522c = new RenderMode("SOFTWARE", 2);
        f22523d = d();
    }

    private RenderMode(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ RenderMode[] d() {
        return new RenderMode[]{f22520a, f22521b, f22522c};
    }

    public static RenderMode valueOf(String r3) {
        return (RenderMode) Enum.valueOf(RenderMode.class, r3);
    }

    public static RenderMode[] values() {
        return (RenderMode[]) f22523d.clone();
    }

    public boolean f(int r5, boolean r6, int r7) {
        int r3 = ordinal();
        if (r3 != 1) goto L5;
        return false;
    L5:
        if (r3 == 2) goto L17;
        if (r6 == false) goto L11;
        if (r5 >= 28) goto L11;
        return true;
    L11:
        if (r7 <= 4) goto L14;
        return true;
    L14:
        if (r5 > 25) goto L16;
        return true;
    L16:
        return false;
    L17:
        return true;
    }
}
