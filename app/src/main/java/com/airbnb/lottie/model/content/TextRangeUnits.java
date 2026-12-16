package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes2.dex */
public final enum TextRangeUnits extends Enum<TextRangeUnits> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TextRangeUnits f22997a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TextRangeUnits f22998b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ TextRangeUnits[] f22999c = null;

    static {
        f22997a = new TextRangeUnits("PERCENT", 0);
        f22998b = new TextRangeUnits("INDEX", 1);
        f22999c = d();
    }

    private TextRangeUnits(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ TextRangeUnits[] d() {
        return new TextRangeUnits[]{f22997a, f22998b};
    }

    public static TextRangeUnits valueOf(String r3) {
        return (TextRangeUnits) Enum.valueOf(TextRangeUnits.class, r3);
    }

    public static TextRangeUnits[] values() {
        return (TextRangeUnits[]) f22999c.clone();
    }
}
