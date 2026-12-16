package com.airbnb.lottie.configurations.reducemotion;

/* JADX INFO: loaded from: classes2.dex */
public final enum ReducedMotionMode extends Enum<ReducedMotionMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReducedMotionMode f22754a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ReducedMotionMode f22755b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ReducedMotionMode[] f22756c = null;

    static {
        f22754a = new ReducedMotionMode("STANDARD_MOTION", 0);
        f22755b = new ReducedMotionMode("REDUCED_MOTION", 1);
        f22756c = d();
    }

    private ReducedMotionMode(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ReducedMotionMode[] d() {
        return new ReducedMotionMode[]{f22754a, f22755b};
    }

    public static ReducedMotionMode valueOf(String r3) {
        return (ReducedMotionMode) Enum.valueOf(ReducedMotionMode.class, r3);
    }

    public static ReducedMotionMode[] values() {
        return (ReducedMotionMode[]) f22756c.clone();
    }
}
