package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum mc1 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mc1 f10192b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mc1 f10193c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final mc1 f10194d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final mc1 f10195e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ mc1[] f10196f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10197a;

    static {
        mc1 r3 = new mc1(0, "DEFINED_BY_JAVASCRIPT", "definedByJavaScript");
        f10192b = r3;
        mc1 r4 = new mc1(1, "UNSPECIFIED", "unspecified");
        f10193c = r4;
        mc1 r5 = new mc1(2, "LOADED", "loaded");
        mc1 r6 = new mc1(3, "BEGIN_TO_RENDER", "beginToRender");
        f10194d = r6;
        mc1 r7 = new mc1(4, "ONE_PIXEL", "onePixel");
        f10195e = r7;
        f10196f = new mc1[]{r3, r4, r5, r6, r7, new mc1(5, "VIEWABLE", "viewable"), new mc1(6, "AUDIBLE", "audible"), new mc1(7, "OTHER", "other")};
    }

    public mc1(int r3, String r4, String r5) {
        super(r4, r3);
        this.f10197a = r5;
    }

    public static mc1[] values() {
        return (mc1[]) f10196f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f10197a;
    }
}
