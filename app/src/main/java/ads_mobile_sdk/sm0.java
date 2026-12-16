package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum sm0 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sm0 f14605a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sm0 f14606b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sm0 f14607c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sm0 f14608d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ sm0[] f14609e = null;

    static {
        sm0 r3 = new sm0("START", 0);
        f14605a = r3;
        sm0 r4 = new sm0("HOLDING", 1);
        f14606b = r4;
        sm0 r5 = new sm0("COMPLETE", 2);
        f14607c = r5;
        sm0 r6 = new sm0("NOT_DEBUG_GESTURE", 3);
        f14608d = r6;
        sm0[] r7 = {r3, r4, r5, r6};
        f14609e = r7;
        EnumEntriesKt.a(r7);
    }

    public sm0(String r3, int r4) {
        super(r3, r4);
    }

    public static sm0[] values() {
        return (sm0[]) f14609e.clone();
    }
}
