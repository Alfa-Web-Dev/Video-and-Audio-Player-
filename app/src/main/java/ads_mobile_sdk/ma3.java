package ads_mobile_sdk;

import com.facebook.internal.AnalyticsEvents;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ma3 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ka3 f10160b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f10161c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ma3 f10162d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ma3 f10163e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ma3 f10164f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ma3 f10165g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ma3 f10166h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ma3 f10167i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ma3 f10168j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ma3 f10169k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ma3 f10170l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ma3 f10171m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ ma3[] f10172n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f10173o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10174a;

    static {
        ma3 r3 = new ma3(0, "UNKNOWN", "");
        f10162d = r3;
        ma3 r4 = new ma3(1, "APP_OPEN", "app_open_ad");
        f10163e = r4;
        ma3 r5 = new ma3(2, "BANNER", "banner");
        f10164f = r5;
        ma3 r6 = new ma3(3, "ICON", "icon");
        f10165g = r6;
        ma3 r7 = new ma3(4, "INTERSTITIAL", "interstitial");
        f10166h = r7;
        ma3 r8 = new ma3(5, SmartPlaylistEntity.ORIGIN_NATIVE, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        f10167i = r8;
        ma3 r9 = new ma3(6, "REWARDED", "rewarded");
        f10168j = r9;
        ma3 r10 = new ma3(7, "REWARDED_INTERSTITIAL", "rewarded_interstitial");
        f10169k = r10;
        ma3 r11 = new ma3(8, "SQUEEZEBACK", "squeezeback");
        f10170l = r11;
        ma3 r12 = new ma3(9, "SWIPEABLE_INTERSTITIAL", "swipeable_interstitial");
        f10171m = r12;
        ma3[] r13 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
        f10172n = r13;
        EnumEntries r14 = EnumEntriesKt.a(r13);
        f10173o = r14;
        f10160b = new ka3();
        LinkedHashMap r15 = new LinkedHashMap(RangesKt.e(MapsKt.e(CollectionsKt.y(r14, 10)), 16));
        Iterator<E> r16 = r14.iterator();
    L4:
        if (r16.hasNext() == false) goto L6;
        Object r17 = r16.next();
        r15.put(((ma3) r17).f10174a, r17);
        goto L4
    L6:
        f10161c = r15;
    }

    public ma3(int r3, String r4, String r5) {
        super(r4, r3);
        this.f10174a = r5;
    }

    public static ma3[] values() {
        return (ma3[]) f10172n.clone();
    }

    public final String d() {
        return this.f10174a;
    }

    public final boolean e() {
        switch(ordinal()) {
            case 0: goto L8;
            case 1: goto L8;
            case 2: goto L8;
            case 3: goto L6;
            case 4: goto L8;
            case 5: goto L6;
            case 6: goto L8;
            case 7: goto L8;
            case 8: goto L6;
            case 9: goto L8;
            default: goto L5;
        };
    L6:
        return true;
    L8:
        return false;
    L5:
        throw new NoWhenBranchMatchedException();
    }
}
