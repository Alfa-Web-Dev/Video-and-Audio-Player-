package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum zn2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zn2 f20149a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zn2 f20150b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zn2 f20151c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ zn2[] f20152d = null;

    static {
        zn2 r3 = new zn2("SUCCESS", 0);
        f20149a = r3;
        zn2 r4 = new zn2("FAILED", 1);
        f20150b = r4;
        zn2 r5 = new zn2("DISABLED", 2);
        f20151c = r5;
        zn2[] r6 = {r3, r4, r5};
        f20152d = r6;
        EnumEntriesKt.a(r6);
    }

    public zn2(String r3, int r4) {
        super(r3, r4);
    }

    public static zn2[] values() {
        return (zn2[]) f20152d.clone();
    }
}
