package ads_mobile_sdk;

import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final enum lz extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kz f9860b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lz f9861c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final lz f9862d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final lz f9863e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final lz f9864f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final lz f9865g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final lz f9866h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final lz f9867i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ lz[] f9868j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f9869a;

    static {
        ImmutableList r3 = ImmutableList.H(10, 9);
        Intrinsics.g(r3, "of(...)");
        lz r4 = new lz("TOP_LEFT", 0, r3);
        f9861c = r4;
        ImmutableList r6 = ImmutableList.H(10, 14);
        Intrinsics.g(r6, "of(...)");
        lz r5 = new lz("TOP_CENTER", 1, r6);
        f9862d = r5;
        ImmutableList r7 = ImmutableList.H(10, 11);
        Intrinsics.g(r7, "of(...)");
        lz r8 = new lz("TOP_RIGHT", 2, r7);
        f9863e = r8;
        ImmutableList r9 = ImmutableList.G(13);
        Intrinsics.g(r9, "of(...)");
        lz r10 = new lz("CENTER", 3, r9);
        f9864f = r10;
        ImmutableList r11 = ImmutableList.H(12, 9);
        Intrinsics.g(r11, "of(...)");
        lz r12 = new lz("BOTTOM_LEFT", 4, r11);
        f9865g = r12;
        ImmutableList r13 = ImmutableList.H(12, 14);
        Intrinsics.g(r13, "of(...)");
        lz r14 = new lz("BOTTOM_CENTER", 5, r13);
        f9866h = r14;
        ImmutableList r15 = ImmutableList.H(12, 11);
        Intrinsics.g(r15, "of(...)");
        lz r16 = new lz("BOTTOM_RIGHT", 6, r15);
        f9867i = r16;
        lz[] r17 = {r4, r5, r8, r10, r12, r14, r16};
        f9868j = r17;
        EnumEntriesKt.a(r17);
        f9860b = new kz();
    }

    public lz(String r3, int r4, ImmutableList r5) {
        super(r3, r4);
        this.f9869a = r5;
    }

    public static lz[] values() {
        return (lz[]) f9868j.clone();
    }
}
