package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum tg1 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tg1 f15323a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final tg1 f15324b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final tg1 f15325c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final tg1 f15326d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ tg1[] f15327e = null;

    static {
        tg1 r3 = new tg1("UNKNOWN", 0);
        f15323a = r3;
        tg1 r4 = new tg1("API", 1);
        f15324b = r4;
        tg1 r5 = new tg1("GESTURE", 2);
        f15325c = r5;
        tg1 r6 = new tg1("DEBUG_MENU", 3);
        f15326d = r6;
        tg1[] r7 = {r3, r4, r5, r6};
        f15327e = r7;
        EnumEntriesKt.a(r7);
    }

    public tg1(String r3, int r4) {
        super(r3, r4);
    }

    public static tg1[] values() {
        return (tg1[]) f15327e.clone();
    }
}
