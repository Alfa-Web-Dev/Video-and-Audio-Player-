package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class v60 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ze3 f16505a;

    public v60(ze3 r3) {
        this.f16505a = r3;
    }

    public final Object a(cb4 r6, Continuation r7) {
        if ((r7 instanceof u60) == false) goto L7;
        u60 r3 = (u60) r7;
        int r4 = r3.f15855c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f15855c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f15853a;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f15855c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r8);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        Function2 r10 = new t60(this.f16505a, null);
        r3.f15855c = 1;
        if (r6.a(r10, r3) != r5) goto L18;
        return r5;
    L7:
        r3 = new u60(this, r7);
        goto L8
    }

    @Override // ads_mobile_sdk.ev1
    public final /* bridge */ /* synthetic */ Object a(Object r3, pu1 r4) {
        return a((cb4) r3, r4);
    }
}
