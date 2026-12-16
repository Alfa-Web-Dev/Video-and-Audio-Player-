package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum u62 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u62 f15856a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u62 f15857b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u62 f15858c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u62[] f15859d = null;

    static {
        u62 r3 = new u62("UNKNOWN", 0);
        u62 r4 = new u62("STATIC_SIZE", 1);
        f15856a = r4;
        u62 r5 = new u62("MATCH_PARENT", 2);
        f15857b = r5;
        u62 r6 = new u62("WRAP_CONTENT", 3);
        f15858c = r6;
        u62[] r7 = {r3, r4, r5, r6};
        f15859d = r7;
        EnumEntriesKt.a(r7);
    }

    public u62(String r3, int r4) {
        super(r3, r4);
    }

    public static u62[] values() {
        return (u62[]) f15859d.clone();
    }
}
