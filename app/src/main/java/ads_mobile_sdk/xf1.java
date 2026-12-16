package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum xf1 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xf1 f18306a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xf1 f18307b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xf1 f18308c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ xf1[] f18309d = null;

    static {
        xf1 r3 = new xf1("AD_REQUESTED", 0);
        f18306a = r3;
        xf1 r4 = new xf1("AD_LOADED", 1);
        f18307b = r4;
        xf1 r5 = new xf1("AD_LOAD_FAILED", 2);
        f18308c = r5;
        xf1[] r6 = {r3, r4, r5};
        f18309d = r6;
        EnumEntriesKt.a(r6);
    }

    public xf1(String r3, int r4) {
        super(r3, r4);
    }

    public static xf1[] values() {
        return (xf1[]) f18309d.clone();
    }
}
