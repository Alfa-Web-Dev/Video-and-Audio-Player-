package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum bo2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bo2 f1431a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bo2 f1432b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bo2 f1433c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bo2 f1434d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ bo2[] f1435e = null;

    static {
        bo2 r3 = new bo2("SUCCESS", 0);
        f1431a = r3;
        bo2 r4 = new bo2("FAILURE", 1);
        f1432b = r4;
        bo2 r5 = new bo2("RETRY", 2);
        f1433c = r5;
        bo2 r6 = new bo2("CACHE_DISABLED", 3);
        f1434d = r6;
        bo2[] r7 = {r3, r4, r5, r6};
        f1435e = r7;
        EnumEntriesKt.a(r7);
    }

    public bo2(String r3, int r4) {
        super(r3, r4);
    }

    public static bo2[] values() {
        return (bo2[]) f1435e.clone();
    }
}
