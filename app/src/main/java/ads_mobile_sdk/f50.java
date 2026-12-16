package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum f50 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f50 f4338b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f50 f4339c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f50 f4340d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f50[] f4341e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4342a;

    static {
        f50 r3 = new f50("UNKNOWN", 0, -1);
        f50 r4 = new f50("STRING", 1, 0);
        f4338b = r4;
        f50 r5 = new f50("NUMBER", 2, 1);
        f4339c = r5;
        f50 r6 = new f50("BOOLEAN", 3, 2);
        f4340d = r6;
        f50[] r7 = {r3, r4, r5, r6};
        f4341e = r7;
        EnumEntriesKt.a(r7);
    }

    public f50(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4342a = r5;
    }

    public static f50[] values() {
        return (f50[]) f4341e.clone();
    }
}
