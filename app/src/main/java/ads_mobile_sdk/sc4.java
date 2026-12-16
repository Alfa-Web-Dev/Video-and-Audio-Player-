package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum sc4 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sc4 f14353a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sc4 f14354b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sc4 f14355c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sc4 f14356d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sc4 f14357e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ sc4[] f14358f = null;

    static {
        sc4 r3 = new sc4("DEFAULT", 0);
        f14353a = r3;
        sc4 r4 = new sc4("FIXED_RECTANGLE", 1);
        f14354b = r4;
        sc4 r5 = new sc4("FLUID_RECTANGLE", 2);
        f14355c = r5;
        sc4 r6 = new sc4("FULLSCREEN", 3);
        f14356d = r6;
        sc4 r7 = new sc4("VIDEO_RECT", 4);
        f14357e = r7;
        sc4[] r8 = {r3, r4, r5, r6, r7};
        f14358f = r8;
        EnumEntriesKt.a(r8);
    }

    public sc4(String r3, int r4) {
        super(r3, r4);
    }

    public static sc4[] values() {
        return (sc4[]) f14358f.clone();
    }
}
