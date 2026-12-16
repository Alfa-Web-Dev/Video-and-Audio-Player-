package ads_mobile_sdk;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class n32 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f10610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r32 f10611b;

    public n32(FlowCollector r3, r32 r4) {
        this.f10610a = r3;
        this.f10611b = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r6, Continuation r7) {
        if ((r7 instanceof m32) == false) goto L7;
        m32 r3 = (m32) r7;
        int r4 = r3.f9976b;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f9976b = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f9975a;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f9976b;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r8);
    L23:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        FlowCollector r10 = this.f10610a;
        z21 r11 = (z21) r6;
        if ((r11 instanceof u21) == false) goto L18;
        r11 = new u21(this.f10611b.f13501c.invoke(((u21) r11).f15767b));
    L19:
        r3.f9976b = 1;
        if (r10.emit(r11, r3) != r5) goto L23;
        return r5;
    L18:
        if ((r11 instanceof m21) == true) goto L19;
        throw new NoWhenBranchMatchedException();
    L7:
        r3 = new m32(this, r7);
        goto L8
    }
}
