package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vk3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f16942a;

    public vk3(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f16942a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.V;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof uk3) == false) goto L7;
        uk3 r3 = (uk3) r5;
        int r4 = r3.f16158c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f16158c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f16156a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f16158c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(new tk3((String) r6));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r9 = this.f16942a;
        r3.f16158c = 1;
        r9.getClass();
        r6 = x40.h(r9, r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new uk3(this, r5);
        goto L8
    }
}
