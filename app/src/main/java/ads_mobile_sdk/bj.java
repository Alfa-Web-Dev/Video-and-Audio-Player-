package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class bj implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f1287a;

    public bj(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f1287a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2504l;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r7) {
        if ((r7 instanceof aj) == false) goto L7;
        aj r3 = (aj) r7;
        int r4 = r3.f522d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f522d = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f520b;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f522d;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        String r9 = (String) r3.f519a;
        ResultKt.b(r8);
    L25:
        return new u21(new zi(r9, (Boolean) r8));
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        bj r10 = (bj) r3.f519a;
        ResultKt.b(r8);
    L20:
        String r11 = (String) r8;
        x40 r12 = r10.f1287a;
        r3.f519a = r11;
        r3.f522d = 2;
        Object r13 = r12.N(r3);
        if (r13 != r5) goto L23;
    L22:
        return r5;
    L23:
        r9 = r11;
        r8 = r13;
        goto L25
    L16:
        ResultKt.b(r8);
        x40 r14 = this.f1287a;
        r3.f519a = this;
        r3.f522d = 1;
        r8 = r14.F(r3);
        if (r8 == r5) goto L22;
        r10 = this;
    L7:
        r3 = new aj(this, r7);
        goto L8
    }
}
