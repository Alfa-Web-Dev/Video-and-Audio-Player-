package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum vu3 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ vu3[] f17115a = null;

    static {
        vu3[] r3 = {new vu3("BACKDROP", 0, 2.0f), new vu3("BANNER_CARD", 1, 3.0f), new vu3("CONFIRMED_CLICK_SCRIM", 2, 3.5f), new vu3("CLOSE_BUTTON", 3, 4.0f), new vu3("INTERACTION_BLOCKER", 4, 5.0f)};
        f17115a = r3;
        EnumEntriesKt.a(r3);
    }

    public vu3(String r3, int r4, float r5) {
        super(r3, r4);
    }

    public static vu3[] values() {
        return (vu3[]) f17115a.clone();
    }
}
