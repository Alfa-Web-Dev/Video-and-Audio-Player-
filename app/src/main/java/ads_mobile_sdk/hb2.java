package ads_mobile_sdk;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class hb2 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f6076a;

    public hb2(Map r3) {
        this.f6076a = r3;
    }

    public final Object a(ou1 r5, Continuation r6) {
        if ((r6 instanceof gb2) == false) goto L7;
        gb2 r3 = (gb2) r6;
        int r4 = r3.f5449c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f5449c = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f5447a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f5449c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        f71 r10 = new f71(this.f6076a);
        r3.f5449c = 1;
        if (r10.a(r5, r3) != r8) goto L18;
        return r8;
    L7:
        r3 = new gb2(this, r6);
        goto L8
    }

    @Override // ads_mobile_sdk.ev1
    public final /* bridge */ /* synthetic */ Object a(Object r3, pu1 r4) {
        return a((ou1) r3, r4);
    }
}
