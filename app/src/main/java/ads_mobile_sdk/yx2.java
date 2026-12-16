package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum yx2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xx2 f19527a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final yx2 f19528b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final yx2 f19529c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final yx2 f19530d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ yx2[] f19531e = null;

    static {
        yx2 r3 = new yx2("UNKNOWN", 0);
        f19528b = r3;
        yx2 r4 = new yx2("FIFO", 1);
        f19529c = r4;
        yx2 r5 = new yx2("ECPM", 2);
        f19530d = r5;
        yx2[] r6 = {r3, r4, r5};
        f19531e = r6;
        EnumEntriesKt.a(r6);
        f19527a = new xx2();
    }

    public yx2(String r3, int r4) {
        super(r3, r4);
    }

    public static yx2[] values() {
        return (yx2[]) f19531e.clone();
    }
}
