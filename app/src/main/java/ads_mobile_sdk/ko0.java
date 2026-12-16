package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
public final class ko0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f8787b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ay3 f8788a;

    static {
        f8787b = new KProperty[]{fl.a(ko0.class, "thirdPartyEventEmitter", "getThirdPartyEventEmitter()Lcom/google/android/libraries/ads/mobile/sdk/internal/event/ThirdPartyEventEmitter;", 0)};
    }

    public ko0() {
        this.f8788a = new ay3(null);
    }

    public final uy3 a() {
        return (uy3) this.f8788a.getValue(this, f8787b[0]);
    }

    public final void b() {
        uy3 r3 = a();
        if (r3 == null) goto L6;
        BuildersKt.f(null, new vy3((nz3) r3, null), 1, null);
        return;
    }

    public final void c() {
        uy3 r3 = a();
        if (r3 == null) goto L10;
        nz3 r4 = (nz3) r3;
        BuildersKt.f(null, new xy3(r4, null), 1, null);
        k2 r5 = r4.f11297b.f9058q0;
        if (r5 != k2.f8272d) goto L7;
    L8:
        f34.a(r4.f11296a, null, new yy3(r4, null), 3);
        return;
    L7:
        if (r5 == k2.f8273e) goto L8;
        return;
    }

    public final void d() {
        uy3 r3 = a();
        if (r3 == null) goto L6;
        nz3 r4 = (nz3) r3;
        f34.a(r4.f11296a, null, new zy3(r4, null), 3);
        return;
    }

    public final void e() {
        uy3 r3 = a();
        if (r3 == null) goto L6;
        ((nz3) r3).a();
        return;
    }

    public final void f() {
        uy3 r3 = a();
        if (r3 == null) goto L6;
        nz3 r4 = (nz3) r3;
        f34.a(r4.f11296a, null, new iz3(r4, null), 3);
        return;
    }

    public final void a(AdError r5) {
        Intrinsics.h(r5, "adError");
        uy3 r3 = a();
        if (r3 == null) goto L9;
        nz3 r4 = (nz3) r3;
        Intrinsics.h(r5, "adError");
        Job r6 = r4.f11302g;
        if (r6 == null) goto L7;
        Job.DefaultImpls.a(r6, null, 1, null);
    L7:
        f34.a(r4.f11296a, null, new wy3(r4, r5, null), 3);
        return;
    }
}
