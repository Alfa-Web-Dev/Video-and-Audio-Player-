package ads_mobile_sdk;

import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum md extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ld f10203b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f10204c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final md f10205d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final md f10206e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final md f10207f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final md f10208g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ md[] f10209h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10210a;

    static {
        int r3 = 0;
        md r4 = new md("UNKNOWN", 0, 0);
        f10205d = r4;
        md r5 = new md("CPM", 1, 1);
        f10206e = r5;
        md r6 = new md("CPC", 2, 2);
        f10207f = r6;
        md r7 = new md("ONE_PIXEL", 3, 3);
        f10208g = r7;
        md[] r8 = {r4, r5, r6, r7};
        f10209h = r8;
        EnumEntriesKt.a(r8);
        f10203b = new ld();
        md[] r9 = values();
        LinkedHashMap r10 = new LinkedHashMap(RangesKt.e(MapsKt.e(r9.length), 16));
        int r11 = r9.length;
    L3:
        if (r3 >= r11) goto L5;
        md r12 = r9[r3];
        r10.put(Integer.valueOf(r12.f10210a), r12);
        r3 = r3 + 1;
        goto L3
    L5:
        f10204c = r10;
    }

    public md(String r3, int r4, int r5) {
        super(r3, r4);
        this.f10210a = r5;
    }

    public static final /* synthetic */ LinkedHashMap d() {
        return f10204c;
    }

    public static md[] values() {
        return (md[]) f10209h.clone();
    }
}
