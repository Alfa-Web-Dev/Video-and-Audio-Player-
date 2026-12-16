package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum af2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af2 f377a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ af2[] f378b = null;

    static {
        af2 r3 = new af2("PENDING", 0);
        af2 r4 = new af2("READY_TO_PING", 1);
        f377a = r4;
        af2[] r5 = {r3, r4};
        f378b = r5;
        EnumEntriesKt.a(r5);
    }

    public af2(String r3, int r4) {
        super(r3, r4);
    }

    public static af2[] values() {
        return (af2[]) f378b.clone();
    }
}
