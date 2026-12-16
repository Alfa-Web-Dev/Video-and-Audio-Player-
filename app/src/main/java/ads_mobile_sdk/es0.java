package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class es0 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f4043a;

    public es0(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f4043a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2518z;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r7) {
        if ((r7 instanceof ds0) == false) goto L7;
        ds0 r3 = (ds0) r7;
        int r4 = r3.f3173c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f3173c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f3171a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f3173c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r8);
    L17:
        as0 r9 = (as0) r8;
        Long r10 = null;
        if (r9 == null) goto L20;
        String r11 = r9.w();
    L21:
        if (r9 == null) goto L24;
        r10 = Boxing.f(r9.x());
    L24:
        return new u21(new cs0(r11, r10));
    L20:
        r11 = null;
        goto L21
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        x40 r12 = this.f4043a;
        r3.f3173c = 1;
        r12.getClass();
        r8 = x40.f(r12, r3);
        if (r8 != r5) goto L17;
        return r5;
    L7:
        r3 = new ds0(this, r7);
        goto L8
    }
}
