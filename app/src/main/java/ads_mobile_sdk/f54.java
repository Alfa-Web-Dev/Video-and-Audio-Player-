package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class f54 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f54 f4352a = null;

    static {
        f4352a = new f54();
    }

    public f54() {
    }

    public final Object a(cb4 r5, Continuation r6) {
        if ((r6 instanceof e54) == false) goto L7;
        e54 r3 = (e54) r6;
        int r4 = r3.f3473c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f3473c = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f3471a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f3473c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Function2 r10 = new d54(null);
        r3.f3473c = 1;
        if (r5.a(r10, r3) != r8) goto L18;
        return r8;
    L7:
        r3 = new e54(this, r6);
        goto L8
    }

    @Override // ads_mobile_sdk.ev1
    public final /* bridge */ /* synthetic */ Object a(Object r3, pu1 r4) {
        return a((cb4) r3, r4);
    }
}
