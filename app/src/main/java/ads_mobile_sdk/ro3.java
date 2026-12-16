package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ro3 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ro3 f13931a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ro3 f13932b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ ro3[] f13933c = null;

    static {
        ro3 r3 = new ro3("REQUIRED", 0);
        f13931a = r3;
        ro3 r4 = new ro3("OPTIONAL", 1);
        f13932b = r4;
        ro3[] r5 = {r3, r4};
        f13933c = r5;
        EnumEntriesKt.a(r5);
    }

    public ro3(String r3, int r4) {
        super(r3, r4);
    }

    public static ro3[] values() {
        return (ro3[]) f13933c.clone();
    }
}
