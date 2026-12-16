package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class dy3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ld2 f3309a;

    public dy3(ld2 r3) {
        Intrinsics.h(r3, "networkConnectivityManager");
        this.f3309a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.Y;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof cy3) == false) goto L7;
        cy3 r3 = (cy3) r5;
        int r4 = r3.f2394c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f2394c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f2392a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f2394c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(r6);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        ld2 r9 = this.f3309a;
        r3.f2394c = 1;
        r6 = r9.a(r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new cy3(this, r5);
        goto L8
    }
}
