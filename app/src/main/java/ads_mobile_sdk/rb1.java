package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdLoadResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class rb1 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f13619a;

    public rb1(FlowCollector r3) {
        this.f13619a = r3;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof qb1) == false) goto L7;
        qb1 r3 = (qb1) r6;
        int r4 = r3.f12956b;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12956b = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f12955a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f12956b;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L24:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        FlowCollector r10 = this.f13619a;
        c23 r11 = (c23) r5;
        if ((r11 instanceof a23) == false) goto L18;
        Object r12 = new AdLoadResult.Failure(((a23) r11).f96a);
    L20:
        r3.f12956b = 1;
        if (r10.emit(r12, r3) != r8) goto L24;
        return r8;
    L18:
        if ((r11 instanceof b23) == false) goto L26;
        r12 = kn1.a((k32) ((b23) r11).f858a);
        goto L20
    L26:
        throw new NoWhenBranchMatchedException();
    L7:
        r3 = new qb1(this, r6);
        goto L8
    }
}
