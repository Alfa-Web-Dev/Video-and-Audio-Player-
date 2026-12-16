package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum y64 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y64 f18829a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y64 f18830b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y64 f18831c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y64 f18832d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y64 f18833e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y64 f18834f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y64[] f18835g = null;

    static {
        y64 r3 = new y64("RESULT_UNKNOWN", 0);
        f18829a = r3;
        y64 r4 = new y64("RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID", 1);
        f18830b = r4;
        y64 r5 = new y64("RESULT_UPDATED", 2);
        f18831c = r5;
        y64 r6 = new y64("RESULT_NOOP_NO_NEW_PROGRAM", 3);
        f18832d = r6;
        y64 r7 = new y64("RESULT_FAILURE_INVALID_RESPONSE", 4);
        f18833e = r7;
        y64 r8 = new y64("RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION", 5);
        f18834f = r8;
        f18835g = new y64[]{r3, r4, r5, r6, r7, r8};
    }

    public y64(String r3, int r4) {
        super(r3, r4);
    }

    public static y64[] values() {
        return (y64[]) f18835g.clone();
    }
}
