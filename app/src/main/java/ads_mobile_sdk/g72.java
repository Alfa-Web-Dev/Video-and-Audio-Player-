package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g72 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w42 f5386a;

    public g72(w42 r3) {
        Intrinsics.h(r3, "nativeAdCore");
        this.f5386a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r6, Map r7, Continuation r8) {
        z62 r3 = (z62) this.f5386a.f17374c.get();
        if (r3 == null) goto L26;
        a72 r4 = (a72) r3;
        monitor-enter(r4);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (r4.f180d.get() == false) goto L13;
        JsonObject r5 = new JsonObject();     // Catch: Throwable -> L11
        monitor-exit(r4);
    L27:
        Object r9 = r6.a(r5, "nativeAdViewSignalsReady", r8);
        if (r9 != IntrinsicsKt.g()) goto L31;
        return r9;
    L31:
        return Unit.f86163a;
    L13:
        InternalNativeAd r10 = r4.f185i;     // Catch: Throwable -> L11
        if (r10 == null) goto L21;
        w42 r11 = r10.s();     // Catch: Throwable -> L11
        if (r11 == null) goto L21;
        FrameLayout r12 = r4.f178b;     // Catch: Throwable -> L11
        LinkedHashMap r13 = r4.f184h;     // Catch: Throwable -> L11
        ImageView.ScaleType r14 = r4.f182f;     // Catch: Throwable -> L11
        if (r14 != null) goto L20;
        r14 = e72.f3503i;     // Catch: Throwable -> L11
    L20:
        r5 = r11.a(r12, r14, r13);     // Catch: Throwable -> L11
    L22:
        monitor-exit(r4);
    L21:
        r5 = new JsonObject();     // Catch: Throwable -> L11
        goto L22
    L26:
        r5 = new JsonObject();
        goto L27
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.J;
    }
}
