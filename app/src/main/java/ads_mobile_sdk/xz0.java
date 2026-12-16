package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum xz0 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xz0 f18623a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xz0 f18624b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xz0 f18625c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ xz0[] f18626d = null;

    static {
        xz0 r3 = new xz0("VIDEO_CONTROLS", 0);
        xz0 r4 = new xz0("CLOSE_AD", 1);
        f18623a = r4;
        xz0 r5 = new xz0("NOT_VISIBLE", 2);
        f18624b = r5;
        xz0 r6 = new xz0("OTHER", 3);
        f18625c = r6;
        f18626d = new xz0[]{r3, r4, r5, r6};
    }

    public xz0(String r3, int r4) {
        super(r3, r4);
    }

    public static xz0[] values() {
        return (xz0[]) f18626d.clone();
    }
}
