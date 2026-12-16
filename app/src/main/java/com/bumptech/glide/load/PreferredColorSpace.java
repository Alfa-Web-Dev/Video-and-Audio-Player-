package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes2.dex */
public final enum PreferredColorSpace extends Enum<PreferredColorSpace> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PreferredColorSpace f24570a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PreferredColorSpace f24571b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ PreferredColorSpace[] f24572c = null;

    static {
        f24570a = new PreferredColorSpace("SRGB", 0);
        f24571b = new PreferredColorSpace("DISPLAY_P3", 1);
        f24572c = d();
    }

    private PreferredColorSpace(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ PreferredColorSpace[] d() {
        return new PreferredColorSpace[]{f24570a, f24571b};
    }

    public static PreferredColorSpace valueOf(String r3) {
        return (PreferredColorSpace) Enum.valueOf(PreferredColorSpace.class, r3);
    }

    public static PreferredColorSpace[] values() {
        return (PreferredColorSpace[]) f24572c.clone();
    }
}
