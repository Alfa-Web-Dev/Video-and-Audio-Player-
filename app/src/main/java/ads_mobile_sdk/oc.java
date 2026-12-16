package ads_mobile_sdk;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum oc extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nc f11535a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oc f11536b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oc f11537c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc f11538d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ oc[] f11539e = null;

    static {
        oc r3 = new oc("UNKNOWN", 0);
        f11536b = r3;
        oc r4 = new oc("BANNER", 1);
        oc r5 = new oc("INTERSTITIAL", 2);
        oc r6 = new oc(SmartPlaylistEntity.ORIGIN_NATIVE, 3);
        f11537c = r6;
        oc r7 = new oc("REWARDED", 4);
        oc r8 = new oc("APP_OPEN", 5);
        f11538d = r8;
        oc[] r9 = {r3, r4, r5, r6, r7, r8, new oc("REWARDED_INTERSTITIAL", 6), new oc("SWIPEABLE_INTERSTITIAL", 7), new oc("PICTURE_IN_PICTURE", 8), new oc("SQUEEZEBACK", 9)};
        f11539e = r9;
        EnumEntriesKt.a(r9);
        f11535a = new nc();
    }

    public oc(String r3, int r4) {
        super(r3, r4);
    }

    public static oc[] values() {
        return (oc[]) f11539e.clone();
    }
}
