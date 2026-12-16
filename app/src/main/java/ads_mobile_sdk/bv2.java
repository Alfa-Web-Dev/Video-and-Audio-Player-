package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum bv2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv2 f1543a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bv2 f1544b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ bv2[] f1545c = null;

    static {
        bv2 r3 = new bv2("ON_AD_PRELOADED", 0);
        f1543a = r3;
        bv2 r4 = new bv2("ON_AD_FAILED_TO_PRELOAD", 1);
        f1544b = r4;
        bv2[] r5 = {r3, r4};
        f1545c = r5;
        EnumEntriesKt.a(r5);
    }

    public bv2(String r3, int r4) {
        super(r3, r4);
    }

    public static bv2[] values() {
        return (bv2[]) f1545c.clone();
    }
}
