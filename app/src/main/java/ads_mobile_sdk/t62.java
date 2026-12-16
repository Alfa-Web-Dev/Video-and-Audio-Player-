package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum t62 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t62 f15149b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t62 f15150c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t62 f15151d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t62 f15152e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t62 f15153f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t62 f15154g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t62[] f15155h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15156a;

    static {
        t62 r3 = new t62("SCROLL_VIEW_TYPE_NONE", 0, 0);
        f15149b = r3;
        t62 r4 = new t62("SCROLL_VIEW_TYPE_SCROLL_VIEW", 1, 1);
        f15150c = r4;
        t62 r5 = new t62("SCROLL_VIEW_TYPE_ABS_LIST_VIEW", 2, 2);
        f15151d = r5;
        t62 r6 = new t62("SCROLL_VIEW_TYPE_HORIZONTAL_SCROLL_VIEW", 3, 3);
        f15152e = r6;
        t62 r7 = new t62("SCROLL_VIEW_TYPE_SCROLLING_VIEW", 4, 4);
        f15153f = r7;
        t62 r8 = new t62("SCROLL_VIEW_TYPE_BY_KEYWORD", 5, 5);
        f15154g = r8;
        t62[] r9 = {r3, r4, r5, r6, r7, r8};
        f15155h = r9;
        EnumEntriesKt.a(r9);
    }

    public t62(String r3, int r4, int r5) {
        super(r3, r4);
        this.f15156a = r5;
    }

    public static t62[] values() {
        return (t62[]) f15155h.clone();
    }
}
