package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.YieldKt;

/* JADX INFO: loaded from: classes.dex */
public final class mc2 implements zl1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iz0 f10198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m03 f10199b;

    public mc2(iz0 r3, n03 r4) {
        Intrinsics.h(r3, "flags");
        Intrinsics.h(r4, "singletonEngineProvider");
        this.f10198a = r3;
        this.f10199b = r4;
    }

    @Override // ads_mobile_sdk.zl1
    public final Object a(BaseRequest r8, Continuation r9) {
        if ((r9 instanceof lc2) == false) goto L7;
        lc2 r3 = (lc2) r9;
        int r4 = r3.f9283d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f9283d = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f9281b;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f9283d;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        ResultKt.b(r10);
    L28:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        mc2 r11 = r3.f9280a;
        ResultKt.b(r10);
    L24:
        vs3 r12 = (vs3) r11.f10199b.get();
        r3.f9280a = null;
        r3.f9283d = 2;
        if (r12.c(r3) != r5) goto L28;
    L26:
        return r5;
    L16:
        ResultKt.b(r10);
        iz0 r13 = this.f10198a;
        r13.getClass();
        Intrinsics.h("gads:preload_native_singleton:enabled", "key");
        if (((Boolean) r13.a("gads:preload_native_singleton:enabled", Boolean.FALSE, ys.f19305b)).booleanValue() == false) goto L30;
        if ((r8 instanceof NativeRequest) == false) goto L30;
        r3.f9280a = this;
        r3.f9283d = 1;
        if (YieldKt.a(r3) == r5) goto L26;
        r11 = this;
    L30:
        return Unit.f86163a;
    L7:
        r3 = new lc2(this, r9);
        goto L8
    }
}
