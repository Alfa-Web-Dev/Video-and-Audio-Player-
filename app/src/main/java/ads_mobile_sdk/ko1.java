package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ko1 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ko1 f8789a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ko1 f8790b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ko1 f8791c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ko1[] f8792d = null;

    static {
        ko1 r3 = new ko1("INITIALIZATION_NOT_STARTED", 0);
        f8789a = r3;
        ko1 r4 = new ko1("INITIALIZATION_STARTED", 1);
        f8790b = r4;
        ko1 r5 = new ko1("INITIALIZATION_COMPLETE", 2);
        f8791c = r5;
        ko1[] r6 = {r3, r4, r5};
        f8792d = r6;
        EnumEntriesKt.a(r6);
    }

    public ko1(String r3, int r4) {
        super(r3, r4);
    }

    public static ko1[] values() {
        return (ko1[]) f8792d.clone();
    }
}
