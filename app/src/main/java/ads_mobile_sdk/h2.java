package ads_mobile_sdk;

import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum h2 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f5918b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f5919c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h2 f5920d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h2 f5921e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h2 f5922f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h2[] f5923g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5924a;

    static {
        int r3 = 0;
        h2 r4 = new h2("FORMAT_DEFAULT", 0, 0);
        f5920d = r4;
        h2 r5 = new h2("ONE_PIXEL", 1, 1);
        f5921e = r5;
        h2 r6 = new h2("AD_LOAD", 2, 2);
        h2 r7 = new h2("NO_IMPRESSION", 3, 3);
        h2 r8 = new h2("THIRD_PARTY_SDK_CALLBACK", 4, 4);
        f5922f = r8;
        h2[] r9 = {r4, r5, r6, r7, r8};
        f5923g = r9;
        EnumEntriesKt.a(r9);
        f5918b = new g2();
        h2[] r10 = values();
        LinkedHashMap r11 = new LinkedHashMap(RangesKt.e(MapsKt.e(r10.length), 16));
        int r12 = r10.length;
    L3:
        if (r3 >= r12) goto L5;
        h2 r13 = r10[r3];
        r11.put(Integer.valueOf(r13.f5924a), r13);
        r3 = r3 + 1;
        goto L3
    L5:
        f5919c = r11;
    }

    public h2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f5924a = r5;
    }

    public static final /* synthetic */ LinkedHashMap d() {
        return f5919c;
    }

    public static h2[] values() {
        return (h2[]) f5923g.clone();
    }
}
