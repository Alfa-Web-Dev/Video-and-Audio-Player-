package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum pz extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pz f12693a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pz f12694b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final pz f12695c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ pz[] f12696d = null;

    static {
        pz r3 = new pz("BACK_BUTTON", 0);
        f12693a = r3;
        pz r4 = new pz("CLOSE_BUTTON", 1);
        f12694b = r4;
        pz r5 = new pz("CUSTOM", 2);
        f12695c = r5;
        pz[] r6 = {r3, r4, r5, new pz("OTHER", 3), new pz("SWIPE_AWAY", 4)};
        f12696d = r6;
        EnumEntriesKt.a(r6);
    }

    public pz(String r3, int r4) {
        super(r3, r4);
    }

    public static pz[] values() {
        return (pz[]) f12696d.clone();
    }
}
