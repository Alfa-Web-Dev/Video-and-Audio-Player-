package com.airbnb.lottie;

/* JADX INFO: loaded from: classes2.dex */
public final enum LottieFeatureFlag extends Enum<LottieFeatureFlag> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LottieFeatureFlag f22471b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ LottieFeatureFlag[] f22472c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22473a;

    static {
        f22471b = new LottieFeatureFlag("MergePathsApi19", 0, 19);
        f22472c = d();
    }

    private LottieFeatureFlag(String r3, int r4, int r5) {
        super(r3, r4);
        this.f22473a = r5;
    }

    private static /* synthetic */ LottieFeatureFlag[] d() {
        return new LottieFeatureFlag[]{f22471b};
    }

    public static LottieFeatureFlag valueOf(String r3) {
        return (LottieFeatureFlag) Enum.valueOf(LottieFeatureFlag.class, r3);
    }

    public static LottieFeatureFlag[] values() {
        return (LottieFeatureFlag[]) f22472c.clone();
    }
}
