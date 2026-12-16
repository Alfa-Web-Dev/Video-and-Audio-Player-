package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum cv extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cv f2318a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cv f2319b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cv f2320c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cv f2321d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ cv[] f2322e = null;

    static {
        cv r3 = new cv("PRODUCTION", 0);
        f2318a = r3;
        cv r4 = new cv("DEVELOPMENT", 1);
        f2319b = r4;
        cv r5 = new cv("INTEGRATION_TEST", 2);
        f2320c = r5;
        cv r6 = new cv("ROBOLECTRIC_TEST", 3);
        f2321d = r6;
        cv[] r7 = {r3, r4, r5, r6};
        f2322e = r7;
        EnumEntriesKt.a(r7);
    }

    public cv(String r3, int r4) {
        super(r3, r4);
    }

    public static cv[] values() {
        return (cv[]) f2322e.clone();
    }
}
