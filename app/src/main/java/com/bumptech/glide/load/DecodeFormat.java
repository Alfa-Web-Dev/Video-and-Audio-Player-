package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes2.dex */
public final enum DecodeFormat extends Enum<DecodeFormat> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecodeFormat f24541a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DecodeFormat f24542b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DecodeFormat f24543c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ DecodeFormat[] f24544d = null;

    static {
        DecodeFormat r3 = new DecodeFormat("PREFER_ARGB_8888", 0);
        f24541a = r3;
        f24542b = new DecodeFormat("PREFER_RGB_565", 1);
        f24544d = d();
        f24543c = r3;
    }

    private DecodeFormat(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ DecodeFormat[] d() {
        return new DecodeFormat[]{f24541a, f24542b};
    }

    public static DecodeFormat valueOf(String r3) {
        return (DecodeFormat) Enum.valueOf(DecodeFormat.class, r3);
    }

    public static DecodeFormat[] values() {
        return (DecodeFormat[]) f24544d.clone();
    }
}
