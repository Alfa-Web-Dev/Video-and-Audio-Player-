package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum m84 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m84 f10097a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m84 f10098b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m84 f10099c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m84 f10100d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ m84[] f10101e = null;

    static {
        m84 r3 = new m84("LAYOUT", 0);
        f10097a = r3;
        m84 r4 = new m84("VIEW_STATE", 1);
        f10098b = r4;
        m84 r5 = new m84("SCROLL", 2);
        f10099c = r5;
        m84 r6 = new m84("APP_STATE", 3);
        f10100d = r6;
        m84[] r7 = {r3, r4, r5, r6};
        f10101e = r7;
        EnumEntriesKt.a(r7);
    }

    public m84(String r3, int r4) {
        super(r3, r4);
    }

    public static m84[] values() {
        return (m84[]) f10101e.clone();
    }
}
