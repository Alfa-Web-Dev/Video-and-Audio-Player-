package ads_mobile_sdk;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class rt2 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f13996a;

    public rt2(ImmutableMap r3) {
        this.f13996a = r3;
    }

    public final Object a(cb4 r5, Continuation r6) {
        if ((r6 instanceof qt2) == false) goto L7;
        qt2 r3 = (qt2) r6;
        int r4 = r3.f13307c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f13307c = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f13305a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f13307c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        f71 r10 = new f71(this.f13996a);
        r3.f13307c = 1;
        if (r10.a(r5, r3) != r8) goto L18;
        return r8;
    L7:
        r3 = new qt2(this, r6);
        goto L8
    }

    @Override // ads_mobile_sdk.ev1
    public final /* bridge */ /* synthetic */ Object a(Object r3, pu1 r4) {
        return a((cb4) r3, r4);
    }
}
