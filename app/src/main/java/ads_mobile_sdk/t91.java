package ads_mobile_sdk;

import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class t91 implements d71, tk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f15214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qb2 f15215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m03 f15216c;

    public t91(CoroutineScope r3, qb2 r4, n03 r5) {
        Intrinsics.h(r3, "uiScope");
        Intrinsics.h(r4, "nativePolicyValidatorState");
        Intrinsics.h(r5, "nativeAdCore");
        this.f15214a = r3;
        this.f15215b = r4;
        this.f15216c = r5;
    }

    @Override // ads_mobile_sdk.tk1
    public final Object a(Continuation r3) {
        d61 r4 = (d61) this.f15215b.f12961d.get();
        if (r4 == null) goto L5;
        Object r5 = a(r4, MapsKt.j(), r3);
        if (r5 != IntrinsicsKt.g()) goto L10;
        return r5;
    L10:
        return Unit.f86163a;
    L5:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.W;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r7, Map r8, Continuation r9) {
        BuildersKt.d(this.f15214a, null, null, new s91(r7, this, null), 3, null);
        ViewTreeObserver r3 = (ViewTreeObserver) this.f15215b.f12959b.get();
        ViewTreeObserver.OnScrollChangedListener r4 = (ViewTreeObserver.OnScrollChangedListener) this.f15215b.f12960c.get();
        if (r4 == null) goto L8;
        if (r3 == null) goto L8;
        if (r3.isAlive() == false) goto L8;
        r3.removeOnScrollChangedListener(r4);
    L9:
        qb2 r5 = this.f15215b;
        WeakReference r6 = new WeakReference(null);
        r5.getClass();
        Intrinsics.h(r6, "<set-?>");
        r5.f12958a = r6;
        qb2 r10 = this.f15215b;
        WeakReference r11 = new WeakReference(null);
        r10.getClass();
        Intrinsics.h(r11, "<set-?>");
        r10.f12959b = r11;
        qb2 r12 = this.f15215b;
        WeakReference r13 = new WeakReference(null);
        r12.getClass();
        Intrinsics.h(r13, "<set-?>");
        r12.f12960c = r13;
        Object r14 = r7.a(r9);
        if (r14 != IntrinsicsKt.g()) goto L13;
        return r14;
    L13:
        return Unit.f86163a;
    L8:
        f34.a("Failed to detach scroll changed listener.", null, 6);
        goto L9
    }
}
