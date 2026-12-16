package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum ft0 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ft0 f5014b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ft0 f5015c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ft0 f5016d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ft0 f5017e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ft0 f5018f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ft0 f5019g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ft0[] f5020h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5021a;

    static {
        ft0 r3 = new ft0(0, "INTERNAL_ERROR", "Internal error.");
        f5014b = r3;
        ft0 r4 = new ft0(1, "NO_FILL_ERROR", "No fill.");
        f5015c = r4;
        ft0 r5 = new ft0(2, "TIMEOUT_ERROR", "Operation timed out.");
        f5016d = r5;
        ft0 r6 = new ft0(3, "WEB_VIEW_DESTROYED_ERROR", "The system WebView required for this operation was terminated.");
        f5017e = r6;
        ft0 r7 = new ft0(4, "SWIPEABLE_INTERSTITIAL_S2S_TYPE_UNSUPPORTED_ERROR", "Swipeable Interstitial is not supported for ");
        f5018f = r7;
        ft0 r8 = new ft0(5, "SWIPEABLE_INTERSTITIAL_MUTUALLY_EXCLUSIVE_CCG_ERROR", "Both SDK and publisher determined Custom Click Gesture are enabled on this request. Pick one to enable and make sure your ad unit is eligible.");
        f5019g = r8;
        ft0[] r9 = {r3, r4, r5, r6, r7, r8};
        f5020h = r9;
        EnumEntriesKt.a(r9);
    }

    public ft0(int r3, String r4, String r5) {
        super(r4, r3);
        this.f5021a = r5;
    }

    public static ft0[] values() {
        return (ft0[]) f5020h.clone();
    }

    public final String d() {
        return this.f5021a;
    }
}
