package ads_mobile_sdk;

import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum k2 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j2 f8270b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f8271c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k2 f8272d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k2 f8273e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k2 f8274f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k2 f8275g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k2[] f8276h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8277a;

    static {
        int r3 = 0;
        k2 r4 = new k2("FORMAT_DEFAULT", 0, 0);
        f8272d = r4;
        k2 r5 = new k2("ON_AD_OPENED", 1, 1);
        f8273e = r5;
        k2 r6 = new k2("ON_AD_SHOW", 2, 2);
        f8274f = r6;
        k2 r7 = new k2("THIRD_PARTY_SDK_CALLBACK", 3, 3);
        f8275g = r7;
        k2[] r8 = {r4, r5, r6, r7};
        f8276h = r8;
        EnumEntriesKt.a(r8);
        f8270b = new j2();
        k2[] r9 = values();
        LinkedHashMap r10 = new LinkedHashMap(RangesKt.e(MapsKt.e(r9.length), 16));
        int r11 = r9.length;
    L3:
        if (r3 >= r11) goto L5;
        k2 r12 = r9[r3];
        r10.put(Integer.valueOf(r12.f8277a), r12);
        r3 = r3 + 1;
        goto L3
    L5:
        f8271c = r10;
    }

    public k2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f8277a = r5;
    }

    public static final /* synthetic */ LinkedHashMap d() {
        return f8271c;
    }

    public static k2[] values() {
        return (k2[]) f8276h.clone();
    }
}
