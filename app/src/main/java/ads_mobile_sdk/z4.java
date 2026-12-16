package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum z4 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z4 f19664a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z4 f19665b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z4 f19666c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z4[] f19667d = null;

    static {
        z4 r3 = new z4("IDLE", 0);
        f19664a = r3;
        z4 r4 = new z4("ALLOWED", 1);
        f19665b = r4;
        z4 r5 = new z4("ACTIVE", 2);
        f19666c = r5;
        z4[] r6 = {r3, r4, r5};
        f19667d = r6;
        EnumEntriesKt.a(r6);
    }

    public z4(String r3, int r4) {
        super(r3, r4);
    }

    public static z4[] values() {
        return (z4[]) f19667d.clone();
    }
}
