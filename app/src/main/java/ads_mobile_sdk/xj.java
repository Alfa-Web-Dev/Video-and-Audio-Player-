package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum xj extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xj f18382a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xj f18383b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xj f18384c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ xj[] f18385d = null;

    static {
        xj r3 = new xj("NO_ANR", 0);
        f18382a = r3;
        xj r4 = new xj("EARLY_ANR", 1);
        f18383b = r4;
        xj r5 = new xj("FULL_ANR", 2);
        f18384c = r5;
        xj[] r6 = {r3, r4, r5};
        f18385d = r6;
        EnumEntriesKt.a(r6);
    }

    public xj(String r3, int r4) {
        super(r3, r4);
    }

    public static xj[] values() {
        return (xj[]) f18385d.clone();
    }
}
