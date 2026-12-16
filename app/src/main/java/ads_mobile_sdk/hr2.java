package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum hr2 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final hr2 f6534b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final hr2 f6535c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final hr2 f6536d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ hr2[] f6537e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6538a;

    static {
        hr2 r3 = new hr2("UNKNOWN", 0, 0);
        f6534b = r3;
        hr2 r4 = new hr2("PORTRAIT", 1, 1);
        f6535c = r4;
        hr2 r5 = new hr2("LANDSCAPE", 2, 2);
        f6536d = r5;
        hr2[] r6 = {r3, r4, r5};
        f6537e = r6;
        EnumEntriesKt.a(r6);
    }

    public hr2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f6538a = r5;
    }

    public static hr2[] values() {
        return (hr2[]) f6537e.clone();
    }
}
