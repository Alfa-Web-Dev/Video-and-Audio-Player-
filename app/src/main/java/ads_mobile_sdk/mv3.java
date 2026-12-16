package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum mv3 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mv3 f10490a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mv3 f10491b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mv3 f10492c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ mv3[] f10493d = null;

    static {
        mv3 r3 = new mv3("QUERY", 0);
        f10490a = r3;
        mv3 r4 = new mv3("VIEW", 1);
        f10491b = r4;
        mv3 r5 = new mv3("CLICK", 2);
        f10492c = r5;
        f10493d = new mv3[]{r3, r4, r5};
    }

    public mv3(String r3, int r4) {
        super(r3, r4);
    }

    public static mv3[] values() {
        return (mv3[]) f10493d.clone();
    }
}
