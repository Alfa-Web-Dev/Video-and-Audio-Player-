package ads_mobile_sdk;

import java.net.URL;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class pa1 implements i21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m03 f12212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zw f12213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xm0 f12214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f12215d;

    public pa1(n03 r3) {
        Intrinsics.h(r3, "cronetHttpClientProvider");
        this.f12212a = r3;
        this.f12215d = LazyKt.b(new oa1(this));
    }

    @Override // ads_mobile_sdk.i21
    public final Unit a(boolean r3, so1 r4) {
        Unit r5 = ((i90) this.f12215d.getValue()).a(r3, r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.i21
    public final Unit a(long r3, z8 r4) {
        Unit r5 = ((i90) this.f12215d.getValue()).a(r3, r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.i21
    public final Object a(String r3, Map r4, Continuation r5) {
        Object r6 = ((i90) this.f12215d.getValue()).a(r3, r4, r5);
        if (r6 != IntrinsicsKt.g()) goto L6;
        return r6;
    L6:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.i21
    public final Object a(ua1 r8, Duration r9, sd2 r10) {
        i90 r3 = (i90) this.f12215d.getValue();
        r3.getClass();
        return i21.b(r3, r8, r9, true, r10, 20);
    }

    @Override // ads_mobile_sdk.i21
    public final Object a(URL r3, uu0 r4, od4 r5) {
        return ((i90) this.f12215d.getValue()).a(r3, r4, r5);
    }

    @Override // ads_mobile_sdk.i21
    public final Object a(URL r3, Continuation r4) {
        return ((i90) this.f12215d.getValue()).a(r3, r4);
    }

    @Override // ads_mobile_sdk.i21
    public final Object a(ua1 r9, Duration r10, Map r11, boolean r12, boolean r13, Continuation r14) {
        return ((i90) this.f12215d.getValue()).a(r9, r10, r11, r12, r13, r14);
    }

    @Override // ads_mobile_sdk.i21
    public final Object a(URL r9, Duration r10, Map r11, boolean r12, boolean r13, Continuation r14) {
        return ((i90) this.f12215d.getValue()).a(r9, r10, r11, r12, r13, r14);
    }

    @Override // ads_mobile_sdk.i21
    public final void a(zw r3) {
        Intrinsics.h(r3, "chromeVariationsProvider");
        this.f12213b = r3;
        if (this.f12215d.isInitialized() == false) goto L6;
        i90 r4 = (i90) this.f12215d.getValue();
        zw r5 = this.f12213b;
        Intrinsics.e(r5);
        r4.getClass();
        Intrinsics.h(r5, "chromeVariationsProvider");
        r4.f6875i = r5;
        return;
    }

    @Override // ads_mobile_sdk.i21
    public final void a(bi1 r3) {
        Intrinsics.h(r3, "debugModeProvider");
        this.f12214c = r3;
        if (this.f12215d.isInitialized() == false) goto L6;
        i90 r4 = (i90) this.f12215d.getValue();
        xm0 r5 = this.f12214c;
        Intrinsics.e(r5);
        r4.getClass();
        Intrinsics.h(r5, "debugModeProvider");
        r4.f6876j = r5;
        return;
    }
}
