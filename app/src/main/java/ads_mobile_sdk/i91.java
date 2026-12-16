package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum i91 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i91 f6885b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i91 f6886c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i91 f6887d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i91 f6888e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i91[] f6889f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6890a;

    static {
        i91 r3 = new i91(0, "UNKNOWN", "unknown");
        f6885b = r3;
        i91 r4 = new i91(1, "LEFT", "left");
        f6886c = r4;
        i91 r5 = new i91(2, "RIGHT", "right");
        f6887d = r5;
        i91 r6 = new i91(3, "DEVICE_FLAT", "device_flat");
        f6888e = r6;
        i91[] r7 = {r3, r4, r5, r6};
        f6889f = r7;
        EnumEntriesKt.a(r7);
    }

    public i91(int r3, String r4, String r5) {
        super(r4, r3);
        this.f6890a = r5;
    }

    public static i91[] values() {
        return (i91[]) f6889f.clone();
    }
}
