package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class bn2 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f1420a;

    public bn2(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f1420a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.O;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof an2) == false) goto L7;
        an2 r3 = (an2) r5;
        int r4 = r3.f637c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f637c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f635a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f637c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        z21 r9 = (z21) r6;
        if (r9 != null) goto L20;
        ym2 r10 = null;
    L26:
        return new u21(new zm2(r10));
    L20:
        if ((r9 instanceof m21) == true) goto L22;
        r10 = (ym2) ((u21) r9).f15767b;
        goto L26
    L22:
        return (m21) r9;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r11 = this.f1420a;
        r3.f637c = 1;
        r6 = r11.L(r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new an2(this, r5);
        goto L8
    }
}
