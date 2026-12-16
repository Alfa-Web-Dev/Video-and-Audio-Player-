package ads_mobile_sdk;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class z44 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f19678a;

    public z44(Map r3) {
        this.f19678a = r3;
    }

    public final Object a(cb4 r5, Continuation r6) {
        if ((r6 instanceof y44) == false) goto L7;
        y44 r3 = (y44) r6;
        int r4 = r3.f18801c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18801c = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f18799a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f18801c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        f71 r10 = new f71(this.f19678a);
        r3.f18801c = 1;
        if (r10.a(r5, r3) != r8) goto L18;
        return r8;
    L7:
        r3 = new y44(this, r6);
        goto L8
    }

    @Override // ads_mobile_sdk.ev1
    public final /* bridge */ /* synthetic */ Object a(Object r3, pu1 r4) {
        return a((cb4) r3, r4);
    }
}
