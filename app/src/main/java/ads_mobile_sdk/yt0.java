package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum yt0 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xt0 f19340b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final yt0 f19341c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final yt0 f19342d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final yt0 f19343e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final yt0 f19344f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ yt0[] f19345g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19346a;

    static {
        yt0 r3 = new yt0("INVALID", 0, 0);
        f19341c = r3;
        yt0 r4 = new yt0("HAS_WATERFALL", 1, 1);
        f19342d = r4;
        yt0 r5 = new yt0("WATERFALL_FILL", 2, 2);
        f19343e = r5;
        yt0 r6 = new yt0("AD_SHOW", 3, 3);
        f19344f = r6;
        yt0[] r7 = {r3, r4, r5, r6};
        f19345g = r7;
        EnumEntriesKt.a(r7);
        f19340b = new xt0();
    }

    public yt0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f19346a = r5;
    }

    public static yt0[] values() {
        return (yt0[]) f19345g.clone();
    }
}
