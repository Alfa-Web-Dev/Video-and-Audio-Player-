package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum s62 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ s62[] f14237a = null;

    static {
        s62[] r3 = {new s62("UNKNOWN", 0), new s62("SMALL", 1), new s62("MEDIUM", 2)};
        f14237a = r3;
        EnumEntriesKt.a(r3);
    }

    public s62(String r3, int r4) {
        super(r3, r4);
    }

    public static s62[] values() {
        return (s62[]) f14237a.clone();
    }
}
