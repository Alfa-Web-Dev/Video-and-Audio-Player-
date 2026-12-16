package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class g10 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f5232k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f5233l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc1 f5234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rs0 f5235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f10 f5236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f10 f5237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rs0 f5238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f10 f5239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f10 f5240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rs0 f5241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f10 f5242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f10 f5243j;

    static {
        Duration.Companion r3 = Duration.f90994b;
        f5232k = DurationKt.s(10, DurationUnit.f91004e);
    }

    public g10(yc1 r7) {
        Intrinsics.h(r7, "initializationConfigWrapper");
        this.f5234a = r7;
        d10 r8 = d10.f2417a;
        int r3 = Math.max(2, Math.min(10, Runtime.getRuntime().availableProcessors()));
        long r4 = f5232k;
        rs0 r5 = r8.a(r3, r4, "BG");
        this.f5235b = r5;
        f10 r6 = e10.a(r5.a());
        this.f5236c = r6;
        this.f5237d = r6;
        rs0 r9 = r8.a(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors())), r4, "Load");
        this.f5238e = r9;
        f10 r10 = e10.a(r9.a());
        this.f5239f = r10;
        this.f5240g = r10;
        rs0 r11 = r8.a(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors())), r4, "WebViewInit");
        this.f5241h = r11;
        f10 r12 = e10.a(r11.a());
        this.f5242i = r12;
        this.f5243j = r12;
    }

    public final f10 a() {
        return this.f5237d;
    }

    public final f10 b() {
        return this.f5240g;
    }
}
