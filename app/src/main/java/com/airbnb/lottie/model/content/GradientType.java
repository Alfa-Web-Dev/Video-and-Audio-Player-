package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes2.dex */
public final enum GradientType extends Enum<GradientType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GradientType f22887a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final GradientType f22888b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ GradientType[] f22889c = null;

    static {
        f22887a = new GradientType("LINEAR", 0);
        f22888b = new GradientType("RADIAL", 1);
        f22889c = d();
    }

    private GradientType(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ GradientType[] d() {
        return new GradientType[]{f22887a, f22888b};
    }

    public static GradientType valueOf(String r3) {
        return (GradientType) Enum.valueOf(GradientType.class, r3);
    }

    public static GradientType[] values() {
        return (GradientType[]) f22889c.clone();
    }
}
