package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum vp3 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vp3 f17055a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ vp3[] f17056b = null;

    static {
        vp3 r3 = new vp3("BACKGROUND", 0);
        f17055a = r3;
        vp3[] r4 = {r3, new vp3("UI", 1)};
        f17056b = r4;
        EnumEntriesKt.a(r4);
    }

    public vp3(String r3, int r4) {
        super(r3, r4);
    }

    public static vp3[] values() {
        return (vp3[]) f17056b.clone();
    }
}
