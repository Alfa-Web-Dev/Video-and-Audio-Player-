package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ku0 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ku0 f8925b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ku0 f8926c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ku0 f8927d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ku0[] f8928e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8929a;

    static {
        ku0 r3 = new ku0(0, "CLICK", "_ac");
        f8925b = r3;
        ku0 r4 = new ku0(1, "IMPRESSION", "_ai");
        f8926c = r4;
        ku0 r5 = new ku0(2, "REWARD", "_ar");
        f8927d = r5;
        ku0[] r6 = {r3, r4, r5};
        f8928e = r6;
        EnumEntriesKt.a(r6);
    }

    public ku0(int r3, String r4, String r5) {
        super(r4, r3);
        this.f8929a = r5;
    }

    public static ku0[] values() {
        return (ku0[]) f8928e.clone();
    }

    public final String d() {
        return this.f8929a;
    }
}
