package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ye2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xe2 f18993a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ye2 f18994b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ye2 f18995c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye2 f18996d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ye2[] f18997e = null;

    static {
        ye2 r3 = new ye2("UNDEFINED", 0);
        f18994b = r3;
        ye2 r4 = new ye2("CLICK", 1);
        f18995c = r4;
        ye2 r5 = new ye2("NOTIFICATION_CLICK", 2);
        f18996d = r5;
        ye2[] r6 = {r3, r4, r5};
        f18997e = r6;
        EnumEntriesKt.a(r6);
        f18993a = new xe2();
    }

    public ye2(String r3, int r4) {
        super(r3, r4);
    }

    public static ye2[] values() {
        return (ye2[]) f18997e.clone();
    }
}
