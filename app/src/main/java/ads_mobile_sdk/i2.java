package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum i2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ i2[] f6697a = null;

    static {
        i2[] r3 = {new i2(0, "LANDSCAPE", "landscape"), new i2(1, "PORTRAIT", "portrait"), new i2(2, "UNKNOWN", "unknown")};
        f6697a = r3;
        EnumEntriesKt.a(r3);
    }

    public i2(int r3, String r4, String r5) {
        super(r4, r3);
    }

    public static i2[] values() {
        return (i2[]) f6697a.clone();
    }
}
