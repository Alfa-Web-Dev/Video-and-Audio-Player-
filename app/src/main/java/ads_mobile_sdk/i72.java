package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i72 implements ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w42 f6836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vv1 f6837b;

    public i72(w42 r3) {
        Intrinsics.h(r3, "nativeAdCore");
        this.f6836a = r3;
        this.f6837b = new vv1();
    }

    @Override // ads_mobile_sdk.ke
    public final Object b(boolean r5, Continuation r6) {
        if (r5 == false) goto L15;
        if (this.f6837b.b() == false) goto L15;
        FrameLayout r7 = ((a72) ((z62) this.f6837b.a("The backing field has not yet been initialized."))).c();
        if (r7 == null) goto L15;
        Map r3 = ((a72) ((z62) this.f6837b.a("The backing field has not yet been initialized."))).b();
        ImageView.ScaleType r8 = ((a72) ((z62) this.f6837b.a("The backing field has not yet been initialized."))).e();
        if (r8 != null) goto L10;
        r8 = e72.f3503i;
    L10:
        w42 r4 = this.f6836a;
        r4.getClass();
        Intrinsics.h(r7, "nativeAdView");
        Intrinsics.h(r3, "assetViews");
        Intrinsics.h(r8, "mediaviewScaleType");
        if (r4.f17372a.getAndSet(true) == true) goto L15;
        r4.a(r7, r8, r3);
    L15:
        return Unit.f86163a;
    }
}
