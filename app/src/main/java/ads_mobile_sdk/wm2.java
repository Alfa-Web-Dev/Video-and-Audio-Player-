package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wm2 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f17777a;

    public wm2(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f17777a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.N;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof vm2) == false) goto L7;
        vm2 r3 = (vm2) r5;
        int r4 = r3.f16989c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f16989c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f16987a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f16989c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        z21 r9 = (z21) r6;
        if (r9 != null) goto L20;
        g71 r10 = null;
    L26:
        return new u21(new um2(r10));
    L20:
        if ((r9 instanceof m21) == true) goto L22;
        r10 = (g71) ((u21) r9).f15767b;
        goto L26
    L22:
        return (m21) r9;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r11 = this.f17777a;
        r3.f16989c = 1;
        r6 = r11.K(r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new vm2(this, r5);
        goto L8
    }
}
